package com.ashenremnants.client;

import com.ashenremnants.AshenRemnants;
import com.ashenremnants.client.model.GodKillerDartModel;
import com.ashenremnants.entity.GodKillerDartEntity;
import com.ashenremnants.registry.ModGodKillerDarts;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

/** Client-only renderer for the independently modeled Auric God Killer Dart. */
@EventBusSubscriber(modid = AshenRemnants.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class GodKillerDartClient {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(
            AshenRemnants.MODID, "textures/entity/projectile/god_killer_dart.png");

    private GodKillerDartClient() {}

    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(GodKillerDartModel.LAYER, GodKillerDartModel::createLayer);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModGodKillerDarts.GOD_KILLER_DART.get(), GodKillerDartRenderer::new);
    }

    private static final class GodKillerDartRenderer extends EntityRenderer<GodKillerDartEntity> {
        private final GodKillerDartModel model;

        private GodKillerDartRenderer(EntityRendererProvider.Context context) {
            super(context);
            this.model = new GodKillerDartModel(context.bakeLayer(GodKillerDartModel.LAYER));
            this.shadowRadius = 0.08F;
        }

        @Override
        public void render(GodKillerDartEntity entity, float entityYaw, float partialTick,
                           PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
            poseStack.pushPose();
            poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - entity.getYRot()));
            poseStack.mulPose(Axis.XP.rotationDegrees(-entity.getXRot()));
            model.setupAnim(entity, 0.0F, 0.0F, entity.tickCount + partialTick, 0.0F, 0.0F);
            model.renderToBuffer(poseStack, buffer.getBuffer(RenderType.entityCutoutNoCull(TEXTURE)),
                    packedLight, OverlayTexture.NO_OVERLAY, 255, 255, 255, 255);
            poseStack.popPose();
            super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
        }

        @Override
        public ResourceLocation getTextureLocation(GodKillerDartEntity entity) {
            return TEXTURE;
        }
    }
}
