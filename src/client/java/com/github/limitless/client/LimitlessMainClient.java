package com.github.limitless.client;

import com.github.limitless.client.command.BasicDependentCommand;
import com.github.limitless.client.command.BasicIndependentCommand;
import com.github.limitless.client.command.dependent.*;
import com.github.limitless.client.command.independent.*;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.network.chat.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.event.Level;

import java.util.List;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal;

public class LimitlessMainClient implements ClientModInitializer {

    public static final Logger log = LoggerFactory.getLogger("Limitless Client Logger");

    static LiteralArgumentBuilder<FabricClientCommandSource> MainCommand =
            literal("limitless").executes(
                    context -> {
                        context.getSource().sendFeedback(
                                Component.literal(
                                        "Running Limitless v1.4 Client. This is the about page.\n"+
                                        "Last Update: 2026-11-14 Added some funny mixins \\o/"
                                )
                        );
                        return 1;
                    }
            );

    static List<BasicIndependentCommand> IndependentCommands = List.of(
            new CommandHello() //Other ...
    );
    static List<BasicDependentCommand> DependentCommands = List.of(
            new CommandClientTeleport(),
            new CommandGC(),
            new CommandChinese(),
            new CommandFakeGamemode(),
            new CommandAttribute()
            //new CommandItem()
    );

    @Override
    public void onInitializeClient() {
        log.info("[LimitlessMainClient] Client Initialize, debug logger state: {}", log.isDebugEnabled());

        ClientCommandRegistrationCallback.EVENT.register((
                //new ClientCommandRegistrationCallback() {*Override}
                (dispatcher, buildContext) -> {
                    //Main command ("limitless")

                    try {
                        for (var command : DependentCommands) {
                            command.fork(MainCommand, dispatcher, buildContext);

                        }
                        dispatcher.register(MainCommand);
                    } catch (BasicDependentCommand.MethodNotOverriddenException e) {
                        log.error("[LimitlessMainClient] Failed to apply fork on one command");
                    }

                    //Independent command (like "hello")
                    for (var command : IndependentCommands) {
                        command.register(dispatcher, buildContext);
                    }
                }
        ));
    }
}
