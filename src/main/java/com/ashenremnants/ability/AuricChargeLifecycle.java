package com.ashenremnants.ability;

import com.ashenremnants.registry.ModEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;

/** Applies the reference five-minute exhaustion effect when Auric Charge ends. */
public final class AuricChargeLifecycle {
    private static final int EXHAUSTION_DURATION_TICKS = 6_000;

    private AuricChargeLifecycle() {}

    public static void onEffectExpired(MobEffectEvent.Expired event) {
        applyExhaustion(event.getEntity(), event.getEffectInstance());
    }

    public static void onEffectRemoved(MobEffectEvent.Remove event) {
        applyExhaustion(event.getEntity(), event.getEffectInstance());
    }

    private static void applyExhaustion(LivingEntity entity, MobEffectInstance instance) {
        if (instance == null || entity.level().isClientSide()
                || !instance.is(ModEffects.AURIC_CHARGE)) {
            return;
        }
        entity.addEffect(new MobEffectInstance(
                ModEffects.AURIC_EXHAUSTION, EXHAUSTION_DURATION_TICKS, 0, false, false, true));
    }
}
