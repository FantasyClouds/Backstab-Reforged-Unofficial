package com.fantasyclouds.backstabreforged.init;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class ExposedEffect extends MobEffect {
    public ExposedEffect() {
        super(MobEffectCategory.NEUTRAL, -6684673);
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }

}
