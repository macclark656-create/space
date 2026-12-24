package com.ashenremnants.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.neoforged.neoforge.common.EffectCure;

import java.util.Set;

/** Five-minute post-Charge lockout; the reference effect has no curative items. */
public final class AuricExhaustionEffect extends MobEffect {
    public AuricExhaustionEffect() {
        super(MobEffectCategory.HARMFUL, 0x945B31);
    }

    @Override
    public void fillEffectCures(Set<EffectCure> cures, MobEffectInstance effectInstance) {
        cures.clear();
    }
}
