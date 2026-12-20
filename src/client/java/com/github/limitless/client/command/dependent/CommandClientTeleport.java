package com.github.limitless.client.command.dependent;

import com.github.limitless.client.command.BasicDependentCommand;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.commands.CommandBuildContext;

import static com.github.limitless.client.command.arguments.Vec3Argument.getVec3;
import static com.github.limitless.client.command.arguments.Vec3Argument.vec3;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.argument;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal;

public class CommandClientTeleport implements BasicDependentCommand {

    @Override
    public void fork(LiteralArgumentBuilder<FabricClientCommandSource> root, CommandDispatcher<FabricClientCommandSource> dispatcher, CommandBuildContext buildContext) {
        root.then(literal("tp")
                .then(argument("pos", vec3())
                        .executes(context -> {
                            context.getSource().getPlayer().setPos(getVec3(context, "pos"));
                            return 1;
                        })
                )
        );
    }
}
