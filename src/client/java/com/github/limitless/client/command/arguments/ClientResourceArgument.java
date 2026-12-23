package com.github.limitless.client.command.arguments;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;

import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;

import static net.minecraft.commands.arguments.ResourceArgument.ERROR_INVALID_RESOURCE_TYPE;

//inspired by net.minecraft.commands.arguments.ResourceArgument;

public class ClientResourceArgument<T> implements ArgumentType<Holder.Reference<T>> {
    private static final Collection<String> EXAMPLES = Arrays.asList("foo", "foo:bar", "012");
    private final ResourceKey<? extends Registry<T>> registryKey;
    private final HolderLookup<T> registryLookup;


    public ClientResourceArgument(CommandBuildContext buildContext, ResourceKey<? extends Registry<T>> registryKey) {
        this.registryLookup = buildContext.lookupOrThrow(registryKey);
        this.registryKey = registryKey;
    }

    public static <T> ClientResourceArgument<T> resource(final CommandBuildContext buildContext, final ResourceKey<? extends Registry<T>> registryKey) {
        return new ClientResourceArgument<>(buildContext,registryKey);
    }

    public static <T> Holder.Reference<T> getResource(
            final CommandContext<FabricClientCommandSource> context, final String name, final ResourceKey<Registry<T>> registryKey
    ) throws CommandSyntaxException {

        //I cannot ensure whether it needs UNCHECKED mark
        @SuppressWarnings("unchecked")
        Holder.Reference<T> argument = context.getArgument(name, Holder.Reference.class);

        ResourceKey<?> argumentKey = argument.key();
        if (argumentKey.isFor(registryKey)) {
            return argument;
        } else {
            throw ERROR_INVALID_RESOURCE_TYPE.create(argumentKey.identifier(), argumentKey.registry(), registryKey.identifier());
        }
    }

    public Holder.Reference<T> parse(final StringReader reader) throws CommandSyntaxException {
        Identifier resourceId = Identifier.read(reader);
        ResourceKey<T> keyInRegistry = ResourceKey.create(this.registryKey, resourceId);
        return this.registryLookup.get(keyInRegistry).orElseThrow();
    }

    public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
        return SharedSuggestionProvider.listSuggestions(context, builder, this.registryKey, SharedSuggestionProvider.ElementSuggestionType.ELEMENTS);
    }

    public Collection<String> getExamples() {
        return EXAMPLES;
    }
}
