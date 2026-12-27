package com.github.limitless.client.command.arguments;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.commands.arguments.item.ItemInput;
import net.minecraft.commands.arguments.item.ItemParser;
import net.minecraft.world.item.ItemStack;

public class ItemInputArgument implements ArgumentType<ItemInput> {
    private static final ItemInputArgument INSTANCE = new ItemInputArgument();

    @Override
    public ItemInput parse(StringReader reader) throws CommandSyntaxException {
        ClientLevel level = Minecraft.getInstance().level;
        assert level != null;
        ItemParser parser = new ItemParser(level.registryAccess());
        return parser.parse(reader);
    }

    @Override
    public <S> ItemInput parse(StringReader reader, S source) throws CommandSyntaxException {
        assert source instanceof FabricClientCommandSource;
        return parse(reader);
    }

    public static ItemInputArgument itemInput() {
        return INSTANCE;
    }

    @SuppressWarnings("unused")
    public static ItemInput getItemInput(CommandContext<?> context, final String name) {
        return context.getArgument(name, ItemInput.class);
    }

    public static ItemStack getItemStack(final CommandContext<?> context, final String name) throws CommandSyntaxException {
        return context.getArgument(name, ItemInput.class).createItemStack(1);
    }

    public static ItemStack getItemStack(final CommandContext<?> context, final String name, final int count) throws CommandSyntaxException {
        return context.getArgument(name, ItemInput.class).createItemStack(count);
    }
}
