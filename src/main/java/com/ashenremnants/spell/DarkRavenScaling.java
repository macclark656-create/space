package com.ashenremnants.spell;

/**
 * Dark Raven summon scaling, extracted from the reference spell's bytecode.
 * This is a calculation helper, not a registered spell or entity.
 */
public final class DarkRavenScaling {
    private DarkRavenScaling() {}

    /** The reference summons two additional ravens for each level after one. */
    public static int summonCount(int spellLevel) {
        return 2 + 2 * Math.max(0, spellLevel - 1);
    }

    /** Entity power is supplied by the caster's spell API; use 1 without a caster. */
    public static float health(int spellLevel, float entityPowerMultiplier) {
        return (20.0f + 5.0f * spellLevel) * entityPowerMultiplier;
    }

    /**
     * Apply the reference's additional half-strength Eldritch school modifier
     * to the spell power already calculated by the spell API.
     */
    public static float damage(float spellPower, float eldritchSchoolPower) {
        return spellPower * (1.0f + (eldritchSchoolPower - 1.0f) * 0.5f);
    }
}
