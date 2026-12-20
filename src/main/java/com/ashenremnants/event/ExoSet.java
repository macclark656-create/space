package com.ashenremnants.event;

import com.ashenremnants.registry.ModItems;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;

public final class ExoSet {
    /** True when all four Exo-Tech pieces are worn. */
    public static boolean isWearing(LivingEntity e) {
        return e.getItemBySlot(EquipmentSlot.HEAD).is(ModItems.EXO_TECH_HELMET.get())
                && e.getItemBySlot(EquipmentSlot.CHEST).is(ModItems.EXO_TECH_CHESTPLATE.get())
                && e.getItemBySlot(EquipmentSlot.LEGS).is(ModItems.EXO_TECH_LEGGINGS.get())
                && e.getItemBySlot(EquipmentSlot.FEET).is(ModItems.EXO_TECH_BOOTS.get());
    }

    private ExoSet() {}
}
