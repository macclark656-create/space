package com.ashenremnants.registry;

import com.ashenremnants.AshenRemnants;
import com.ashenremnants.spell.ExoDischargeSpell;
import com.ashenremnants.spell.EarthlyVirtueSpell;
import com.ashenremnants.spell.DreadSpell;
import com.ashenremnants.spell.FinalRendSpell;
import com.ashenremnants.spell.QuickStrikeSpell;
import com.ashenremnants.spell.PestilenceCloakSpell;
import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/** Addon spells, registered into Iron's Spells' spell registry under our own namespace. */
public final class ModSpells {
    public static final DeferredRegister<AbstractSpell> SPELLS =
            DeferredRegister.create(SpellRegistry.SPELL_REGISTRY_KEY, AshenRemnants.MODID);

    public static final DeferredHolder<AbstractSpell, ExoDischargeSpell> EXO_DISCHARGE =
            SPELLS.register("exo_discharge", ExoDischargeSpell::new);

    public static final DeferredHolder<AbstractSpell, EarthlyVirtueSpell> EARTHLY_VIRTUE =
            SPELLS.register("earthly_virtue", EarthlyVirtueSpell::new);

    public static final DeferredHolder<AbstractSpell, DreadSpell> DREAD =
            SPELLS.register("dread", DreadSpell::new);

    public static final DeferredHolder<AbstractSpell, PestilenceCloakSpell> PESTILENCE_CLOAK =
            SPELLS.register("pestilence_cloak", PestilenceCloakSpell::new);

    public static final DeferredHolder<AbstractSpell, QuickStrikeSpell> QUICK_STRIKE =
            SPELLS.register("quick_strike", QuickStrikeSpell::new);

    public static final DeferredHolder<AbstractSpell, FinalRendSpell> FINAL_REND =
            SPELLS.register("final_rend", FinalRendSpell::new);

    public static final DeferredHolder<AbstractSpell, com.ashenremnants.spell.BurningMeteorSpell> BURNING_METEOR =
            SPELLS.register("burning_meteor", com.ashenremnants.spell.BurningMeteorSpell::new);

    public static final DeferredHolder<AbstractSpell, com.ashenremnants.spell.ImpalingColumnSpell> IMPALING_COLUMN =
            SPELLS.register("impaling_column", com.ashenremnants.spell.ImpalingColumnSpell::new);

    public static final DeferredHolder<AbstractSpell, com.ashenremnants.spell.SummonDarkRavenSpell> SUMMON_DARK_RAVEN =
            SPELLS.register("summon_dark_raven", com.ashenremnants.spell.SummonDarkRavenSpell::new);

    private ModSpells() {}
}
