package com.ashenremnants.client;

import com.ashenremnants.AshenRemnants;

import com.ashenremnants.entity.MarsCannonEntity;
import com.ashenremnants.registry.ModMarsCannons;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

@EventBusSubscriber(modid = AshenRemnants.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class MarsCannonsClient {
    private MarsCannonsClient() {}

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModMarsCannons.RAILGUN.get(), context -> new CannonRenderer(context));
        event.registerEntityRenderer(ModMarsCannons.ENERGY.get(), context -> new CannonRenderer(context));
    }

    private static final class CannonRenderer extends GeoEntityRenderer<MarsCannonEntity> {
        CannonRenderer(EntityRendererProvider.Context context) {
            super(context, new CannonModel());
            // Preserve the original full-size cannon models. Their placement
            // follows head yaw so they turn with the player's view.
            this.scaleWidth = 1.0F;
            this.scaleHeight = 1.0F;
            this.shadowRadius = 0.25F;
            addRenderLayer(new software.bernie.geckolib.renderer.layer.AutoGlowingGeoLayer<>(this));
        }

        // GeckoLib's non-living entity path supplies a zero body yaw to its default
        // rotation hook. Read the cannon entity's interpolated rotations directly so
        // the full model follows the owner's look direction on both axes.
        @Override
        protected void applyRotations(MarsCannonEntity entity, PoseStack poseStack,
                                      float ageInTicks, float rotationYaw, float partialTick) {
            float yaw = net.minecraft.util.Mth.rotLerp(partialTick, entity.yRotO, entity.getYRot());
            float pitch = net.minecraft.util.Mth.lerp(partialTick, entity.xRotO, entity.getXRot());
            super.applyRotations(entity, poseStack, ageInTicks, yaw, partialTick);
            // Minecraft entity pitch is positive when looking down, while the Bedrock
            // cannon geometry faces local -Z. Invert pitch so the muzzle follows
            // the same vertical direction as the player's camera.
            poseStack.mulPose(Axis.XP.rotationDegrees(-pitch));
        }
    }

    private static final class CannonModel extends GeoModel<MarsCannonEntity> {
        private static ResourceLocation asset(String path) {
            return ResourceLocation.fromNamespaceAndPath("roacw", path);
        }

        private static String name(MarsCannonEntity entity) {
            return entity.isRailgun() ? "mars_railgun_cannon" : "mars_unstable_energy_cannon";
        }

        @Override public ResourceLocation getModelResource(MarsCannonEntity entity) {
            return asset("geo/entity/armorset_summon/" + name(entity) + ".geo.json");
        }

        @Override public ResourceLocation getTextureResource(MarsCannonEntity entity) {
            return asset("textures/entity/armorset_summon/" + name(entity) + ".png");
        }

        @Override public ResourceLocation getAnimationResource(MarsCannonEntity entity) {
            return ResourceLocation.fromNamespaceAndPath("roacw",
                    "animations/entity/armorset_summon/" + name(entity) + ".animation.json");
        }
    }
}
