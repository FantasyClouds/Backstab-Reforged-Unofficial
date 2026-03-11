package com.fantasyclouds.backstabreforged;


import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageType;

public class DamageTypes {
    public static final ResourceKey<DamageType> BACKSTAB;
    public static final ResourceKey<DamageType> BACKSTAB_ARMOR_PIERCING;

    public DamageTypes() {
    }

    public static void bootstrap(BootstapContext<DamageType> context) {
        context.register(BACKSTAB, new DamageType("backstab", 0.1F));
        context.register(BACKSTAB_ARMOR_PIERCING, new DamageType("backstab.armor_piercing", 0.1F));
    }

    static {
        BACKSTAB = ResourceKey.create(Registries.DAMAGE_TYPE, new ResourceLocation("backstabreforged", "backstab"));
        BACKSTAB_ARMOR_PIERCING = ResourceKey.create(Registries.DAMAGE_TYPE, new ResourceLocation("backstabreforged", "backstab_armor_piercing"));
    }
}