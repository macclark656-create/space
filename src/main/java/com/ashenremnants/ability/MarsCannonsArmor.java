package com.ashenremnants.ability;

import com.ashenremnants.registry.ModItems;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;

/** Server-side equipment check shared by the Mars Cannons activation and tick paths. */
public final class MarsCannonsArmor {
    private MarsCannonsArmor() {}

    public static boolean hasFullSet(ServerPlayer player) {
        return player.isAlive() && !player.isSpectator()
                && player.getItemBySlot(EquipmentSlot.HEAD).is(ModItems.EXO_TECH_HELMET.get())
                && player.getItemBySlot(EquipmentSlot.CHEST).is(ModItems.EXO_TECH_CHESTPLATE.get())
                && player.getItemBySlot(EquipmentSlot.LEGS).is(ModItems.EXO_TECH_LEGGINGS.get())
                && player.getItemBySlot(EquipmentSlot.FEET).is(ModItems.EXO_TECH_BOOTS.get());
    }
}
