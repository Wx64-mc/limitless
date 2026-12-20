package com.github.limitless.client.command.dependent;

import com.github.limitless.client.command.BasicDependentCommand;
import com.github.limitless.client.command.arguments.BooleanArgument;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.commands.CommandBuildContext;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.argument;

public class CommandChinese implements BasicDependentCommand {
    @Override
    public void fork(LiteralArgumentBuilder<FabricClientCommandSource> root, CommandDispatcher<FabricClientCommandSource> dispatcher, CommandBuildContext buildContext) {
        root.then(literal("chinese")
                .executes(context -> {
                    final LocalPlayer player = context.getSource().getPlayer();
                    player.getAbilities().mayfly = !player.getAbilities().mayfly;
                    return 1;
                })
                .then(argument("option", BooleanArgument.booleanArg())
                        .executes(context -> {
                            final LocalPlayer player = context.getSource().getPlayer();
                            player.getAbilities().mayfly = BooleanArgument.getBoolean(context,"option");
                            return 0;
                        })
                )
        );
    }
}
