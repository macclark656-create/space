package com.ashenremnants.client;

import com.ashenremnants.AshenRemnants;
import com.ashenremnants.network.MarsCannonsPayload;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import org.lwjgl.glfw.GLFW;

/** Rebindable controls; requests are validated by the server. */
@EventBusSubscriber(modid = AshenRemnants.MODID, value = Dist.CLIENT)
public final class MarsCannonsInput {
    private MarsCannonsInput() {}
    private static final String CATEGORY = "key.categories.ashenremnants";
    public static final KeyMapping SUMMON = new KeyMapping("key.ashenremnants.mars_summon", GLFW.GLFW_KEY_K, CATEGORY);
    public static final KeyMapping DISMISS = new KeyMapping("key.ashenremnants.mars_dismiss", GLFW.GLFW_KEY_J, CATEGORY);
    public static final KeyMapping RAIL = new KeyMapping("key.ashenremnants.mars_railgun", GLFW.GLFW_KEY_R, CATEGORY);
    public static final KeyMapping ENERGY = new KeyMapping("key.ashenremnants.mars_energy", GLFW.GLFW_KEY_G, CATEGORY);
    public static final KeyMapping TARGET = new KeyMapping("key.ashenremnants.mars_target", GLFW.GLFW_KEY_T, CATEGORY);

    @EventBusSubscriber(modid = AshenRemnants.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
    public static final class Registration {
        @SubscribeEvent
        public static void register(RegisterKeyMappingsEvent event) {
            event.register(SUMMON);
            event.register(DISMISS);
            event.register(RAIL);
            event.register(ENERGY);
            event.register(TARGET);
        }
    }

    @SubscribeEvent
    public static void tick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        boolean active = mc.player != null && mc.level != null && mc.screen == null;
        consume(SUMMON, MarsCannonsPayload.SUMMON, active);
        consume(DISMISS, MarsCannonsPayload.DISMISS, active);
        while (RAIL.consumeClick()) {
            if (active) {
                int action = net.minecraft.client.gui.screens.Screen.hasControlDown()
                        ? MarsCannonsPayload.SPECIAL_RAILGUN : MarsCannonsPayload.RAILGUN;
                PacketDistributor.sendToServer(new MarsCannonsPayload(action, -1));
            }
        }
        while (ENERGY.consumeClick()) {
            if (active) {
                int targetId = mc.player.isCrouching() ? -1
                        : mc.hitResult instanceof net.minecraft.world.phys.EntityHitResult hit
                        ? hit.getEntity().getId() : -1;
                PacketDistributor.sendToServer(new MarsCannonsPayload(MarsCannonsPayload.ENERGY, targetId));
            }
        }
        while (TARGET.consumeClick()) {
            if (active) {
                int targetId = mc.player.isCrouching() ? -1
                        : mc.hitResult instanceof net.minecraft.world.phys.EntityHitResult hit
                        ? hit.getEntity().getId() : -1;
                PacketDistributor.sendToServer(new MarsCannonsPayload(MarsCannonsPayload.SELECT_TARGET, targetId));
            }
        }
    }

    private static void consume(KeyMapping key, int action, boolean active) {
        while (key.consumeClick()) {
            if (active) PacketDistributor.sendToServer(new MarsCannonsPayload(action, -1));
        }
    }
}
