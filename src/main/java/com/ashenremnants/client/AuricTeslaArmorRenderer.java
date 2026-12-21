package com.ashenremnants.client;

import com.ashenremnants.item.AuricTeslaArmorItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoArmorRenderer;
import software.bernie.geckolib.renderer.layer.AutoGlowingGeoLayer;

/** Client renderer for the independent Auric Tesla armor geometry and texture. */
public final class AuricTeslaArmorRenderer extends GeoArmorRenderer<AuricTeslaArmorItem> {
    public AuricTeslaArmorRenderer() {
        super(new GeoModel<>() {
            private final ResourceLocation model = ResourceLocation.fromNamespaceAndPath(
                    "ashenremnants", "geo/armor/auric_tesla_armor_runtime.geo.json");
            private final ResourceLocation texture = ResourceLocation.fromNamespaceAndPath(
                    "ashenremnants", "textures/armor/auric_tesla_armor.png");
            private final ResourceLocation animation = ResourceLocation.fromNamespaceAndPath(
                    "ashenremnants", "animations/auric_tesla_armor.animation.json");

            @Override
            public ResourceLocation getModelResource(AuricTeslaArmorItem animatable) {
                return model;
            }

            @Override
            public ResourceLocation getTextureResource(AuricTeslaArmorItem animatable) {
                return texture;
            }

            @Override
            public ResourceLocation getAnimationResource(AuricTeslaArmorItem animatable) {
                return animation;
            }
        });
        this.addRenderLayer(new AutoGlowingGeoLayer<>(this));
    }
}
