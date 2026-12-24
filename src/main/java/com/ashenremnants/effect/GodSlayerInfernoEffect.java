package com.ashenremnants.effect;

import com.ashenremnants.AshenRemnants;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EntityType;

/** Reference-confirmed damage-over-time effect applied by God Killer Dart hits. */
public final class GodSlayerInfernoEffect extends MobEffect {
    private static final TagKey<EntityType<?>> BOSS_TAG = TagKey.create(
            Registries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "god_slayer_inferno_bosses"));

    public GodSlayerInfernoEffect() {
        super(MobEffectCategory.HARMFUL, 0xFF3333);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return duration % 10 == 0;
    }

    @Override
    public boolean applyEffectTick(LivingEntity entity, int amplifier) {
        if (!entity.level().isClientSide()) {
            float damage = 5.0F * (amplifier + 1);
            if (entity.getType().is(BOSS_TAG)) {
                damage *= 5.0F;
            }
            entity.hurt(entity.damageSources().magic(), damage);
        }
        return true;
    }
}
