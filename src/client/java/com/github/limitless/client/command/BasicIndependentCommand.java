package com.github.limitless.client.command;

import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.commands.CommandBuildContext;

public interface BasicIndependentCommand {

    void register(CommandDispatcher<FabricClientCommandSource> dispatcher, CommandBuildContext buildContext);
}
