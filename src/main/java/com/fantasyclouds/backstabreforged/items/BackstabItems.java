package com.fantasyclouds.backstabreforged.items;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class BackstabItems {
    public static final DeferredRegister<Item> ITEMS;
    public static final RegistryObject<Item> WOOD_DAGGER;
    public static final RegistryObject<Item> STONE_DAGGER;
    public static final RegistryObject<Item> IRON_DAGGER;
    public static final RegistryObject<Item> GOLD_DAGGER;
    public static final RegistryObject<Item> DIAMOND_DAGGER;
    public static final RegistryObject<Item> NETHERITE_DAGGER;

    public BackstabItems() {
    }

    static {
        ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, "backstabreforged");
        WOOD_DAGGER = ITEMS.register("wood_dagger", () ->
                new DaggerItem(Tiers.WOOD, 2, -1.0F, new Item.Properties().durability(Tiers.WOOD.getUses() / 2))
        );
        STONE_DAGGER = ITEMS.register("stone_dagger", () ->
                new DaggerItem(Tiers.STONE, 3, -1.0F, new Item.Properties().durability(Tiers.STONE.getUses() / 2))
        );
        IRON_DAGGER = ITEMS.register("iron_dagger", () ->
                new DaggerItem(Tiers.IRON, 4, -1.0F, new Item.Properties().durability(Tiers.IRON.getUses() / 2))
        );
        GOLD_DAGGER = ITEMS.register("gold_dagger", () ->
                new DaggerItem(Tiers.GOLD, 2, -1.0F, new Item.Properties().durability(Tiers.GOLD.getUses() / 2))
        );
        DIAMOND_DAGGER = ITEMS.register("diamond_dagger", () ->
                new DaggerItem(Tiers.DIAMOND, 5, -1.0F, new Item.Properties().durability(Tiers.DIAMOND.getUses() / 2))
        );
        NETHERITE_DAGGER = ITEMS.register("netherite_dagger", () ->
                new DaggerItem(Tiers.NETHERITE, 6, -1.0F, new Item.Properties().durability(Tiers.NETHERITE.getUses() / 2))
        );
    }
}