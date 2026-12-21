package com.ashenremnants.client;
import com.ashenremnants.item.PlaguebringerArmorItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoArmorRenderer;
import software.bernie.geckolib.renderer.layer.AutoGlowingGeoLayer;
public final class PlaguebringerArmorRenderer extends GeoArmorRenderer<PlaguebringerArmorItem> {
    public PlaguebringerArmorRenderer() {
        super(new GeoModel<>() {
            @Override public ResourceLocation getModelResource(PlaguebringerArmorItem item) {
                return ResourceLocation.fromNamespaceAndPath("ashenremnants", "geo/armor/plaguebringer_armor.geo.json");
            }
            @Override public ResourceLocation getTextureResource(PlaguebringerArmorItem item) {
                return ResourceLocation.fromNamespaceAndPath("ashenremnants", "textures/armor/plaguebringer_armor.png");
            }
            @Override public ResourceLocation getAnimationResource(PlaguebringerArmorItem item) {
                return ResourceLocation.fromNamespaceAndPath("ashenremnants", "animations/source_armor_empty.animation.json");
            }
        });
        this.addRenderLayer(new AutoGlowingGeoLayer<>(this));
    }
}
