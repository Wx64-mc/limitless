package com.github.limitless.client.ducks;

import net.minecraft.core.Holder;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;

import java.util.Map;

public interface AttributeMapMixinDuck {
    Map<Holder<Attribute>, AttributeInstance> limitlessMixin$getAttributes();
}