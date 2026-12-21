package com.ashenremnants.client;

import com.ashenremnants.item.ArsenalT1ArmorItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoArmorRenderer;
import software.bernie.geckolib.renderer.layer.AutoGlowingGeoLayer;

/** Client renderer for the independent Arsenal T1 armor geometry and texture. */
public final class ArsenalT1ArmorRenderer extends GeoArmorRenderer<ArsenalT1ArmorItem> {
    public ArsenalT1ArmorRenderer() {
        super(new GeoModel<>() {
            private final ResourceLocation model = ResourceLocation.fromNamespaceAndPath(
                    "ashenremnants", "geo/armor/arsenal_t1_armor.geo.json");
            private final ResourceLocation texture = ResourceLocation.fromNamespaceAndPath(
                    "ashenremnants", "textures/armor/arsenal_t1_armor.png");
            private final ResourceLocation animation = ResourceLocation.fromNamespaceAndPath(
                    "ashenremnants", "animations/arsenal_t1_armor.animation.json");

            @Override
            public ResourceLocation getModelResource(ArsenalT1ArmorItem animatable) {
                return model;
            }

            @Override
            public ResourceLocation getTextureResource(ArsenalT1ArmorItem animatable) {
                return texture;
            }

            @Override
            public ResourceLocation getAnimationResource(ArsenalT1ArmorItem animatable) {
                return animation;
            }
        });
        this.addRenderLayer(new AutoGlowingGeoLayer<>(this));
    }
}
