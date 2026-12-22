package com.ashenremnants.spell;

import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import net.minecraft.world.entity.LivingEntity;

/**
 * Scaling recovered from RoACW 1.2.4 BurningMeteorSpell bytecode.
 * Not a registered spell: the meteor entity, targeting and visuals still need porting.
 */
public final class BurningMeteorParameters {
    public static final int BASE_MANA_COST = 10;
    public static final int MANA_COST_PER_LEVEL = 5;
    public static final int BASE_SPELL_POWER = 12;
    public static final int SPELL_POWER_PER_LEVEL = 3;
    public static final int MAX_LEVEL = 5;
    public static final double COOLDOWN_SECONDS = 30;
    public static final float EXPLOSION_RADIUS = 2.5f;
    public static final float TARGET_RANGE = 32;
    public static final float TARGET_ANGLE = 0.35f;

    private BurningMeteorParameters() {}

    public static int castTime(int level) {
        return 20 + 5 * level;
    }

    public static int meteorsPerCast(int level) {
        return 3 + level;
    }

    public static float directDamage(AbstractSpell spell, int level, LivingEntity caster) {
        return spell.getSpellPower(level, caster) * 0.5f;
    }

    public static float areaDamage(AbstractSpell spell, int level, LivingEntity caster) {
        return 2 + spell.getSpellPower(level, caster) * 0.35f;
    }
}
