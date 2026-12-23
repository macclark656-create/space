package com.ashenremnants.client;

import com.ashenremnants.entity.DarkRavenEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class DarkRavenRenderer extends MobRenderer<DarkRavenEntity, DarkRavenModel> {
    public DarkRavenRenderer(EntityRendererProvider.Context context) {
        super(context, new DarkRavenModel(context.bakeLayer(DarkRavenModel.LAYER)), 0.25f);
    }
    @Override public ResourceLocation getTextureLocation(DarkRavenEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(com.ashenremnants.AshenRemnants.MODID, "textures/entity/dark_raven.png");
    }
}
