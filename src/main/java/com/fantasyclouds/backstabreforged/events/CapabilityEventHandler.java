package com.fantasyclouds.backstabreforged.events;


import com.fantasyclouds.backstabreforged.capabilities.BackstabProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class CapabilityEventHandler {
    public CapabilityEventHandler() {
    }

    @SubscribeEvent
    public void onAttachCapabilities(AttachCapabilitiesEvent<Entity> event) {
        if (event.getObject() instanceof Player) {
            event.addCapability(new ResourceLocation("backstabreforged", "backstab"), new BackstabProvider());
        }

    }
}
