package com.github.limitless.client.command.independent;

import com.github.limitless.client.command.BasicIndependentCommand;
import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSource;
import net.minecraft.network.chat.Component;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal;


public class CommandHello implements BasicIndependentCommand {

    @Override
    public void register(CommandDispatcher<FabricClientCommandSource> dispatcher, CommandBuildContext buildContext) {
        dispatcher.register(
                literal("hello").executes(
                        context ->  {
                            context.getSource().sendFeedback(Component.literal("Hallo World! "+context.getSource().getEntity().getName()));
                            return 1;
                        }
                )
        );
    }
}
