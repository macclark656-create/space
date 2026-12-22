package com.ashenremnants.effect;

import com.ashenremnants.AshenRemnants;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

/** The reference cloak buff grants 20% movement speed and projectile damage.
 * The projectile damage attribute is not yet ported.
 */
public class PestilenceCloakBuffEffect extends MobEffect {
    public PestilenceCloakBuffEffect() {
        super(MobEffectCategory.BENEFICIAL, 5025616);
        addAttributeModifier(Attributes.MOVEMENT_SPEED,
                ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "pestilence_cloak_speed"),
                0.2, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
    }
}
