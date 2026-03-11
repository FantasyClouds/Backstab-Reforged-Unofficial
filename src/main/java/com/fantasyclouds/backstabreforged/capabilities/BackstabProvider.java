package com.fantasyclouds.backstabreforged.capabilities;


import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.util.LazyOptional;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class BackstabProvider implements ICapabilitySerializable<CompoundTag> {
    private final IBackstab backstab = new BackstabCapability();
    private final LazyOptional<IBackstab> optional = LazyOptional.of(() -> {
        return this.backstab;
    });

    public BackstabProvider() {
    }

    public <T> @NotNull LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        return cap == ModCapabilities.BACKSTAB_CAPABILITY ? this.optional.cast() : LazyOptional.empty();
    }

    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        tag.putBoolean("canBackstab", this.backstab.canBackstab());
        return tag;
    }

    public void deserializeNBT(CompoundTag nbt) {
        this.backstab.setCanBackstab(nbt.getBoolean("canBackstab"));
    }
}