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
            // The source RoACW cannon geometry spans several blocks at native
            // GeckoLib scale. Shrink the rendered follower so it stays beside
            // the player instead of filling the first-person/third-person view.
            this.scaleWidth = 0.42F;
            this.scaleHeight = 0.42F;
            this.shadowRadius = 0.25F;
            addRenderLayer(new software.bernie.geckolib.renderer.layer.AutoGlowingGeoLayer<>(this));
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
