package com.ashenremnants.client;

import com.ashenremnants.item.SourceWeaponItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

/** Render the original RoACW weapon geometry and texture for each item. */
public final class SourceWeaponRenderer extends GeoItemRenderer<SourceWeaponItem> {
    public SourceWeaponRenderer(String weapon) {
        super(new GeoModel<SourceWeaponItem>() {
            @Override
            public ResourceLocation getModelResource(SourceWeaponItem item) {
                return ResourceLocation.fromNamespaceAndPath("roacw", "geo/item/weapon/" + weapon + ".geo.json");
            }

            @Override
            public ResourceLocation getTextureResource(SourceWeaponItem item) {
                return ResourceLocation.fromNamespaceAndPath("roacw", "textures/item/weapon/" + weapon + ".png");
            }

            @Override
            public ResourceLocation getAnimationResource(SourceWeaponItem item) {
                return ResourceLocation.fromNamespaceAndPath("ashenremnants", "animations/source_weapon.animation.json");
            }
        });
    }
}
