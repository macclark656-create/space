package com.ashenremnants.spell;

import com.ashenremnants.AshenRemnants;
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
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** Partial port: flight and impact are server-side; original animated model and sounds pending. */
public class BurningMeteorSpell extends AbstractSpell {
    private static final ResourceLocation ID =
            ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "burning_meteor");
    private final DefaultConfig config = new DefaultConfig()
            .setMinRarity(SpellRarity.LEGENDARY)
            .setSchoolResource(SchoolRegistry.FIRE_RESOURCE)
            .setMaxLevel(BurningMeteorParameters.MAX_LEVEL)
            .setCooldownSeconds(BurningMeteorParameters.COOLDOWN_SECONDS)
            .setAllowCrafting(false).build();

    public BurningMeteorSpell() {
        manaCostPerLevel = BurningMeteorParameters.MANA_COST_PER_LEVEL;
        baseManaCost = BurningMeteorParameters.BASE_MANA_COST;
        baseSpellPower = BurningMeteorParameters.BASE_SPELL_POWER;
        spellPowerPerLevel = BurningMeteorParameters.SPELL_POWER_PER_LEVEL;
        castTime = 20;
    }

    @Override public CastType getCastType() { return CastType.CONTINUOUS; }
    @Override public int getCastTime(int spellLevel) { return BurningMeteorParameters.castTime(spellLevel); }
    @Override public DefaultConfig getDefaultConfig() { return config; }
    @Override public ResourceLocation getSpellResource() { return ID; }

    @Override
    public void onCast(Level level, int spellLevel, LivingEntity caster,
                       CastSource source, MagicData magicData) {
        if (level instanceof ServerLevel server) {
            Vec3 eye = caster.getEyePosition();
            Vec3 end = eye.add(caster.getLookAngle().scale(BurningMeteorParameters.TARGET_RANGE));
            var hit = level.clip(new ClipContext(eye, end, ClipContext.Block.COLLIDER,
                    ClipContext.Fluid.NONE, caster));
            Vec3 target = hit.getLocation();
            BurningMeteorFlight.launch(server, caster, target,
                    BurningMeteorParameters.directDamage(this, spellLevel, caster),
                    BurningMeteorParameters.areaDamage(this, spellLevel, caster),
                    BurningMeteorParameters.meteorsPerCast(spellLevel));
        }
        super.onCast(level, spellLevel, caster, source, magicData);
    }
}
