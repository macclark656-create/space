package com.ashenremnants.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

/**
 * Visible five-minute lockout marker applied after Auric Charge ends.
 * The cooldown itself is also persisted independently by ArmorAbilityHandler.
 */
public final class AuricExhaustionEffect extends MobEffect {
    public AuricExhaustionEffect() {
        super(MobEffectCategory.HARMFUL, 0x8A8067);
    }
}
