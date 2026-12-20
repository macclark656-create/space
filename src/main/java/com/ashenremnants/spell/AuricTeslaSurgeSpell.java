package com.ashenremnants.spell;

import com.ashenremnants.AshenRemnants;
import com.ashenremnants.event.AuricTeslaSet;
import io.redspace.ironsspellbooks.api.config.DefaultConfig;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.registry.SchoolRegistry;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import io.redspace.ironsspellbooks.api.spells.CastSource;
import io.redspace.ironsspellbooks.api.spells.CastType;
import io.redspace.ironsspellbooks.api.spells.SpellAnimations;
import io.redspace.ironsspellbooks.api.spells.SpellRarity;
import io.redspace.ironsspellbooks.api.util.AnimationHolder;
import io.redspace.ironsspellbooks.api.util.Utils;
import io.redspace.ironsspellbooks.capabilities.magic.MagicManager;
import io.redspace.ironsspellbooks.damage.DamageSources;
import io.redspace.ironsspellbooks.particle.BlastwaveParticleOptions;
import io.redspace.ironsspellbooks.registries.SoundRegistry;
import io.redspace.ironsspellbooks.util.ParticleHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.joml.Vector3f;

import java.util.List;
import java.util.Optional;

/**
 * Auric Tesla Surge: the Auric Tesla suit dumps stored charge in a ring around the caster.
 * Damages and briefly slows everything in range; deals +25% damage when the full
 * Auric Tesla armor set is worn.
 */
public class AuricTeslaSurgeSpell extends AbstractSpell {
    private final ResourceLocation spellId = ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "auric_tesla_surge");

    private final DefaultConfig defaultConfig = new DefaultConfig()
            .setMinRarity(SpellRarity.UNCOMMON)
            .setSchoolResource(SchoolRegistry.LIGHTNING_RESOURCE)
            .setMaxLevel(5)
            .setCooldownSeconds(24)
            .build();

    public AuricTeslaSurgeSpell() {
        this.manaCostPerLevel = 6;
        this.baseSpellPower = 6;
        this.spellPowerPerLevel = 1;
        this.castTime = 12;
        this.baseManaCost = 45;
    }

    @Override
    public List<MutableComponent> getUniqueInfo(int spellLevel, LivingEntity caster) {
        return List.of(
                Component.translatable("ui.irons_spellbooks.damage", Utils.stringTruncation(getDamage(spellLevel, caster), 2)),
                Component.translatable("ui.irons_spellbooks.radius", Utils.stringTruncation(getRadius(spellLevel), 2)),
                Component.translatable("spell.ashenremnants.auric_tesla_surge.set_bonus"));
    }

    @Override public CastType getCastType() { return CastType.LONG; }
    @Override public DefaultConfig getDefaultConfig() { return defaultConfig; }
    @Override public ResourceLocation getSpellResource() { return spellId; }

    @Override public Optional<SoundEvent> getCastStartSound() { return Optional.of(SoundRegistry.SHOCKWAVE_PREPARE.get()); }
    @Override public Optional<SoundEvent> getCastFinishSound() { return Optional.of(SoundRegistry.SHOCKWAVE_CAST.get()); }

    @Override
    public void onCast(Level level, int spellLevel, LivingEntity entity, CastSource castSource, MagicData playerMagicData) {
        float radius = getRadius(spellLevel);
        float damage = getDamage(spellLevel, entity);

        Vector3f color = new Vector3f(1f, 0.72f, 0.12f); // teal, matches the Auric Tesla palette
        MagicManager.spawnParticles(level, new BlastwaveParticleOptions(color, radius), entity.getX(), entity.getY() + .15f, entity.getZ(), 1, 0, 0, 0, 0, true);
        MagicManager.spawnParticles(level, ParticleHelper.ELECTRICITY, entity.getX(), entity.getY() + 1, entity.getZ(), 60, .3, .3, .3, 0.5f + radius * .05f, false);

        level.getEntities(entity, entity.getBoundingBox().inflate(radius), t ->
                !DamageSources.isFriendlyFireBetween(t, entity) && Utils.hasLineOfSight(level, entity, t, true)).forEach(target -> {
            if (target instanceof LivingEntity living && canHit(entity, target) && living.distanceToSqr(entity) < radius * radius) {
                DamageSources.applyDamage(target, damage, getDamageSource(entity));
                living.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 1));
                MagicManager.spawnParticles(level, ParticleHelper.ELECTRICITY, living.getX(), living.getY() + living.getBbHeight() / 2, living.getZ(),
                        10, living.getBbWidth() / 3, living.getBbHeight() / 3, living.getBbWidth() / 3, 0.1, false);
            }
        });
        super.onCast(level, spellLevel, entity, castSource, playerMagicData);
    }

    private boolean canHit(Entity owner, Entity target) {
        return target != owner && target.isAlive() && target.isPickable() && !target.isSpectator();
    }

    public float getRadius(int spellLevel) { return 6 + spellLevel; }

    public float getDamage(int spellLevel, LivingEntity caster) {
        float base = 3 + getSpellPower(spellLevel, caster) * .6f;
        return AuricTeslaSet.isWearing(caster) ? base * 1.25f : base;
    }

    @Override public AnimationHolder getCastStartAnimation() { return SpellAnimations.PREPARE_CROSS_ARMS; }
    @Override public AnimationHolder getCastFinishAnimation() { return SpellAnimations.CAST_T_POSE; }
}
