package com.ashenremnants.effect;

import com.ashenremnants.AshenRemnants;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

/** Fifteen-second ally protection granted by the Earthen Paladin pulse. */
public final class EarthenAllyEffect extends MobEffect {
    public EarthenAllyEffect() {
        super(MobEffectCategory.BENEFICIAL, 0xA5C986);
        addAttributeModifier(Attributes.ARMOR,
                ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "earthen_ally_armor"),
                0.25, AttributeModifier.Operation.ADD_MULTIPLIED_BASE);
        addAttributeModifier(Attributes.ARMOR_TOUGHNESS,
                ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "earthen_ally_toughness"),
                0.25, AttributeModifier.Operation.ADD_MULTIPLIED_BASE);
    }
}
