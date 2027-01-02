package com.github.limitless.client.command.dependent;

import com.github.limitless.client.command.BasicDependentCommand;
import com.github.limitless.client.command.arguments.BooleanArgument;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;

import static com.mojang.brigadier.Command.SINGLE_SUCCESS;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.argument;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal;

public class CommandAirJump implements BasicDependentCommand {

    //Switch
    public static boolean AIR_JUMP_ALLOWED = false;

    @Override
    public void fork(LiteralArgumentBuilder<FabricClientCommandSource> root) {
        root.then(literal("air_jump")
                .executes(_ -> {
                    AIR_JUMP_ALLOWED = !AIR_JUMP_ALLOWED;
                    return SINGLE_SUCCESS;
                })
                .then(argument("option",BooleanArgument.booleanArg())
                        .executes(context -> {
                            AIR_JUMP_ALLOWED = BooleanArgument.getBoolean(context, "option");
                            return SINGLE_SUCCESS;
                        })
                )
        );
    }
}
