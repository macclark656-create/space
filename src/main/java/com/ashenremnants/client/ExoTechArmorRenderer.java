package com.ashenremnants.client;

import com.ashenremnants.item.ExoTechArmorItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

/** Renders the unmodified Mars/Exo-Tech source geometry on equipped players. */
public final class ExoTechArmorRenderer extends GeoArmorRenderer<ExoTechArmorItem> {
    public ExoTechArmorRenderer() {
        super(new GeoModel<>() {
            private final ResourceLocation model = ResourceLocation.fromNamespaceAndPath(
                    "ashenremnants", "geo/armor/mars_armor.geo.json");
            private final ResourceLocation texture = ResourceLocation.fromNamespaceAndPath(
                    "ashenremnants", "textures/armor/mars_armor.png");

            @Override
            public ResourceLocation getModelResource(ExoTechArmorItem animatable) {
                return model;
            }

            @Override
            public ResourceLocation getTextureResource(ExoTechArmorItem animatable) {
                return texture;
            }

            @Override
            public ResourceLocation getAnimationResource(ExoTechArmorItem animatable) {
                return null;
            }
        });
    }
}
