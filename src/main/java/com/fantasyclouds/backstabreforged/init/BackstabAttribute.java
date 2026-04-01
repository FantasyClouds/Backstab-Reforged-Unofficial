package com.fantasyclouds.backstabreforged.init;

import com.fantasyclouds.backstabreforged.Backstabreforged;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.EntityAttributeModificationEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLConstructModEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class BackstabAttribute {
    public static final DeferredRegister<Attribute> ATTRIBUTES = DeferredRegister.create(ForgeRegistries.ATTRIBUTES, Backstabreforged.MODID);
    public static final RegistryObject<Attribute> BACKSTABDAMAGE = ATTRIBUTES.register("backstab_damage", () -> (new RangedAttribute("attribute." + Backstabreforged.MODID + ".backstab_damage", 100, 0, 100000000)).setSyncable(true));
    public static final RegistryObject<Attribute> VISIBILITYTIME = ATTRIBUTES.register("visible_time", () -> (new RangedAttribute("attribute." + Backstabreforged.MODID + ".visible_time", 100, 0, 100000000)).setSyncable(true));
    public static final RegistryObject<Attribute> BOUNSDAMAGE = ATTRIBUTES.register("bouns_damage", () -> (new RangedAttribute("attribute." + Backstabreforged.MODID + ".bouns_damage", 0, -100000000, 100000000)).setSyncable(true));
    @SubscribeEvent
    public static void register(FMLConstructModEvent event) {
        event.enqueueWork(() -> {
            ATTRIBUTES.register(FMLJavaModLoadingContext.get().getModEventBus());
        });
    }
    @SubscribeEvent
    public static void addAttributes(EntityAttributeModificationEvent event) {
        event.add(EntityType.PLAYER, BACKSTABDAMAGE.get());
        event.add(EntityType.PLAYER, VISIBILITYTIME.get());
        event.add(EntityType.PLAYER, BOUNSDAMAGE.get());
    }
    @Mod.EventBusSubscriber
    private class Utils {
        @SubscribeEvent
        public static void persistAttributes(PlayerEvent.Clone event) {
            Player oldP = event.getOriginal();
            Player newP = (Player) event.getEntity();
            newP.getAttribute(BACKSTABDAMAGE.get()).setBaseValue(oldP.getAttribute(BACKSTABDAMAGE.get()).getBaseValue());
            newP.getAttribute(VISIBILITYTIME.get()).setBaseValue(oldP.getAttribute(VISIBILITYTIME.get()).getBaseValue());
            newP.getAttribute(BOUNSDAMAGE.get()).setBaseValue(oldP.getAttribute(BOUNSDAMAGE.get()).getBaseValue());
        }
    }

}
