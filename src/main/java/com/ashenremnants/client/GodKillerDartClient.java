package com.ashenremnants.client;

import com.ashenremnants.AshenRemnants;
import com.ashenremnants.entity.GodKillerDartEntity;
import com.ashenremnants.registry.ModGodKillerDarts;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

/**
 * Client-only renderer registration for the custom dart entity.
 * The projectile's current arrow-shaped presentation is a temporary visual
 * approximation; an original dedicated model/texture pass remains outstanding.
 */
@EventBusSubscriber(modid = AshenRemnants.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class GodKillerDartClient {
    private GodKillerDartClient() {}

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModGodKillerDarts.GOD_KILLER_DART.get(), GodKillerDartRenderer::new);
    }

    private static final class GodKillerDartRenderer extends ArrowRenderer<GodKillerDartEntity> {
        private static final ResourceLocation TEXTURE =
                ResourceLocation.withDefaultNamespace("textures/entity/projectiles/arrow.png");

        private GodKillerDartRenderer(EntityRendererProvider.Context context) {
            super(context);
        }

        @Override
        public ResourceLocation getTextureLocation(GodKillerDartEntity entity) {
            return TEXTURE;
        }
    }
}
