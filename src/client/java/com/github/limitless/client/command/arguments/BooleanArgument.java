package com.github.limitless.client.command.arguments;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandExceptionType;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;

import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;

public class BooleanArgument implements ArgumentType<Boolean> {
    @Override
    public Boolean parse(StringReader reader) throws CommandSyntaxException {
        String s = reader.readString();
        if (s.equals("true")) {
            return true;
        }
        if (s.equals("false")) {
            return false;
        }
        throw new CommandSyntaxException(new CommandExceptionType() {}, Component.translatable("parsing.bool.invalid"));
    }

    @Override
    public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
        return builder.suggest("true").suggest("false").buildFuture();
    }

    @Override
    public Collection<String> getExamples() {
        return Arrays.asList("true", "false");
    }

    public static BooleanArgument booleanArg() {
        return new BooleanArgument();
    }

    public static Boolean getBoolean(CommandContext<?> context, final String name) {
        return context.getArgument(name, Boolean.class);
    }
}
