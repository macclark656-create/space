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
import io.redspace.ironsspellbooks.capabilities.magic.RecastInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import io.redspace.ironsspellbooks.damage.DamageSources;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/** Partial Quick Strike port. Recast sequence, original slash animation and
 * custom visual entity are pending; lightning is a temporary school mapping. */
public class QuickStrikeSpell extends AbstractSpell {
    private static final ResourceLocation ID =
            ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "quick_strike");
    private final DefaultConfig config = new DefaultConfig()
            .setMinRarity(SpellRarity.LEGENDARY)
            .setSchoolResource(SchoolRegistry.LIGHTNING_RESOURCE)
            .setMaxLevel(5)
            .setCooldownSeconds(16)
            .setAllowCrafting(false)
            .build();

    public QuickStrikeSpell() {
        manaCostPerLevel = 15;
        baseManaCost = 50;
        baseSpellPower = 5;
        spellPowerPerLevel = 3;
        castTime = 6;
    }

    private float getDamage(int spellLevel, LivingEntity caster) {
        // The reference adds weapon damage to spell power divided by 1.5.
        // ATTACK_DAMAGE is the available 1.21.1 weapon-damage approximation.
        return getSpellPower(spellLevel, caster) / 1.5f
                + (float) caster.getAttributeValue(Attributes.ATTACK_DAMAGE);
    }

    /** Limit the strike to the forward arc rather than hitting behind the caster. */
    private boolean inStrikeArc(LivingEntity caster, LivingEntity target) {
        Vec3 toward = target.getBoundingBox().getCenter()
                .subtract(caster.getEyePosition());
        if (toward.lengthSqr() < 1.0e-6) return true;
        return caster.getLookAngle().dot(toward.normalize()) >= 0.5;
    }

    @Override public int getRecastCount(int spellLevel, LivingEntity caster) { return spellLevel; }
    @Override public CastType getCastType() { return CastType.LONG; }
    @Override public DefaultConfig getDefaultConfig() { return config; }
    @Override public ResourceLocation getSpellResource() { return ID; }

    @Override
    public void onCast(Level level, int spellLevel, LivingEntity caster,
                       CastSource source, MagicData magicData) {
        if (level instanceof ServerLevel server) {
            // The original grants level-dependent recasts for 300 ticks.
            var recasts = magicData.getPlayerRecasts();
            if (!recasts.hasRecastForSpell(getSpellId())) {
                recasts.addRecast(new RecastInstance(getSpellId(), spellLevel,
                        getRecastCount(spellLevel, caster), 300, source, null), magicData);
            }
            double reach = 3.25;
            Vec3 center = caster.position().add(0, caster.getBbHeight() * 0.3, 0)
                    .add(caster.getLookAngle().scale(reach));
            AABB area = new AABB(center, center).inflate(reach * 2, reach, reach * 2);
            for (LivingEntity target : server.getEntitiesOfClass(LivingEntity.class, area,
                    t -> t != caster && t.isAlive() && !caster.isAlliedTo(t)
                            && caster.distanceToSqr(t) < reach * reach
                            && caster.hasLineOfSight(t)
                            && inStrikeArc(caster, t))) {
                DamageSources.applyDamage(target, getDamage(spellLevel, caster),
                        getDamageSource(caster).setIFrames(0).setLifestealPercent(0.35f));
            }
            server.sendParticles(ParticleTypes.ELECTRIC_SPARK, center.x, center.y, center.z,
                    18, 0.5, 0.3, 0.5, 0.05);
        }
        super.onCast(level, spellLevel, caster, source, magicData);
    }
}
