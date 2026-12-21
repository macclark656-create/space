package com.ashenremnants.client;
import com.ashenremnants.item.FearmongerArmorItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoArmorRenderer;
import software.bernie.geckolib.renderer.layer.AutoGlowingGeoLayer;
public final class FearmongerArmorRenderer extends GeoArmorRenderer<FearmongerArmorItem> {
    public FearmongerArmorRenderer() {
        super(new GeoModel<>() {
            @Override public ResourceLocation getModelResource(FearmongerArmorItem item) {
                return ResourceLocation.fromNamespaceAndPath("ashenremnants", "geo/armor/fearmonger_armor.geo.json");
            }
            @Override public ResourceLocation getTextureResource(FearmongerArmorItem item) {
                return ResourceLocation.fromNamespaceAndPath("ashenremnants", "textures/armor/fearmonger_armor.png");
            }
            @Override public ResourceLocation getAnimationResource(FearmongerArmorItem item) {
                return ResourceLocation.fromNamespaceAndPath("ashenremnants", "animations/source_armor_empty.animation.json");
            }
        });
        this.addRenderLayer(new AutoGlowingGeoLayer<>(this));
    }
}
