package com.ashenremnants.effect;

import com.ashenremnants.AshenRemnants;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

/** Short defensive/offensive buff granted by the Auric Tesla revive. */
public final class AuricChargeEffect extends MobEffect {
    public AuricChargeEffect() {
        super(MobEffectCategory.BENEFICIAL, 0x82C9B5);
        addAttributeModifier(Attributes.ARMOR,
                ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "auric_charge_armor"),
                0.5, AttributeModifier.Operation.ADD_MULTIPLIED_BASE);
        addAttributeModifier(Attributes.ARMOR_TOUGHNESS,
                ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "auric_charge_toughness"),
                0.5, AttributeModifier.Operation.ADD_MULTIPLIED_BASE);
        addAttributeModifier(Attributes.MOVEMENT_SPEED,
                ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "auric_charge_speed"),
                0.25, AttributeModifier.Operation.ADD_MULTIPLIED_BASE);
        addAttributeModifier(Attributes.ATTACK_DAMAGE,
                ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "auric_charge_damage"),
                5.0, AttributeModifier.Operation.ADD_VALUE);
    }
}
