package com.ashenremnants.registry;

import com.ashenremnants.AshenRemnants;
import com.ashenremnants.effect.AuricChargeEffect;
import com.ashenremnants.effect.AuricExhaustionEffect;
import com.ashenremnants.effect.DreadEffect;
import com.ashenremnants.effect.GodSlayerInfernoEffect;
import com.ashenremnants.effect.PlagueEffect;
import com.ashenremnants.effect.PestilenceCloakBuffEffect;
import com.ashenremnants.effect.EarthenProtectionEffect;
import com.ashenremnants.effect.EarthenAllyEffect;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModEffects {
    public static final DeferredRegister<MobEffect> EFFECTS =
            DeferredRegister.create(Registries.MOB_EFFECT, AshenRemnants.MODID);
    public static final DeferredHolder<MobEffect, DreadEffect> DREAD =
            EFFECTS.register("dread", DreadEffect::new);

    public static final DeferredHolder<MobEffect, PlagueEffect> PLAGUE =
            EFFECTS.register("plague", PlagueEffect::new);

    public static final DeferredHolder<MobEffect, PestilenceCloakBuffEffect> PESTILENCE_CLOAK_BUFF =
            EFFECTS.register("pestilence_cloak_buff", PestilenceCloakBuffEffect::new);

    public static final DeferredHolder<MobEffect, AuricChargeEffect> AURIC_CHARGE =
            EFFECTS.register("auric_charge", AuricChargeEffect::new);

    public static final DeferredHolder<MobEffect, AuricExhaustionEffect> AURIC_EXHAUSTION =
            EFFECTS.register("auric_exhaustion", AuricExhaustionEffect::new);

    public static final DeferredHolder<MobEffect, GodSlayerInfernoEffect> GOD_SLAYER_INFERNO =
            EFFECTS.register("god_slayer_inferno", GodSlayerInfernoEffect::new);

    public static final DeferredHolder<MobEffect, EarthenProtectionEffect> EARTHEN_PROTECTION =
            EFFECTS.register("earthen_protection", EarthenProtectionEffect::new);

    public static final DeferredHolder<MobEffect, EarthenAllyEffect> EARTHEN_ALLY =
            EFFECTS.register("earthen_ally", EarthenAllyEffect::new);

    private ModEffects() {}
}
