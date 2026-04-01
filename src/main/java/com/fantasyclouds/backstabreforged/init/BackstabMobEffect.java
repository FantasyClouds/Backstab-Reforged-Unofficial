package com.fantasyclouds.backstabreforged.init;

import com.fantasyclouds.backstabreforged.Backstabreforged;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class BackstabMobEffect {
    public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, Backstabreforged.MODID);
    public static final RegistryObject<MobEffect> EXPOSED = REGISTRY.register("exposed", () -> new ExposedEffect());
    public static final RegistryObject<MobEffect> BACKSTABSTRENGTH;
    static {
        BACKSTABSTRENGTH = REGISTRY.register("backstab_strength", () -> new BackstabStrengthEffect(3.0).addAttributeModifier(BackstabAttribute.BOUNSDAMAGE.get(), "74E014D9-51AF-4D00-A37A-1D9166DC5CCE", 0.0, AttributeModifier.Operation.ADDITION));
    }

}
