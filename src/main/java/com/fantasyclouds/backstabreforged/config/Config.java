package com.fantasyclouds.backstabreforged.config;


import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraftforge.common.ForgeConfigSpec;

public class Config {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.DoubleValue specBonus;
    public static final ForgeConfigSpec.DoubleValue specMultiplier;
    public static final ForgeConfigSpec.DoubleValue specDegrees;
    public static final ForgeConfigSpec.BooleanValue specSneaking;
    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> specItems;
    public static final ForgeConfigSpec.BooleanValue specItemsAll;
    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> specEntities;
    public static final ForgeConfigSpec.BooleanValue specPlayers;
    public static final ForgeConfigSpec.ConfigValue<String> specSound;
    public static final ForgeConfigSpec.DoubleValue specVolume;
    public static final ForgeConfigSpec.DoubleValue specPitch;
    public static final ForgeConfigSpec.IntValue specBackstabVisibleTime;
    public static final ForgeConfigSpec.BooleanValue specBackstabVisible;
    public static final ForgeConfigSpec.IntValue specAttackedVisibleTime;
    public static final ForgeConfigSpec.BooleanValue specAttackedVisible;
    public static final ForgeConfigSpec.BooleanValue specWhetherNormalAttackVisible;
    public static double backstabBonus;
    public static double backstabMultiplier;
    public static double backstabDegrees;
    public static boolean backstabSneaking;
    public static boolean backstabBypassArmor;
    public static boolean backstabItemsAll;
    public static boolean backstabPlayers;
    public static String backstabSound;
    public static double backstabVolume;
    public static double backstabPitch;
    public static int backstabBackstabVisibleTime;
    public static boolean backstabBackstabVisible;
    public static int backstabAttackedVisibleTime;
    public static boolean backstabAttackedVisible;
    public static boolean backstabWhetherNormalAttackVisible;
    public static List<String> items;
    public static final Map<String, Double[]> itemsData = new HashMap();
    public static List<String> entities;

    public Config() {
    }

    public static void bakeConfig() {
        backstabBonus = (Double)specBonus.get();
        backstabMultiplier = (Double)specMultiplier.get();
        backstabDegrees = (Double)specDegrees.get();
        backstabSneaking = (Boolean)specSneaking.get();
        backstabItemsAll = (Boolean)specItemsAll.get();
        backstabPlayers = (Boolean)specPlayers.get();
        backstabSound = (String)specSound.get();
        backstabVolume = (Double)specVolume.get();
        backstabPitch = (Double)specPitch.get();
        backstabBackstabVisibleTime = specBackstabVisibleTime.get();
        backstabBackstabVisible = (Boolean) specBackstabVisible.get();
        backstabAttackedVisibleTime =  specAttackedVisibleTime.get();
        backstabAttackedVisible = (Boolean) specAttackedVisible.get();
        backstabWhetherNormalAttackVisible = (Boolean) specWhetherNormalAttackVisible.get();
        items = (List)specItems.get();
        itemsData.clear();
        Iterator var0 = items.iterator();

        while(var0.hasNext()) {
            String item = (String)var0.next();
            String[] arr = item.split(",");
            if (arr.length >= 1) {
                double mult = arr.length > 1 ? Double.parseDouble(arr[1]) : backstabMultiplier;
                double bonus = arr.length > 2 ? Double.parseDouble(arr[2]) : backstabBonus;
                itemsData.put(arr[0], new Double[]{mult, bonus});
            }
        }

        entities = (List)specEntities.get();
    }

    static {
        BUILDER.push("general");
        specBonus = BUILDER.comment("Adds bonus damage on backstab with a fully charged attack [Default: 0.0]").defineInRange("bonus", 0.0, 0.0, 1000.0);
        specMultiplier = BUILDER.comment("Changes the damage multiplier [Default: 1.5]").defineInRange("multiplier", 1.5, 0.0, 1000.0);
        specDegrees = BUILDER.comment("Changes the degree needed to backstab [Default: 45]").defineInRange("degree", 45.0, 0.0, 360.0);
        specSneaking = BUILDER.comment("Requires sneaking to backstab? [Default: false]").define("sneaking", false);
        BUILDER.pop();
        BUILDER.push("items");
        specItems = BUILDER.comment("What items CAN backstab? [Format: modid:itemid,(override multiplier),(override bonus)]").defineList("items", Arrays.asList("backstabreforged:wood_dagger,1.5", "backstabreforged:stone_dagger,1.7", "backstabreforged:iron_dagger,1.8", "backstabreforged:gold_dagger,1.5", "backstabreforged:diamond_dagger,1.8", "backstabreforged:netherite_dagger,1.8,1.0"), (obj) -> {
            return obj instanceof String;
        });
        specItemsAll = BUILDER.comment("Overrides items, will enable everything (including fists) to backstab [Default: false]").define("itemsall", false);
        BUILDER.pop();
        BUILDER.push("entities");
        specEntities = BUILDER.comment("What mobs CANNOT be backstabbed? [Format: modid:entityid]").defineList("entities_blacklist", List.of("minecraft:ender_dragon"), (obj) -> {
            return obj instanceof String;
        });
        specPlayers = BUILDER.comment("Can players be backstabbed by other players?").define("players", true);
        BUILDER.pop();
        BUILDER.push("sounds");
        specSound = BUILDER.comment("Sound played when the player backstabs [Default: 'minecraft:entity.arrow.hit_player']").define("sound", "minecraft:entity.arrow.hit_player");
        specVolume = BUILDER.comment("Changes the volume of the backstab sound [Default: 0.75]").defineInRange("volume", 0.75, 0.0, 100.0);
        specPitch = BUILDER.comment("Changes the pitch of the backstab sound [Default: 0.4]").defineInRange("pitch", 0.4, 0.0, 2.0);
        BUILDER.pop();
        BUILDER.push("invisibility");
        specBackstabVisibleTime = BUILDER.comment("How long the player stays visible after backstabbing [Default: 40 ticks]").defineInRange("backstab_visible_time", 40, 0, 100000);
        specBackstabVisible = BUILDER.comment("Should the player be visible after backstabbing? [Default: true]").define("enabled_backstab_visible", true);
        specAttackedVisibleTime = BUILDER.comment("How long the player stays visible after being attacked [Default: 80 ticks]").defineInRange("attacked_visible_time", 80, 0, 100000);
        specAttackedVisible = BUILDER.comment("Should the player be visible after being attacked? [Default: true]").define("enabled_attacked_visible", true);
        specWhetherNormalAttackVisible = BUILDER.comment("Should the player be visible after a normal attack? [Default: true]").define("enabled_normal_attack_visible", false);
        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}