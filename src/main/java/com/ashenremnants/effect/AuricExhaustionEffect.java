package com.ashenremnants.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

import java.util.Collections;
import java.util.List;
import net.minecraft.world.item.ItemStack;

/** Five-minute post-Charge lockout; the reference effect has no curative items. */
public final class AuricExhaustionEffect extends MobEffect {
    public AuricExhaustionEffect() {
        super(MobEffectCategory.HARMFUL, 0x945B31);
    }

    @Override
    public List<ItemStack> getCurativeItems() {
        return Collections.emptyList();
    }
}
