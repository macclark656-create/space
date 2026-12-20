package com.ashenremnants.item;

import io.wispforest.accessories.api.AccessoryItem;
import io.wispforest.accessories.api.slot.SlotReference;
import io.wispforest.accessories.api.attributes.AccessoryAttributeBuilder;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.function.Supplier;

/**
 * Accessory that grants attribute modifiers while worn.
 * NOTE: the Accessories API signatures used here are written from memory of
 * beta.5x and have NOT been compiled against your jar. This is the first file
 * to check if the build complains.
 */
public class AttributeAccessoryItem extends AccessoryItem {
    public record Mod(Supplier<Holder<Attribute>> attribute, String id, double amount, AttributeModifier.Operation op) {}

    private final List<Mod> mods;

    public AttributeAccessoryItem(Properties properties, List<Mod> mods) {
        super(properties);
        this.mods = mods;
    }

    @Override
    public void getDynamicModifiers(ItemStack stack, SlotReference reference, AccessoryAttributeBuilder builder) {
        for (Mod m : mods) {
            ResourceLocation id = ResourceLocation.fromNamespaceAndPath("ashenremnants", m.id() + "/" + reference.slotName() + reference.slot());
            builder.addStackable(m.attribute().get(), id, m.amount(), m.op());
        }
    }
}
