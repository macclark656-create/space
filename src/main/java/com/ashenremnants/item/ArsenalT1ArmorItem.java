package com.ashenremnants.item;

import net.minecraft.core.Holder;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;

/** Independent Ashen Remnants implementation of the four Arsenal T1 armor items. */
public final class ArsenalT1ArmorItem extends ArmorItem {
    public ArsenalT1ArmorItem(Holder<ArmorMaterial> material, Type type, Properties properties) {
        super(material, type, properties);
    }

    @Override
    public int getEnchantmentValue() {
        return 15;
    }

    @Override
    public boolean isDamageable(ItemStack stack) {
        return false;
    }
}
