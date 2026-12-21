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
        // GeckoLib 4's layer resolves the sibling *_glowmask.png texture and renders
        // only its marked pixels at full brightness. Keep the source mask separate.
        this.addRenderLayer(new AutoGlowingGeoLayer<>(this));
    }
}
