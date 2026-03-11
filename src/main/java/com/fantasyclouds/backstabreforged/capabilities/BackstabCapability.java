package com.fantasyclouds.backstabreforged.capabilities;

public class BackstabCapability implements IBackstab {
    private boolean canBackstab = false;

    public BackstabCapability() {
    }

    public boolean canBackstab() {
        return this.canBackstab;
    }

    public void setCanBackstab(boolean canBackstab) {
        this.canBackstab = canBackstab;
    }
}
