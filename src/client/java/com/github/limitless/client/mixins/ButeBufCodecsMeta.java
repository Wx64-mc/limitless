package com.github.limitless.client.mixins;

import com.github.limitless.client.LimitlessMainClient;
import com.google.common.collect.ImmutableMultimap;
import com.mojang.authlib.properties.Property;
import com.mojang.authlib.properties.PropertyMap;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.Utf8String;
import net.minecraft.network.codec.ByteBufCodecs;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public class ButeBufCodecsMeta {

    @Mixin(targets = "net.minecraft.network.codec.ByteBufCodecs$32")
    public static abstract class ByteBufCodecs32Mixin {
        @Inject(method = "decode(Lio/netty/buffer/ByteBuf;)Lcom/mojang/authlib/properties/PropertyMap;", at = @At("HEAD"), cancellable = true)
        void limitlessMixin$decode(ByteBuf input, CallbackInfoReturnable<PropertyMap> cir) {

            int propertyCount = ByteBufCodecs.readCount(input, 128);
            LimitlessMainClient.log.info("! Overridden decode function called, modified maxSize to 128.");

            ImmutableMultimap.Builder<String, Property> result = ImmutableMultimap.builder();

            for (int i = 0; i < propertyCount; i++) {
                String name = Utf8String.read(input, 128);
                String value = Utf8String.read(input, 32767);
                String signature = FriendlyByteBuf.readNullable(input, in -> Utf8String.read(in, 1024));
                Property property = new Property(name, value, signature);
                result.put(property.name(), property);
            }
            cir.setReturnValue(new PropertyMap(result.build()));
        }

        @Inject(method = "encode(Lio/netty/buffer/ByteBuf;Lcom/mojang/authlib/properties/PropertyMap;)V", at = @At("HEAD"), cancellable = true)
        void limitlessMixin$encode(ByteBuf output, PropertyMap properties, CallbackInfo ci) {
            ByteBufCodecs.writeCount(output, properties.size(), 16);
            LimitlessMainClient.log.info("! Overridden encode function called, modified maxSize to 128.");

            for (Property property : properties.values()) {
                Utf8String.write(output, property.name(), 64);
                Utf8String.write(output, property.value(), 32767);
                FriendlyByteBuf.writeNullable(output, property.signature(), (out, signature) -> Utf8String.write(out, signature, 1024));
            }
            ci.cancel();
        }
    }
}