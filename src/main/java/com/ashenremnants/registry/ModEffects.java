package com.ashenremnants.registry;

import com.ashenremnants.AshenRemnants;
import com.ashenremnants.effect.DreadEffect;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModEffects {
    public static final DeferredRegister<MobEffect> EFFECTS =
            DeferredRegister.create(Registries.MOB_EFFECT, AshenRemnants.MODID);
    public static final DeferredHolder<MobEffect, DreadEffect> DREAD =
            EFFECTS.register("dread", DreadEffect::new);

    private ModEffects() {}
}
