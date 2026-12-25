package com.github.limitless.client.command.arguments;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.StringTag;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class ItemStackArgument implements ArgumentType<ItemStack> {
    private static final ItemStackArgument INSTANCE = new ItemStackArgument();

    @Override
    public ItemStack parse(StringReader reader) {
        return null;
    }

    @Override
    public <S> ItemStack parse(StringReader reader, S source) {
        assert source instanceof FabricClientCommandSource;

        /*
        itemHolder = BuiltInRegistries.ITEM.holderByNameCodec()
                .parse(NbtOps.INSTANCE, StringTag.valueOf("stone[enchantments={}]"))
                .getOrThrow();
         */

        return ItemStack.CODEC
                .parse(NbtOps.INSTANCE, StringTag.valueOf(reader.getRemaining()))
                .getOrThrow(IllegalStateException::new);
    }

    public static ItemStackArgument itemStack() {
        return INSTANCE;
    }
    public static ItemStack getItemStack(CommandContext<?> context, final String name) {
        return context.getArgument(name, ItemStack.class);
    }
}
