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
import net.minecraft.world.entity.ai.attributes.Attributes;
import io.redspace.ironsspellbooks.damage.DamageSources;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/** Partial Final Rend port. Custom slash entity and animation are pending.
 * Lightning is a temporary school mapping for the source Exo school. */
public class FinalRendSpell extends AbstractSpell {
    private static final ResourceLocation ID =
            ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "final_rend");
    private final DefaultConfig config = new DefaultConfig()
            .setMinRarity(SpellRarity.LEGENDARY)
            .setSchoolResource(SchoolRegistry.LIGHTNING_RESOURCE)
            .setMaxLevel(5)
            .setCooldownSeconds(16)
            .setAllowCrafting(false)
            .build();

    public FinalRendSpell() {
        manaCostPerLevel = 15;
        baseManaCost = 150;
        baseSpellPower = 25;
        spellPowerPerLevel = 1;
        castTime = 70;
    }

    private float getDamage(int spellLevel, LivingEntity caster) {
        // The reference multiplies spell power by 1.5 and adds weapon damage.
        // The original Exo magic power attribute is not yet ported.
        return getSpellPower(spellLevel, caster) * 1.5f
                + (float) caster.getAttributeValue(Attributes.ATTACK_DAMAGE)
                + getRecastCount(spellLevel, caster); // reference bonus damage
    }

    @Override public CastType getCastType() { return CastType.LONG; }
    @Override public DefaultConfig getDefaultConfig() { return config; }
    @Override public ResourceLocation getSpellResource() { return ID; }

    @Override
    public void onCast(Level level, int spellLevel, LivingEntity caster,
                       CastSource source, MagicData magicData) {
        if (level instanceof ServerLevel server) {
            double reach = 3.25;
            Vec3 center = caster.position().add(0, caster.getBbHeight() * 0.3, 0)
                    .add(caster.getLookAngle().scale(2.15));
            AABB area = new AABB(center, center).inflate(reach * 2, reach, reach * 2);
            for (LivingEntity target : server.getEntitiesOfClass(LivingEntity.class, area,
                    t -> t != caster && t.isAlive() && !caster.isAlliedTo(t)
                            && caster.distanceToSqr(t) < reach * reach
                            && caster.hasLineOfSight(t))) {
                DamageSources.applyDamage(target, getDamage(spellLevel, caster),
                        getDamageSource(caster).setIFrames(0).setLifestealPercent(1.0f));
            }
            server.sendParticles(ParticleTypes.ELECTRIC_SPARK, center.x, center.y, center.z,
                    32, 0.7, 0.4, 0.7, 0.05);
        }
        super.onCast(level, spellLevel, caster, source, magicData);
    }
}
