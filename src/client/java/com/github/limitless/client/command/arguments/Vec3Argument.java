package com.github.limitless.client.command.arguments;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.world.phys.Vec3;

import java.util.Collection;
import java.util.concurrent.CompletableFuture;

public class Vec3Argument implements ArgumentType<Vec3> {
    private static final Vec3Argument FACTOR =  new Vec3Argument();
    public static Vec3Argument vec3() {
        return FACTOR;
    }

    public static Vec3 getVec3(CommandContext<?> context,final String name) throws CommandSyntaxException {
        return context.getArgument(name, Vec3.class);
    }

    @Override
    public Vec3 parse(StringReader reader) throws CommandSyntaxException {
        // x, y, z
        return new Vec3(reader.readDouble(), reader.readDouble(), reader.readDouble());
    }

    @Override
    public <S> Vec3 parse(StringReader reader, S source) throws CommandSyntaxException {
        assert (source instanceof FabricClientCommandSource);

        double x, y, z;
        Vec3 playerPos = ((FabricClientCommandSource) source).getPosition();

        if (reader.peek() == '~') {
            x = playerPos.x;
            reader.skip();
            if (reader.peek() != ' ') x += reader.readDouble();
        } else {
            x = reader.readDouble();
        }
        reader.skipWhitespace();

        reader.skipWhitespace();
        if (reader.peek() == '~') {
            y = playerPos.y;
            reader.skip();
            if (reader.peek() != ' ') y += reader.readDouble();
        } else {
            y = reader.readDouble();
        }

        reader.skipWhitespace();
        if (reader.peek() == '~') {
            z = playerPos.z;
            reader.skip();
            if (reader.canRead() && reader.peek() != ' ') z += reader.readDouble();
        } else {
            z = reader.readDouble();
        }

        return new Vec3(x, y, z);
    }

    @Override
    public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
        return ArgumentType.super.listSuggestions(context, builder);
    }

    @Override
    public Collection<String> getExamples() {
        return ArgumentType.super.getExamples();
    }
}
