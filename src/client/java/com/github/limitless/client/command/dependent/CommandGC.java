package com.github.limitless.client.command.dependent;

import com.github.limitless.client.command.BasicDependentCommand;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.network.chat.Component;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal;

public class CommandGC implements BasicDependentCommand {

    @Override
    public void fork(LiteralArgumentBuilder<FabricClientCommandSource> root, CommandDispatcher<FabricClientCommandSource> dispatcher, CommandBuildContext buildContext) {
        root.then(literal("gc")
                .executes(context -> {
                    Runtime.getRuntime().gc();
                    context.getSource().sendFeedback(Component.literal("Runtime.getRuntime().gc() Called"));
                    return 1;
                })
        );
    }
}
