package com.github.limitless.client.command.dependent;

import com.github.limitless.client.command.BasicDependentCommand;
import com.github.limitless.client.command.arguments.ClientResourceArgument;
import com.github.limitless.client.command.arguments.ItemInputArgument;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.argument;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal;

public class CommandMisc implements BasicDependentCommand {

    // Includes all test commands and deprecated commands.
    @Override
    public void fork(LiteralArgumentBuilder<FabricClientCommandSource> root, CommandDispatcher<FabricClientCommandSource> dispatcher, CommandBuildContext buildContext) {
        root.then(literal("misc")
                //TODO: Make 'resource' command standalone
                .then(literal("resource")
                        .then(literal("attribute")
                                .then(argument("name", ClientResourceArgument.resource(buildContext, Registries.ATTRIBUTE))
                                        .executes(context ->{
                                            Holder.Reference<Attribute> attributeRef = ClientResourceArgument.getResource(context,"name",Registries.ATTRIBUTE);
                                            AttributeInstance attributeInstance = context.getSource().getPlayer().getAttribute(attributeRef);
                                            if (attributeInstance != null) {
                                                attributeInstance.setBaseValue(0.1);
                                            }
                                            context.getSource().sendFeedback(Component.literal("This command will set the related attribute (a resource type)'s instance's base value to 0.1"));
                                            context.getSource().sendError(Component.literal("Test usage only. It seems like I copied so much code from Mojang"));
                                            return 0;
                                        })
                                )
                        )
                        .then(literal("item")
                                .then(argument("predicate", ItemInputArgument.itemInput())
                                        .executes(context -> {
                                            Inventory inventory = context.getSource().getPlayer().getInventory();
                                            ItemStack itemStack = ItemInputArgument.getItemStack(context,"predicate");
                                            inventory.setSelectedItem(itemStack);
                                            return inventory.getSelectedItem() == itemStack ? 1 : 0;
                                        })
                                        .then(argument("count", IntegerArgumentType.integer())
                                                .executes(context -> {
                                                    Inventory inventory = context.getSource().getPlayer().getInventory();
                                                    ItemStack itemStack = ItemInputArgument.getItemStack(
                                                            context,
                                                            "predicate",
                                                            IntegerArgumentType.getInteger(context,"count")
                                                    );
                                                    inventory.setSelectedItem(itemStack);
                                                    return inventory.getSelectedItem() == itemStack ? 1 : 0;
                                                })
                                        )
                                )
                        )
                )
        );
    }
}
