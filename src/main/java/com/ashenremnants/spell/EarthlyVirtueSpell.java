package com.ashenremnants.spell;

import com.ashenremnants.AshenRemnants;
import io.redspace.ironsspellbooks.api.config.DefaultConfig;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.registry.SchoolRegistry;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import io.redspace.ironsspellbooks.api.spells.CastSource;
import io.redspace.ironsspellbooks.api.spells.CastType;
import io.redspace.ironsspellbooks.api.spells.SpellAnimations;
import io.redspace.ironsspellbooks.api.spells.SpellRarity;
import io.redspace.ironsspellbooks.api.util.AnimationHolder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

/** Partial Earthly Virtue implementation: allied healing and cast particles.
 * Source ground effects, hostile effects and final art remain unimplemented.
 */
public class EarthlyVirtueSpell extends AbstractSpell {
    private static final ResourceLocation ID =
            ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "earthly_virtue");
    private final DefaultConfig config = new DefaultConfig()
            .setMinRarity(SpellRarity.RARE)
            .setSchoolResource(SchoolRegistry.HOLY_RESOURCE)
            .setMaxLevel(3)
            .setCooldownSeconds(60)
            .setAllowCrafting(false)
            .build();

    public EarthlyVirtueSpell() {
        this.manaCostPerLevel = 15;
        this.baseManaCost = 75;
        this.baseSpellPower = 4;
        this.spellPowerPerLevel = 1;
        this.castTime = 15;
    }

    @Override public CastType getCastType() { return CastType.LONG; }
    @Override public DefaultConfig getDefaultConfig() { return config; }
    @Override public ResourceLocation getSpellResource() { return ID; }
    @Override public AnimationHolder getCastStartAnimation() { return SpellAnimations.PREPARE_CROSS_ARMS; }
    @Override public AnimationHolder getCastFinishAnimation() { return SpellAnimations.CAST_T_POSE; }

    @Override
    public void onCast(Level level, int spellLevel, LivingEntity entity,
                       CastSource source, MagicData magicData) {
        if (level instanceof ServerLevel server) {
            // The reference spell includes healing. Restrict this partial implementation
            // to the caster and explicitly allied living entities.
            float healing = 4.0f + Math.max(0, Math.min(3, spellLevel) - 1);
            entity.heal(healing);
            for (LivingEntity ally : server.getEntitiesOfClass(LivingEntity.class,
                    entity.getBoundingBox().inflate(5.0),
                    target -> target != entity && target.isAlive()
                            && entity.isAlliedTo(target)
                            && entity.distanceToSqr(target) <= 25.0)) {
                ally.heal(healing);
            }
            // The reference places twelve shard effects around a five-block ring.
            double radius = 5.0;
            for (int i = 0; i < 12; i++) {
                double angle = 2.0 * Math.PI * i / 12.0;
                server.sendParticles(ParticleTypes.END_ROD,
                        entity.getX() + radius * Math.cos(angle),
                        entity.getY() + 0.15,
                        entity.getZ() + radius * Math.sin(angle),
                        1, 0.02, 0.08, 0.02, 0.01);
            }
            server.sendParticles(ParticleTypes.HAPPY_VILLAGER,
                    entity.getX(), entity.getY() + 0.8, entity.getZ(),
                    16, 0.35, 0.4, 0.35, 0.02);
        }
        super.onCast(level, spellLevel, entity, source, magicData);
    }
}
