package com.fantasyclouds.backstabreforged.events;

import com.fantasyclouds.backstabreforged.Backstabreforged;
import com.fantasyclouds.backstabreforged.capabilities.ModCapabilities;
import com.fantasyclouds.backstabreforged.config.Config;
import com.fantasyclouds.backstabreforged.init.BackstabAttribute;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.Objects;

import static com.fantasyclouds.backstabreforged.events.ExposedEffectEvent.exposed;

@Mod.EventBusSubscriber
public class AttackEventHandler {

    private static boolean isBackstabbing = false;

    public AttackEventHandler() {
    }

    @SubscribeEvent
    public void onAttackEntity(AttackEntityEvent event) {
        if (!event.getEntity().level().isClientSide && event.getEntity().getAttackStrengthScale(0.5F) >= 1.0F) {
            event.getEntity().getCapability(ModCapabilities.BACKSTAB_CAPABILITY).ifPresent((backstab) -> {
                backstab.setCanBackstab(true);
            });
        }

    }

    @SubscribeEvent
    public static void onBackstabEntity(LivingHurtEvent event) {
        if (event == null || event.getEntity() == null || event.getSource().getEntity() == null) {
            return;
        }

        if (event.getSource().getEntity() instanceof Player player) {
            player.getCapability(ModCapabilities.BACKSTAB_CAPABILITY).ifPresent(backstab -> {
                LivingEntity targetEntity = event.getEntity();

                if (backstab.canBackstab()
                        && Backstabreforged.isValidItem(player.getMainHandItem())
                        && Backstabreforged.isValidEntity(targetEntity)
                        && isBehind(player, targetEntity)) {

                    isBackstabbing = true;
                    Double[] data = (Double[])Config.itemsData.getOrDefault(ForgeRegistries.ITEMS.getKey(player.getMainHandItem().getItem()).toString(), new Double[]{Config.backstabMultiplier, Config.backstabBonus});
                    float attributeModifier = (float) (Objects.requireNonNull(player.getAttribute(BackstabAttribute.BACKSTABDAMAGE.get())).getValue() / 100);
                    float strengthDamage = (float) (Objects.requireNonNull(player.getAttribute(BackstabAttribute.BOUNSDAMAGE.get())).getValue());

                    if(Config.specBackstabVisible.get()){
                        exposed(player, false);
                    }

                    event.setAmount(event.getAmount() * (data[0].floatValue() + strengthDamage) * attributeModifier + data[1].floatValue());

                    ResourceLocation soundRL = new ResourceLocation(Config.backstabSound);
                    SoundEvent sound = ForgeRegistries.SOUND_EVENTS.getValue(soundRL);
                    if (sound != null && !player.level().isClientSide()) {
                        player.level().playSound(
                                null,
                                player.getX(),
                                player.getY(),
                                player.getZ(),
                                sound,
                                SoundSource.PLAYERS,
                                (float) Config.backstabVolume,
                                (float) Config.backstabPitch
                        );
                    }
                }

                backstab.setCanBackstab(false);
            });
        }
    }

    public static boolean isBehind(Player attacker, Entity target) {
        double targetYaw = (target.getYRot() % 360.0F);
        double attackerYaw = (attacker.getYRot() % 360.0F);
        if (attackerYaw < 0.0) {
            attackerYaw += 360.0;
        }

        if (targetYaw < 0.0) {
            targetYaw += 360.0;
        }

        double backstabDegrees = (Double)Config.specDegrees.get();
        return Math.abs(targetYaw - attackerYaw) < backstabDegrees || 360.0 - Math.abs(targetYaw - attackerYaw) < backstabDegrees;
    }
}