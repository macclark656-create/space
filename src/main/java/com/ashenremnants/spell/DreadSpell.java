package com.ashenremnants.spell;

import com.ashenremnants.AshenRemnants;
import io.redspace.ironsspellbooks.api.config.DefaultConfig;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.registry.SchoolRegistry;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import io.redspace.ironsspellbooks.api.spells.CastSource;
import io.redspace.ironsspellbooks.api.spells.CastType;
import io.redspace.ironsspellbooks.api.spells.SpellRarity;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

/** Partial Dread implementation. Uses vanilla weakness as a temporary effect;
 * Slowness approximates the original movement penalty; the custom effect and
 * expanding pulse remain to be implemented.
 */
public class DreadSpell extends AbstractSpell {
    private static final ResourceLocation ID =
            ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "dread");
    private static final TagKey<EntityType<?>> DREAD_IMMUNE = TagKey.create(
            Registries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "dread_immune_entities"));
    private final DefaultConfig config = new DefaultConfig()
            .setMinRarity(SpellRarity.RARE)
            .setSchoolResource(SchoolRegistry.FIRE_RESOURCE)
            .setMaxLevel(5)
            .setCooldownSeconds(25)
            .setAllowCrafting(false)
            .build();

    public DreadSpell() {
        manaCostPerLevel = 10;
        baseManaCost = 50;
        baseSpellPower = 5;
        spellPowerPerLevel = 1;
        castTime = 0;
    }

    @Override public CastType getCastType() { return CastType.INSTANT; }
    @Override public DefaultConfig getDefaultConfig() { return config; }
    @Override public ResourceLocation getSpellResource() { return ID; }

    @Override
    public void onCast(Level level, int spellLevel, LivingEntity caster,
                       CastSource source, MagicData magicData) {
        if (level instanceof ServerLevel server) {
            int rank = Math.max(1, Math.min(5, spellLevel));
            double radius = 8 + 2 * (rank - 1);
            float threshold = 20 + 5 * (rank - 1);
            for (LivingEntity target : server.getEntitiesOfClass(LivingEntity.class,
                    caster.getBoundingBox().inflate(radius),
                    t -> t != caster && t.isAlive() && !caster.isAlliedTo(t)
                            && !t.getType().is(DREAD_IMMUNE)
                            && caster.distanceToSqr(t) <= radius * radius
                            && t.getHealth() <= threshold)) {
                target.addEffect(new MobEffectInstance(MobEffects.SLOWNESS,
                        100 + 20 * (rank - 1), 1));
                target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS,
                        100 + 20 * (rank - 1), rank - 1));
            }
            // Concentric smoke rings show the spell's area at the instant of casting.
            // This is a visual approximation, not a timed expanding animation.
            for (int ring = 1; ring <= 4; ring++) {
                double ringRadius = radius * ring / 4.0;
                int points = 16 * ring;
                for (int i = 0; i < points; i++) {
                    double angle = 2 * Math.PI * i / points;
                    server.sendParticles(ParticleTypes.SMOKE,
                            caster.getX() + ringRadius * Math.cos(angle),
                            caster.getY() + 0.2,
                            caster.getZ() + ringRadius * Math.sin(angle),
                            1, 0.02, 0.1, 0.02, 0.01);
                }
            }
        }
        super.onCast(level, spellLevel, caster, source, magicData);
    }
}
