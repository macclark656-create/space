package com.ashenremnants.item;

import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;

/** Base item pending the port of source-specific weapon behavior and rendering. */
public class SourceWeaponItem extends SwordItem {
    private final String weapon;

    public SourceWeaponItem(Tier tier, Properties properties, String weapon) {
        super(tier, properties);
        this.weapon = weapon;
    }

    public String sourceWeapon() {
        return weapon;
    }
}
