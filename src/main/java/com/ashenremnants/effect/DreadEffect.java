package com.ashenremnants.effect;

import com.ashenremnants.AshenRemnants;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

/** Initial Dread effect port. Goal suppression and exact rank scaling are pending. */
public class DreadEffect extends MobEffect {
    public DreadEffect() {
        super(MobEffectCategory.HARMFUL, 0x21142e);
        addAttributeModifier(Attributes.ARMOR,
                ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "dread_armor"),
                -0.25, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
        addAttributeModifier(Attributes.MOVEMENT_SPEED,
                ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "dread_speed"),
                -0.3, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
    }
}
