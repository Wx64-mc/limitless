package com.github.limitless.client.command.arguments;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandExceptionType;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.GameType;

import java.util.Arrays;
import java.util.concurrent.CompletableFuture;

public class GamemodeArgument implements ArgumentType<GameType> {
    private static final GamemodeArgument INSTANCE = new GamemodeArgument();
    public static GamemodeArgument gamemode() {return INSTANCE;}
    public static GameType getGamemode(CommandContext<?> context, final String name) {
        return context.getArgument(name, GameType.class);
    }
    public GamemodeArgument() {}

    @Override
    public GameType parse(StringReader reader) throws CommandSyntaxException {
        String result = StringArgumentType.word().parse(reader);
        for (GameType gameType : GameType.values()) {
            if (result.equals(gameType.getName())) {
                return gameType;
            }
        }
        throw new CommandSyntaxException(new CommandExceptionType() {}, Component.translatable("argument.gamemode.invalid", result));
    }

    @Override
    public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
        //*I copied from mojang 's code*
        return context.getSource() instanceof SharedSuggestionProvider ? SharedSuggestionProvider.suggest(Arrays.stream(GameType.values()).map(GameType::getName), builder) : Suggestions.empty();
    }
}
