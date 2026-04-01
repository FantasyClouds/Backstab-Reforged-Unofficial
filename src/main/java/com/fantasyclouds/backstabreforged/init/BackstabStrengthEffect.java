package com.fantasyclouds.backstabreforged.init;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

public class BackstabStrengthEffect extends MobEffect {
    protected final double multiplier;
    public BackstabStrengthEffect( double multiplier) {
        super(MobEffectCategory.BENEFICIAL, -52429);
        this.multiplier = multiplier;
    }
    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }

    @Override
    public double getAttributeModifierValue(int p_19430_, AttributeModifier p_19431_) {
        return this.multiplier * (double)(p_19430_ + 1);
    }
}