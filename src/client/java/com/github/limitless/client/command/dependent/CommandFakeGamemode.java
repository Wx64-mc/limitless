package com.github.limitless.client.command.dependent;

import com.github.limitless.client.command.BasicDependentCommand;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.commands.CommandBuildContext;

import static com.github.limitless.client.command.arguments.GamemodeArgument.*;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.argument;

public class CommandFakeGamemode implements BasicDependentCommand {
    @Override
    public void fork(LiteralArgumentBuilder<FabricClientCommandSource> root, CommandDispatcher<FabricClientCommandSource> dispatcher, CommandBuildContext buildContext) {
        root.then(literal("fgm")
                .then(argument("gamemode", gamemode())
                        .executes(context -> {
                            MultiPlayerGameMode multiPlayerGameMode = context.getSource().getClient().gameMode;
                            assert multiPlayerGameMode != null;
                            multiPlayerGameMode.setLocalMode(getGamemode(context, "gamemode"));
                            return 1;
                        })
                )
        );
    }
}
