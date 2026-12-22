package com.ashenremnants.client;

import com.ashenremnants.AshenRemnants;
import com.ashenremnants.registry.ModRavens;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = AshenRemnants.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public final class RavenClientEvents {
    @SubscribeEvent public static void layers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(DarkRavenModel.LAYER, DarkRavenModel::layer);
    }
    @SubscribeEvent public static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModRavens.DARK_RAVEN.get(), DarkRavenRenderer::new);
    }
}
