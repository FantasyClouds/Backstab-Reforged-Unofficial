package com.fantasyclouds.backstabreforged.items;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraftforge.common.ForgeMod;

import java.util.UUID;

public class DaggerItem extends SwordItem {
    // 攻击距离修改器的唯一UUID（静态常量，符合命名规范）
    private static final UUID REACH_MODIFIER_UUID = UUID.fromString("db38b456-7c36-4074-94a3-433b216c490a");

    // 匕首的默认属性修饰符（主手装备时生效）
    private final Multimap<Attribute, AttributeModifier> defaultModifiers;

    /**
     * 匕首构造器
     * @param tier 工具材质（如木头/石头/钻石等）
     * @param damage 基础伤害（原参数未使用，因SwordItem已封装）
     * @param attackSpeed 攻击速度
     * @param properties 物品属性（堆叠数、耐久等）
     */
    public DaggerItem(Tier tier, int damage, float attackSpeed, Item.Properties properties) {
        // 调用父类SwordItem构造器（固定基础伤害为1，使用传入的攻击速度和属性）
        super(tier, 1, attackSpeed, properties);

        // 构建属性修饰符：继承剑的默认属性 + 降低实体交互距离
        ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
        // 继承父类（剑）的主手默认属性
        builder.putAll(super.getDefaultAttributeModifiers(EquipmentSlot.MAINHAND));
        // 添加「实体交互距离-1」的修饰符（匕首攻击距离更短）
        builder.put(
                ForgeMod.ENTITY_REACH.get(),
                new AttributeModifier(
                        REACH_MODIFIER_UUID,
                        "Weapon modifier",
                        -1.0,
                        AttributeModifier.Operation.ADDITION
                )
        );
        this.defaultModifiers = builder.build();
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot equipmentSlot) {
        return equipmentSlot == EquipmentSlot.MAINHAND
                ? this.defaultModifiers
                : super.getDefaultAttributeModifiers(equipmentSlot);
    }
}