package com.ashenremnants.item;

import io.wispforest.accessories.api.AccessoryItem;
import io.wispforest.accessories.api.slot.SlotReference;
import io.wispforest.accessories.api.attributes.AccessoryAttributeBuilder;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;
import java.util.function.Supplier;

/**
 * Accessory that grants attribute modifiers while worn.
 * Attribute modifiers are supplied by Accessories so they are active only
 * while the item occupies a compatible accessory slot.
 */
public class AttributeAccessoryItem extends AccessoryItem {
    public record Mod(Supplier<Holder<Attribute>> attribute, String id, double amount, AttributeModifier.Operation op) {}

    private final List<Mod> mods;

    public AttributeAccessoryItem(Properties properties, List<Mod> mods) {
        super(properties);
        this.mods = List.copyOf(mods);
    }

    @Override
    public void getDynamicModifiers(ItemStack stack, SlotReference reference, AccessoryAttributeBuilder builder) {
        for (Mod m : mods) {
            ResourceLocation id = ResourceLocation.fromNamespaceAndPath(
                    "ashenremnants", m.id() + "/" + reference.slotName() + reference.slot());
            builder.addStackable(m.attribute().get(), id, m.amount(), m.op());
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        tooltip.add(Component.translatable("tooltip.ashenremnants.accessory.equip"));
        tooltip.add(Component.translatable("tooltip.ashenremnants.accessory.effects", mods.size()));
    }
}
