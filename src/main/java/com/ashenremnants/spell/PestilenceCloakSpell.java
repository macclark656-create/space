package com.ashenremnants.spell;

import com.ashenremnants.AshenRemnants;
import com.ashenremnants.registry.ModEffects;
import io.redspace.ironsspellbooks.api.config.DefaultConfig;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.registry.SchoolRegistry;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import io.redspace.ironsspellbooks.api.spells.CastSource;
import io.redspace.ironsspellbooks.api.spells.CastType;
import io.redspace.ironsspellbooks.api.spells.SpellRarity;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

/** Partial port: source radius and lifetime; custom cloud visuals and owner buff pending. */
public class PestilenceCloakSpell extends AbstractSpell {
    private static final ResourceLocation ID =
            ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "pestilence_cloak");
    private final DefaultConfig config = new DefaultConfig()
            .setMinRarity(SpellRarity.RARE)
            .setSchoolResource(SchoolRegistry.NATURE_RESOURCE)
            .setMaxLevel(3)
            .setCooldownSeconds(45)
            .setAllowCrafting(false)
            .build();

    public PestilenceCloakSpell() {
        baseManaCost = 100;
        manaCostPerLevel = 25;
        baseSpellPower = 1;
        spellPowerPerLevel = 1;
        castTime = 0;
    }

    @Override public CastType getCastType() { return CastType.INSTANT; }
    @Override public DefaultConfig getDefaultConfig() { return config; }
    @Override public ResourceLocation getSpellResource() { return ID; }

    @Override
    public void onCast(Level level, int spellLevel, LivingEntity caster,
                       CastSource source, MagicData magicData) {
        if (!level.isClientSide) {
            int rank = Math.max(1, Math.min(3, spellLevel));
            AreaEffectCloud cloud = new AreaEffectCloud(level, caster.getX(), caster.getY(), caster.getZ());
            cloud.setOwner(caster);
            cloud.setRadius(5.0F + 2.5F * (rank - 1));
            cloud.setDuration(200 + 100 * (rank - 1));
            cloud.setWaitTime(0);
            cloud.setRadiusPerTick(0);
            cloud.setRadiusOnUse(0);
            cloud.setDurationOnUse(0);
            cloud.setParticle(ParticleTypes.ENTITY_EFFECT);
            cloud.addEffect(new MobEffectInstance(ModEffects.PLAGUE, 200, rank - 1));
            level.addFreshEntity(cloud);
        }
        super.onCast(level, spellLevel, caster, source, magicData);
    }
}
