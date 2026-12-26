package com.github.limitless.client.command.arguments;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.commands.arguments.item.ItemParser;
import net.minecraft.world.item.ItemStack;

public class ItemStackArgument implements ArgumentType<ItemStack> {
    private static final ItemStackArgument INSTANCE = new ItemStackArgument();

    @Override
    public ItemStack parse(StringReader reader) {
        return null;
    }

    @Override
    public <S> ItemStack parse(StringReader reader, S source) throws CommandSyntaxException {
        assert source instanceof FabricClientCommandSource;
        FabricClientCommandSource castedSource = (FabricClientCommandSource) source;
        ClientLevel level = Minecraft.getInstance().level;
        assert level != null;
        ItemParser parser = new ItemParser(level.registryAccess());
        return parser.parse(reader).createItemStack(1);
    }

    public static ItemStackArgument itemStack() {
        return INSTANCE;
    }
    public static ItemStack getItemStack(CommandContext<?> context, final String name) {
        return context.getArgument(name, ItemStack.class);
    }
}
