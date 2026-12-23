package com.ashenremnants.effect;

import com.ashenremnants.AshenRemnants;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

/** Fifteen-second Earthen Protection pulse on the wearer. */
public final class EarthenProtectionEffect extends MobEffect {
    public EarthenProtectionEffect() {
        super(MobEffectCategory.BENEFICIAL, 0x8CBA68);
        addAttributeModifier(Attributes.ARMOR,
                ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "earthen_self_armor"),
                0.5, AttributeModifier.Operation.ADD_MULTIPLIED_BASE);
        addAttributeModifier(Attributes.ARMOR_TOUGHNESS,
                ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "earthen_self_toughness"),
                0.5, AttributeModifier.Operation.ADD_MULTIPLIED_BASE);
        addAttributeModifier(Attributes.MOVEMENT_SPEED,
                ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "earthen_self_speed"),
                -0.3, AttributeModifier.Operation.ADD_MULTIPLIED_BASE);
    }
}
