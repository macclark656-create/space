package com.ashenremnants.client;
import com.ashenremnants.item.EarthenPaladinArmorItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoArmorRenderer;
import software.bernie.geckolib.renderer.layer.AutoGlowingGeoLayer;
public final class EarthenPaladinArmorRenderer extends GeoArmorRenderer<EarthenPaladinArmorItem> {
    public EarthenPaladinArmorRenderer() {
        super(new GeoModel<>() {
            @Override public ResourceLocation getModelResource(EarthenPaladinArmorItem item) {
                return ResourceLocation.fromNamespaceAndPath("ashenremnants", "geo/armor/earthen_paladin_armor.geo.json");
            }
            @Override public ResourceLocation getTextureResource(EarthenPaladinArmorItem item) {
                return ResourceLocation.fromNamespaceAndPath("ashenremnants", "textures/armor/earthen_paladin_armor.png");
            }
            @Override public ResourceLocation getAnimationResource(EarthenPaladinArmorItem item) {
                return ResourceLocation.fromNamespaceAndPath("ashenremnants", "animations/source_armor_empty.animation.json");
            }
        });
        this.addRenderLayer(new AutoGlowingGeoLayer<>(this));
    }
}
