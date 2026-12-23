package com.ashenremnants.event;

import com.ashenremnants.AshenRemnants;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

/**
 * Bounded Mars/Exo flight: up to 60 seconds of actual flying, followed by
 * 60 seconds of recharge while the complete suit remains equipped.
 * Creative and spectator flight are never modified.
 */
@EventBusSubscriber(modid = AshenRemnants.MODID)
public final class MarsFlightLimit {
    private static final String REMAINING = "ashenremnants_mars_flight_ticks";
    private static final String COOLDOWN = "ashenremnants_mars_flight_cooldown";
    private static final String GRANTED = "ashenremnants_mars_flight_granted";
    private static final int FLIGHT_TICKS = 20 * 60;
    private static final int COOLDOWN_TICKS = 20 * 60;

    private MarsFlightLimit() {}

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide() || player.isCreative() || player.isSpectator()) return;

        CompoundTag data = player.getPersistentData();
        boolean fullSet = com.ashenremnants.event.ExoSet.isWearing(player);

        if (!fullSet) {
            revoke(player, data);
            return;
        }

        int cooldown = Math.max(0, data.getInt(COOLDOWN));
        if (cooldown > 0) {
            data.putInt(COOLDOWN, cooldown - 1);
            revoke(player, data);
            showStatus(player, Math.max(0, data.getInt(REMAINING)), cooldown - 1);
            return;
        }

        int remaining = data.contains(REMAINING) ? data.getInt(REMAINING) : FLIGHT_TICKS;
        if (remaining <= 0) {
            data.putInt(REMAINING, FLIGHT_TICKS);
            data.putInt(COOLDOWN, COOLDOWN_TICKS);
            revoke(player, data);
            player.displayClientMessage(net.minecraft.network.chat.Component.literal(
                    "Mars Flight depleted — recharging for 60 seconds."), true);
            return;
        }

        if (!player.getAbilities().mayfly) {
            player.getAbilities().mayfly = true;
            data.putBoolean(GRANTED, true);
            player.onUpdateAbilities();
        }

        showStatus(player, remaining, 0);

        // The timer measures time spent airborne, not time merely wearing the set.
        if (player.getAbilities().flying) {
            remaining--;
            data.putInt(REMAINING, remaining);
            if (remaining <= 0) {
                if (data.getBoolean(GRANTED)) {
                    player.getAbilities().flying = false;
                    player.getAbilities().mayfly = false;
                    player.onUpdateAbilities();
                }
                data.putInt(REMAINING, FLIGHT_TICKS);
                data.putInt(COOLDOWN, COOLDOWN_TICKS);
                data.putBoolean(GRANTED, false);
                player.displayClientMessage(net.minecraft.network.chat.Component.literal(
                        "Mars Flight depleted — recharging for 60 seconds."), true);
            }
        } else {
            data.putInt(REMAINING, remaining);
        }
    }

    private static void showStatus(Player player, int flightTicks, int cooldownTicks) {
        if (player.tickCount % 20 != 0) return;
        int flightSeconds = Math.max(0, (flightTicks + 19) / 20);
        int rechargeSeconds = Math.max(0, (cooldownTicks + 19) / 20);
        String message = rechargeSeconds > 0
                ? "Mars Flight: recharging " + rechargeSeconds + "s"
                : "Mars Flight: " + flightSeconds + "s remaining";
        player.displayClientMessage(net.minecraft.network.chat.Component.literal(message), true);
    }

    private static void revoke(Player player, CompoundTag data) {
        if (!data.getBoolean(GRANTED)) return;
        player.getAbilities().flying = false;
        player.getAbilities().mayfly = false;
        player.onUpdateAbilities();
        data.putBoolean(GRANTED, false);
    }
}
