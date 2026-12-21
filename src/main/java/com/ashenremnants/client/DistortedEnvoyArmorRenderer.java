package com.ashenremnants.client;
import com.ashenremnants.item.DistortedEnvoyArmorItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

public final class DistortedEnvoyArmorRenderer extends GeoArmorRenderer<DistortedEnvoyArmorItem> {
    public DistortedEnvoyArmorRenderer() {
        super(new GeoModel<>() {
            @Override public ResourceLocation getModelResource(DistortedEnvoyArmorItem item) {
                return ResourceLocation.fromNamespaceAndPath("ashenremnants", "geo/armor/distorted_envoy_armor.geo.json");
            }
            @Override public ResourceLocation getTextureResource(DistortedEnvoyArmorItem item) {
                return ResourceLocation.fromNamespaceAndPath("ashenremnants", "textures/armor/distorted_envoy_armor.png");
            }
            @Override public ResourceLocation getAnimationResource(DistortedEnvoyArmorItem item) {
                return ResourceLocation.fromNamespaceAndPath("ashenremnants", "animations/source_armor_empty.animation.json");
            }
        });
        
    }
}
