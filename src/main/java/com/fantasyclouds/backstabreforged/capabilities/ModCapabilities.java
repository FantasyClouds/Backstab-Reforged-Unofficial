package com.fantasyclouds.backstabreforged.capabilities;

import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;

public class ModCapabilities {
    // 背刺Capability的核心实例（替换反编译错误的new 1()）
    public static final Capability<IBackstab> BACKSTAB_CAPABILITY =
            CapabilityManager.get(new CapabilityToken<IBackstab>() {});

    // 私有构造器，防止工具类被实例化
    private ModCapabilities() {
    }
}