package com.ashenremnants.spell;

import com.ashenremnants.AshenRemnants;
import com.ashenremnants.registry.ModRavens;
import io.redspace.ironsspellbooks.api.config.DefaultConfig;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.registry.SchoolRegistry;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import io.redspace.ironsspellbooks.api.spells.CastSource;
import io.redspace.ironsspellbooks.api.spells.CastType;
import io.redspace.ironsspellbooks.api.spells.SpellRarity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

/** Initial server-side summon integration; client presentation and recasts pending. */
public class SummonDarkRavenSpell extends AbstractSpell {
    private static final ResourceLocation ID =
            ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "summon_dark_raven");
    private final DefaultConfig config = new DefaultConfig()
            .setMinRarity(SpellRarity.LEGENDARY)
            .setSchoolResource(SchoolRegistry.FIRE_RESOURCE)
            .setMaxLevel(3).setCooldownSeconds(180).build();

    public SummonDarkRavenSpell() {
        manaCostPerLevel = 25;
        baseSpellPower = 2;
        spellPowerPerLevel = 1;
        castTime = 20;
        baseManaCost = 50;
    }
    @Override public CastType getCastType() { return CastType.LONG; }
    @Override public DefaultConfig getDefaultConfig() { return config; }
    @Override public ResourceLocation getSpellResource() { return ID; }
    @Override public void onCast(Level level, int spellLevel, LivingEntity caster,
                                 CastSource source, MagicData magicData) {
        if (level instanceof ServerLevel server) {
            for (int i = 0; i < DarkRavenScaling.summonCount(spellLevel); i++) {
                var raven = ModRavens.DARK_RAVEN.get().create(server);
                if (raven == null) continue;
                raven.moveTo(caster.getX() + Math.cos(i * Math.PI / 3) * 1.5,
                        caster.getY() + 1.5, caster.getZ() + Math.sin(i * Math.PI / 3) * 1.5,
                        caster.getYRot(), 0);
                raven.initialize(caster, DarkRavenScaling.health(spellLevel, 1),
                        DarkRavenScaling.damage(getSpellPower(spellLevel, caster), 1));
                server.addFreshEntity(raven);
            }
        }
        super.onCast(level, spellLevel, caster, source, magicData);
    }
}
