package com.ashenremnants.network;

import com.ashenremnants.AshenRemnants;
import com.ashenremnants.ability.MarsCannonsActivation;
import com.ashenremnants.ability.MarsCannonsSessions;
import com.ashenremnants.entity.MarsCannonEntity;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/** Server-authoritative requests; no client-supplied entity IDs or targets. */
public record MarsCannonsPayload(int action) implements CustomPacketPayload {
    public static final int SUMMON = 0, DISMISS = 1, RAILGUN = 2, ENERGY = 3;
    public static final Type<MarsCannonsPayload> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "mars_cannons"));
    public static final StreamCodec<RegistryFriendlyByteBuf, MarsCannonsPayload> CODEC =
            StreamCodec.composite(ByteBufCodecs.VAR_INT, MarsCannonsPayload::action, MarsCannonsPayload::new);

    @Override public Type<? extends CustomPacketPayload> type() { return TYPE; }

    public static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToServer(TYPE, CODEC, MarsCannonsPayload::handle);
    }

    private static void handle(MarsCannonsPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player)) return;
            switch (payload.action()) {
                case SUMMON -> MarsCannonsActivation.summon(player);
                case DISMISS -> MarsCannonsActivation.dismiss(player, 40);
                case RAILGUN, ENERGY -> {
                    var entity = MarsCannonsSessions.cannon(player, payload.action() == RAILGUN);
                    if (entity instanceof MarsCannonEntity cannon) cannon.requestAttack();
                }
                default -> { }
            }
        });
    }
}
