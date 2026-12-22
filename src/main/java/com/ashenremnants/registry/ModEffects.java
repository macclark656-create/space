package com.ashenremnants.registry;

import com.ashenremnants.AshenRemnants;
import com.ashenremnants.effect.DreadEffect;
import com.ashenremnants.effect.PlagueEffect;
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

    public static final DeferredHolder<MobEffect, com.ashenremnants.effect.PestilenceCloakBuffEffect> PESTILENCE_CLOAK_BUFF =
            EFFECTS.register("pestilence_cloak_buff", com.ashenremnants.effect.PestilenceCloakBuffEffect::new);

    private ModEffects() {}
}
