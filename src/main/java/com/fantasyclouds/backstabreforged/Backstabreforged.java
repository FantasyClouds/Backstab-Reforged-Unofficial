package com.fantasyclouds.backstabreforged;

import com.fantasyclouds.backstabreforged.capabilities.IBackstab;
import com.fantasyclouds.backstabreforged.config.Config;
import com.fantasyclouds.backstabreforged.events.AttackEventHandler;
import com.fantasyclouds.backstabreforged.events.CapabilityEventHandler;
import com.fantasyclouds.backstabreforged.init.BackstabMobEffect;
import com.fantasyclouds.backstabreforged.items.BackstabItems;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;


@Mod("backstabreforged")
public class Backstabreforged {
    public static final String MODID = "backstabreforged";
    public static final Logger LOGGER = LogManager.getLogger(Backstabreforged.class);

    public Backstabreforged() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        BackstabItems.ITEMS.register(modEventBus);
        BackstabMobEffect.REGISTRY.register(FMLJavaModLoadingContext.get().getModEventBus());

        modEventBus.addListener(this::addCreative);
        modEventBus.addListener(this::registerCapabilities);

        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);

        MinecraftForge.EVENT_BUS.register(new AttackEventHandler());
        MinecraftForge.EVENT_BUS.register(new CapabilityEventHandler());
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            event.accept(BackstabItems.WOOD_DAGGER);
            event.accept(BackstabItems.STONE_DAGGER);
            event.accept(BackstabItems.IRON_DAGGER);
            event.accept(BackstabItems.GOLD_DAGGER);
            event.accept(BackstabItems.DIAMOND_DAGGER);
            event.accept(BackstabItems.NETHERITE_DAGGER);
        }
    }

    private void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.register(IBackstab.class);
    }

    public static boolean isValidItem(ItemStack stack) {
        return Config.backstabItemsAll
                || Config.itemsData.containsKey(ForgeRegistries.ITEMS.getKey(stack.getItem()).toString())
                || stack.is(TagKey.create(ForgeRegistries.ITEMS.getRegistryKey(), new ResourceLocation(MODID, "backstab")));
    }

    public static boolean isValidEntity(LivingEntity entity) {
        if (entity instanceof Player) {
            return Config.backstabPlayers;
        } else {
            ResourceLocation entityId = ForgeRegistries.ENTITY_TYPES.getKey(entity.getType());
            return entityId != null && !Config.entities.contains(entityId.toString());
        }
    }
}
