package com.github.limitless.client.mixins;

import com.github.limitless.client.command.dependent.CommandAirJump;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Slice;


public class LocalPlayerMeta {
    @Mixin(targets = "net.minecraft.client.player.LocalPlayer")
    public static class LocalPlayerMixin {
        @ModifyExpressionValue(
                method = "aiStep",
                slice = @Slice(
                        from = @At(value = "INVOKE",
                                target = "Lnet/minecraft/client/player/LocalPlayer;onGround()Z",
                                ordinal = 0),
                        to   = @At(value = "INVOKE",
                                target = "Lnet/minecraft/client/player/LocalPlayer;jumpFromGround()V")
                ),
                at = @At(value = "INVOKE",
                        target = "Lnet/minecraft/client/player/LocalPlayer;onGround()Z")
        )
        private boolean limitless$aiStep_1(boolean original) {
            return original || CommandAirJump.AIR_JUMP_ALLOWED;
        }
    }
}
