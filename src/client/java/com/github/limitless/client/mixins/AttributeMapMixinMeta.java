package com.github.limitless.client.mixins;

import com.github.limitless.client.ducks.AttributeMapMixinDuck;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import org.spongepowered.asm.mixin.*;

import java.util.Map;


public class AttributeMapMixinMeta {

    @Mixin(targets = "net.minecraft.world.entity.ai.attributes.AttributeMap")
    public static abstract class AttributeMapMixin implements AttributeMapMixinDuck {
        @Final
        @Shadow
        private Map<Holder<Attribute>, AttributeInstance> attributes;

        @Unique
        public Map<Holder<Attribute>, AttributeInstance> limitlessMixin$getAttributes() {
            return attributes;
        }
    }
}