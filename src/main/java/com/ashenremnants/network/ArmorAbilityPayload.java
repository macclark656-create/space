package com.ashenremnants.network;

import com.ashenremnants.AshenRemnants;
import com.ashenremnants.ability.ArmorAbilityHandler;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/** Small server-authoritative request for the three reference armor activations. */
public record ArmorAbilityPayload(int ability) implements CustomPacketPayload {
    public static final int AURIC_DASH = 0;
    public static final int EARTHEN_PULSE = 1;
    public static final int PLAGUE_BOOST = 2;

    public static final Type<ArmorAbilityPayload> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "armor_ability"));
    public static final StreamCodec<RegistryFriendlyByteBuf, ArmorAbilityPayload> CODEC =
            StreamCodec.composite(ByteBufCodecs.VAR_INT, ArmorAbilityPayload::ability, ArmorAbilityPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToServer(TYPE, CODEC, ArmorAbilityPayload::handle);
    }

    private static void handle(ArmorAbilityPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player)) return;
            switch (payload.ability()) {
                case AURIC_DASH -> ArmorAbilityHandler.auricDash(player);
                case EARTHEN_PULSE -> ArmorAbilityHandler.earthenPulse(player);
                case PLAGUE_BOOST -> ArmorAbilityHandler.plagueBoost(player);
                default -> { }
            }
        });
    }
}
