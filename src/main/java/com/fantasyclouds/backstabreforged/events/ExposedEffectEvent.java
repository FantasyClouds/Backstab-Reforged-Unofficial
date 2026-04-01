package com.fantasyclouds.backstabreforged.events;

import com.fantasyclouds.backstabreforged.config.Config;
import com.fantasyclouds.backstabreforged.init.BackstabAttribute;
import com.fantasyclouds.backstabreforged.init.BackstabMobEffect;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.living.MobEffectEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.jetbrains.annotations.NotNull;


@Mod.EventBusSubscriber
public class ExposedEffectEvent {
    private static final String INVISIBILITY_DURATION_KEY = "Remain_Invisibility_Time";

    @SubscribeEvent
    public static void onAttack(@NotNull AttackEntityEvent event) {
        if (Config.specWhetherNormalAttackVisible.get()) {
            exposed(event.getEntity(), false);
        }
    }

    @SubscribeEvent
    public static void onHurt(@NotNull LivingHurtEvent event) {
        if (event.getEntity() instanceof Player player) {
            if (Config.specAttackedVisible.get()) {
                exposed(player, true);
            }
        }
    }

    @SubscribeEvent
    public static void onEffectExpired(MobEffectEvent.Expired event) {
        if (!BackstabMobEffect.EXPOSED.isPresent()) {
            return;
        }

        if (!(event.getEntity() instanceof Player player)) {
            return;
        }
        if (event.getEffectInstance().getEffect() == BackstabMobEffect.EXPOSED.get()) {
            CompoundTag playerData = player.getPersistentData();

            if (!playerData.contains(INVISIBILITY_DURATION_KEY)) {
                return;
            }

            int remainInvisibilityTime = playerData.getInt(INVISIBILITY_DURATION_KEY);
            // 恢复隐身效果（仅当时长>0时添加）
            if (remainInvisibilityTime > 0) {
                player.addEffect(new MobEffectInstance(
                        MobEffects.INVISIBILITY,
                        remainInvisibilityTime,
                        0,
                        false,
                        false
                ));
            }
        }
    }

    public static void exposed(Player player, boolean isAttackedTime) {
        MobEffectInstance invisibilityEffect = player.getEffect(MobEffects.INVISIBILITY);
        if (invisibilityEffect == null || invisibilityEffect.getDuration() <= 0) {
            return; // 无隐身效果，无需处理
        }
        MobEffectInstance exposeEffect = player.getEffect(BackstabMobEffect.EXPOSED.get());
        CompoundTag playerData = player.getPersistentData();
        int remainInvisibilityTime = 0;

        if (exposeEffect == null || exposeEffect.getDuration() <= 0) {
            // 如果第一次暴露则直接加固定暴露时间
            if(isAttackedTime){
                remainInvisibilityTime = invisibilityEffect.getDuration() - Config.specAttackedVisibleTime.get();
            } else {
                remainInvisibilityTime = invisibilityEffect.getDuration() - Config.specBackstabVisibleTime.get();
            }

        } else {
            int exposeTime = exposeEffect.getDuration();
            if(isAttackedTime){
                remainInvisibilityTime = invisibilityEffect.getDuration() - (Config.specAttackedVisibleTime.get() - exposeTime);
            } else {
                remainInvisibilityTime = invisibilityEffect.getDuration() - (Config.specBackstabVisibleTime.get() - exposeTime);
            }
        }

        playerData.putInt(INVISIBILITY_DURATION_KEY, remainInvisibilityTime);


        int exposeDuration = getExposeTime(player, isAttackedTime);
        player.addEffect(new MobEffectInstance(BackstabMobEffect.EXPOSED.get(), exposeDuration, 0, false, false));
    }

    public static int getExposeTime(Player player, boolean isAttackedTime) {
        // 调试：计算暴露时长

        double baseTime;
        if(isAttackedTime){
            baseTime = Config.specAttackedVisibleTime.get();
        } else {
            baseTime = Config.specBackstabVisibleTime.get();
        }

        double visibilityAttrValue = player.getAttribute(BackstabAttribute.VISIBILITYTIME.get()).getValue();
        int exposeTime = (int) Math.round(baseTime * (visibilityAttrValue / 100));

        return exposeTime;
    }
}
