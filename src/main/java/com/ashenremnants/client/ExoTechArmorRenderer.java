package com.ashenremnants.client;

import com.ashenremnants.item.ExoTechArmorItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoArmorRenderer;
import software.bernie.geckolib.renderer.layer.AutoGlowingGeoLayer;

/** Renders the Mars/Exo-Tech geometry with its separate emissive glow mask. */
public final class ExoTechArmorRenderer extends GeoArmorRenderer<ExoTechArmorItem> {
    public ExoTechArmorRenderer() {
        super(new GeoModel<>() {
            private final ResourceLocation model = ResourceLocation.fromNamespaceAndPath(
                    "ashenremnants", "geo/armor/mars_armor.geo.json");
            private final ResourceLocation texture = ResourceLocation.fromNamespaceAndPath(
                    "ashenremnants", "textures/armor/mars_armor.png");
            private final ResourceLocation animation = ResourceLocation.fromNamespaceAndPath(
                    "ashenremnants", "animations/mars_armor.animation.json");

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
                return animation;
            }
        });
        // GeckoLib resolves the sibling *_glowmask.png texture and renders its
        // marked pixels at full brightness. Keep the original mask separate.
        this.addRenderLayer(new AutoGlowingGeoLayer<>(this));
    }
}
