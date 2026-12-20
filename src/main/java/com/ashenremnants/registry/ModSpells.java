package com.ashenremnants.registry;

import com.ashenremnants.AshenRemnants;
import com.ashenremnants.spell.ExoDischargeSpell;
import com.ashenremnants.spell.AuricTeslaSurgeSpell;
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

    public static final DeferredHolder<AbstractSpell, AuricTeslaSurgeSpell> AURIC_TESLA_SURGE =
            SPELLS.register("auric_tesla_surge", AuricTeslaSurgeSpell::new);

    private ModSpells() {}
}
