package com.github.limitless.client.command.dependent;

import com.github.limitless.client.command.BasicDependentCommand;
import com.github.limitless.client.command.arguments.AttributeInstanceArgument;
import com.github.limitless.client.command.arguments.ClientResourceArgument;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.TextColor;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

import java.util.List;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.argument;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal;

public class CommandAttribute implements BasicDependentCommand {
    private static void sendSystemMsg(final CommandContext<FabricClientCommandSource> context,final Component component) {
        var chatListener = context.getSource().getClient().gui.chatListener();
        chatListener.handleSystemMessage(component,false);
    }

    private void sendAttributeData(CommandContext<FabricClientCommandSource> context, AttributeInstance instance) {

        // Sorry for using the Component, but this can make command colorful :|
        MutableComponent msg = Component.empty();

        msg
                .append("\nRegisteredName: ")
                .append(Component.literal(instance.getAttribute().getRegisteredName()).withColor(TextColor.GREEN))

                .append("\nDescriptionName: ")
                .append(Component.literal(instance.getAttribute().value().getDescriptionId()).withColor(TextColor.GREEN))
                .append(" (Translated as: )")
                .append(Component.translatable(instance.getAttribute().value().getDescriptionId()))

                .append("\n-base: ")
                .append(Component.literal(""+instance.getBaseValue()).withColor(TextColor.GREEN));

        for (AttributeModifier modifier : instance.getModifiers()) {
            msg
                    .append("\n-modifierID ")
                    .append(Component.literal("" + modifier.id()).withColor(TextColor.AQUA))

                    .append("\n-amount ")
                    .append(Component.literal("" + modifier.amount()).withColor(TextColor.AQUA))

                    .append("\n-operation ")
                    .append(Component.literal(modifier.operation().name()+'\n').withColor(TextColor.DARK_PURPLE));
        }
        sendSystemMsg(context,msg);
    }
    @Override
    public void fork(LiteralArgumentBuilder<FabricClientCommandSource> root, CommandDispatcher<FabricClientCommandSource> dispatcher, CommandBuildContext buildContext) {
        root.then(literal("attribute")
                        .executes(context -> {
                            List<AttributeInstance> attributeInstances = AttributeInstanceArgument.listAllAttributeInstances(context.getSource());

                            sendSystemMsg(context, Component.literal("Client Modifiers:"));
                            for (AttributeInstance instance : attributeInstances) {
                                sendAttributeData(context, instance);
                            }
                            return 0;
                        })
                        .then(argument("target", AttributeInstanceArgument.attributeInstanceArg())
                                .executes(context -> {
                                    AttributeInstance instance = AttributeInstanceArgument.getAttributeInstance(context, "target");
                                    sendAttributeData(context, instance);
                                    return 0;
                                })
                                .then(literal("setBase")
                                        .then(argument("value", DoubleArgumentType.doubleArg())
                                                .executes(context -> {
                                                    AttributeInstanceArgument.getAttributeInstance(context, "target")
                                                            .setBaseValue(DoubleArgumentType.getDouble(context, "value"));
                                                    return 0;
                                                })
                                        )
                                )

                        )

                /*
                .then(literal("removeModifier")
                                .then(argument("targetModifier", StringArgumentType.string())
                                        .executes(context -> {
                                            context.getSource().sendError(Component.literal("CONSTRUCTING!"));
                                            throw new NullPointerException();
                                            //:D
                                        })
                                )
                )
                */

        );
        root.then(literal("resource")
                .then(argument("target", ClientResourceArgument.resource(buildContext, Registries.ATTRIBUTE))
                        .executes(context ->{
                            Holder.Reference<Attribute> attributeReference = ClientResourceArgument.getResource(context,"target",Registries.ATTRIBUTE);
                            AttributeInstance attributeInstance = context.getSource().getPlayer().getAttribute(attributeReference);
                            if (attributeInstance != null) {
                                attributeInstance.setBaseValue(0.1);
                            }
                            context.getSource().sendFeedback(Component.literal("This command will set the related attribute (a resource type)'s instance's base value to 0.1"));
                            context.getSource().sendError(Component.literal("Test usage only. It seems like I copied so much code from Mojang"));
                            return 0;
                        })
                )

        );
    }

}
