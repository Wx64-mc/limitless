package com.github.limitless.client.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.commands.CommandBuildContext;
import org.spongepowered.asm.mixin.Mutable;

public interface BasicDependentCommand {
    class MethodNotOverriddenException extends RuntimeException {
        public MethodNotOverriddenException() {super();}

        //I think its name is a good description
        public MethodNotOverriddenException(String message) {super(message);}
    }
    MethodNotOverriddenException FORK_FAILURE = new MethodNotOverriddenException();


    default void fork(
            LiteralArgumentBuilder<FabricClientCommandSource> root,
            CommandDispatcher<FabricClientCommandSource> dispatcher,
            CommandBuildContext buildContext
    ) {
        this.fork(root);
    }
    default void fork(LiteralArgumentBuilder<FabricClientCommandSource> root) {
        //Commonly this will be overridden so not throw exception.
        // ^_^

        throw FORK_FAILURE;
    }
}
