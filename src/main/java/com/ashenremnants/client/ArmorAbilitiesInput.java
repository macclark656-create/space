package com.ashenremnants.client;

import com.ashenremnants.AshenRemnants;
import com.ashenremnants.network.ArmorAbilityPayload;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import org.lwjgl.glfw.GLFW;

/** Client controls; all armor and cooldown checks happen on the server. */
@EventBusSubscriber(modid = AshenRemnants.MODID, value = Dist.CLIENT)
public final class ArmorAbilitiesInput {
    private static final String CATEGORY = "key.categories.ashenremnants";
    public static final KeyMapping AURIC_DASH =
            new KeyMapping("key.ashenremnants.auric_dash", GLFW.GLFW_KEY_H, CATEGORY);
    public static final KeyMapping EARTHEN_PULSE =
            new KeyMapping("key.ashenremnants.earthen_pulse", GLFW.GLFW_KEY_B, CATEGORY);
    public static final KeyMapping PLAGUE_BOOST =
            new KeyMapping("key.ashenremnants.plague_boost", GLFW.GLFW_KEY_N, CATEGORY);

    private ArmorAbilitiesInput() {}

    @EventBusSubscriber(modid = AshenRemnants.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
    public static final class Registration {
        @SubscribeEvent
        public static void register(RegisterKeyMappingsEvent event) {
            event.register(AURIC_DASH);
            event.register(EARTHEN_PULSE);
            event.register(PLAGUE_BOOST);
        }
    }

    @SubscribeEvent
    public static void tick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        boolean active = mc.player != null && mc.level != null && mc.screen == null;
        consume(AURIC_DASH, ArmorAbilityPayload.AURIC_DASH, active);
        consume(EARTHEN_PULSE, ArmorAbilityPayload.EARTHEN_PULSE, active);
        consume(PLAGUE_BOOST, ArmorAbilityPayload.PLAGUE_BOOST, active);
    }

    private static void consume(KeyMapping key, int ability, boolean active) {
        while (key.consumeClick()) {
            if (active) PacketDistributor.sendToServer(new ArmorAbilityPayload(ability));
        }
    }
}
