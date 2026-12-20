package com.ashenremnants.event;
import com.ashenremnants.registry.ModItems;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
public final class AuricTeslaSet {
 public static boolean isWearing(LivingEntity entity) {
  return entity.getItemBySlot(EquipmentSlot.HEAD).is(ModItems.AURIC_TESLA_HELMET.get())
   && entity.getItemBySlot(EquipmentSlot.CHEST).is(ModItems.AURIC_TESLA_CHESTPLATE.get())
   && entity.getItemBySlot(EquipmentSlot.LEGS).is(ModItems.AURIC_TESLA_LEGGINGS.get())
   && entity.getItemBySlot(EquipmentSlot.FEET).is(ModItems.AURIC_TESLA_BOOTS.get());
 }
 private AuricTeslaSet() {}
}
