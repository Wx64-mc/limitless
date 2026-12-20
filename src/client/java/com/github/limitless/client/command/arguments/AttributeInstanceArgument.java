package com.github.limitless.client.command.arguments;

import com.github.limitless.client.ducks.AttributeMapMixinDuck;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandExceptionType;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeMap;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class AttributeInstanceArgument implements ArgumentType<AttributeInstance> {


    //Maybe I will add some instance-based methods (>o<)

    public static AttributeInstanceArgument attributeInstanceArg() {
        return new AttributeInstanceArgument();
    }

    public static AttributeInstance getAttributeInstance(CommandContext<?> context,final String name) {
        return context.getArgument(name,AttributeInstance.class);
    }

    //I think it's too complex ,so make it alone
    //Not suggested using
    public static List<AttributeInstance> listAllAttributeInstances(FabricClientCommandSource source) {
        AttributeMap attributeMap = source.getPlayer().getAttributes();
        List<AttributeInstance> attributeInstances = new ArrayList<>();

        //Builtin (or Default) Attribute Instances
        for (Holder<Attribute> holder : BuiltInRegistries.ATTRIBUTE.listElements().toList()) {
            if (attributeMap.hasAttribute(holder)) attributeInstances.add(attributeMap.getInstance(holder));
        }

        //Player Loaded Attribute Instances
        for (AttributeInstance instance : ((AttributeMapMixinDuck)attributeMap).limitlessMixin$getAttributes().values()) {
            if (!attributeInstances.contains(instance)) attributeInstances.add(instance);
        }

        return attributeInstances;
    }

    //get Builtin (or Default) Attributes
    private static List<Attribute> listRegisteredAttribute() {
        List<Attribute> attributes = new ArrayList<>();
        for (Holder<Attribute> holder : BuiltInRegistries.ATTRIBUTE.listElements().toList()) {
            attributes.add(holder.value());
        }
        return attributes;
    }

    @Override
    public final AttributeInstance parse(StringReader reader) {
        return null;
    }

    @Override
    public <S> AttributeInstance parse(StringReader reader, S source) throws CommandSyntaxException {
        assert source instanceof FabricClientCommandSource;
        List<AttributeInstance> attributeInstances = listAllAttributeInstances((FabricClientCommandSource) source);
        StringBuilder sb = new StringBuilder();

        //Read attribute name.
        reader.skipWhitespace();
        while (reader.canRead()) {
            if (reader.peek() == ' ') break;
            sb.append(reader.read());
        }
        String attributeName = sb.toString();

        //Match read name with known names
        for (var instance : attributeInstances) {
            if (instance.getAttribute().getRegisteredName().equals(attributeName)) return instance;
        }
        throw new CommandSyntaxException(
                new CommandExceptionType(){},
                Component.literal("Cannot find target attribute!")
        );
    }

    @Override
    public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
        assert context.getSource() instanceof FabricClientCommandSource;
        List<AttributeInstance> attributeInstances = listAllAttributeInstances((FabricClientCommandSource) context.getSource());

        return context.getSource() instanceof SharedSuggestionProvider ? SharedSuggestionProvider.suggest(
                attributeInstances.stream()
                        .map(AttributeInstance::getAttribute)
                        .map(Holder::getRegisteredName),builder
        ) : Suggestions.empty();
    }

    @Override
    public Collection<String> getExamples() {
        return List.of("minecraft:movement_speed");
    }
}
