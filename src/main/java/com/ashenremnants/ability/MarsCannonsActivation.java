package com.ashenremnants.ability;

import com.ashenremnants.registry.ModMarsCannons;
import net.minecraft.server.level.ServerPlayer;

/** Server-thread entry points; an approved input handler can call these later. */
public final class MarsCannonsActivation {
    private MarsCannonsActivation() {}

    public static boolean summon(ServerPlayer owner) {
        var level = owner.serverLevel();
        return MarsCannonsSessions.summon(owner, () -> {
            var cannon = ModMarsCannons.RAILGUN.get().create(level);
            if (cannon != null) cannon.initialize(owner);
            return cannon;
        }, () -> {
            var cannon = ModMarsCannons.ENERGY.get().create(level);
            if (cannon != null) cannon.initialize(owner);
            return cannon;
        });
    }

    public static void dismiss(ServerPlayer owner, int cooldownTicks) {
        MarsCannonsSessions.dismiss(owner, cooldownTicks);
    }
}
