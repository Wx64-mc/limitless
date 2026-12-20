package com.github.limitless.client.mixins;

import com.github.limitless.client.LimitlessMainClient;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public class CustomPacketPayloadMeta {

    @Mixin(targets = "net.minecraft.network.protocol.common.custom.CustomPacketPayload$1")
    public static abstract class CustomPacketPayload1Mixin {
        @Inject(method = "decode(Lnet/minecraft/network/FriendlyByteBuf;)Lnet/minecraft/network/protocol/common/custom/CustomPacketPayload;", at = @At("HEAD"))
        private static <B extends FriendlyByteBuf> void limitlessMixin$decode(B input, CallbackInfoReturnable<CustomPacketPayload> cir) {
            int idx = input.readerIndex();

            byte[] head = new byte[Math.min(48, input.readableBytes())];
            input.getBytes(idx, head);

            StringBuilder stringBuilderHex = new StringBuilder(), stringBuilderChar = new StringBuilder();

            for (byte b : head) {
                stringBuilderHex.append(String.format("%02x", b));
                stringBuilderChar.append((char) b);
            }
            LimitlessMainClient.log.warn("[Limitless] Packet Hex Data: idx = {}, readable = {}, head = {}", idx, input.readableBytes(), stringBuilderHex);
            LimitlessMainClient.log.warn("[Limitless] Packet ASCII = {}", stringBuilderChar);
        }
    }
}