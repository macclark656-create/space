package com.ashenremnants.event;

import com.ashenremnants.AshenRemnants;
import com.ashenremnants.registry.ModItems;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

/**
 * Passive Exo-Tech subsystem abilities. Effects are refreshed server-side while
 * the corresponding armor piece is equipped, so they survive relogs without
 * storing temporary player state.
 */
@EventBusSubscriber(modid = AshenRemnants.MODID)
public final class ExoArmorAbilities {
    private static final int REFRESH_INTERVAL = 20;
    private static final int EFFECT_DURATION = 45;

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide() || player.isSpectator()
                || player.tickCount % REFRESH_INTERVAL != 0) {
            return;
        }

        // Visor optics: enhanced low-light vision.
        if (player.getItemBySlot(EquipmentSlot.HEAD).is(ModItems.EXO_TECH_HELMET.get())) {
            refresh(player, MobEffects.NIGHT_VISION, 0);
        }

        // Cuirass dampeners: reduce incoming damage.
        if (player.getItemBySlot(EquipmentSlot.CHEST).is(ModItems.EXO_TECH_CHESTPLATE.get())) {
            refresh(player, MobEffects.DAMAGE_RESISTANCE, 0);
        }

        // Greaves actuators: improve vertical mobility.
        if (player.getItemBySlot(EquipmentSlot.LEGS).is(ModItems.EXO_TECH_LEGGINGS.get())) {
            refresh(player, MobEffects.JUMP, 0);
        }

        // Treads stabilizers: controlled descent.
        if (player.getItemBySlot(EquipmentSlot.FEET).is(ModItems.EXO_TECH_BOOTS.get())) {
            refresh(player, MobEffects.SLOW_FALLING, 0);
        }
    }

    private static void refresh(Player player, net.minecraft.core.Holder<net.minecraft.world.effect.MobEffect> effect,
                                int amplifier) {
        player.addEffect(new MobEffectInstance(effect, EFFECT_DURATION, amplifier, true, false, true));
    }

    private ExoArmorAbilities() {}
}
