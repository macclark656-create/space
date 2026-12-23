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
public record MarsCannonsPayload(int action, int targetEntityId) implements CustomPacketPayload {
    public static final int SUMMON = 0, DISMISS = 1, RAILGUN = 2, ENERGY = 3, SELECT_TARGET = 4, SPECIAL_RAILGUN = 5;
    public static final Type<MarsCannonsPayload> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "mars_cannons"));
    public static final StreamCodec<RegistryFriendlyByteBuf, MarsCannonsPayload> CODEC =
            StreamCodec.composite(ByteBufCodecs.VAR_INT, MarsCannonsPayload::action,
                    ByteBufCodecs.VAR_INT, MarsCannonsPayload::targetEntityId, MarsCannonsPayload::new);

    @Override public Type<? extends CustomPacketPayload> type() { return TYPE; }

    public static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToServer(TYPE, CODEC, MarsCannonsPayload::handle);
    }

    private static void handle(MarsCannonsPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player)) return;
            switch (payload.action()) {
                case SUMMON -> MarsCannonsActivation.summon(player);
                case SELECT_TARGET -> {
                    boolean cleared = payload.targetEntityId() < 0;
                    if (MarsCannonsSessions.selectTarget(player, payload.targetEntityId())) {
                        player.displayClientMessage(net.minecraft.network.chat.Component.literal(
                                cleared ? "Mars Cannons: automatic targeting" : "Mars Cannons: target locked"), true);
                    } else {
                        player.displayClientMessage(net.minecraft.network.chat.Component.literal(
                                "Cannot target that entity (too far away or not visible)."), true);
                    }
                }
                case DISMISS -> MarsCannonsActivation.dismiss(player, 40);
                case ENERGY -> {
                    if (payload.targetEntityId() >= 0) {
                        if (MarsCannonsSessions.selectTarget(player, payload.targetEntityId())) {
                            player.displayClientMessage(net.minecraft.network.chat.Component.literal(
                                    "Unstable Cannon: target locked"), true);
                        } else {
                            player.displayClientMessage(net.minecraft.network.chat.Component.literal(
                                    "Unstable Cannon: target rejected (not a visible living target within 40 blocks)."), true);
                        }
                    } else if (player.isCrouching()) {
                        MarsCannonsSessions.selectTarget(player, -1);
                        player.displayClientMessage(net.minecraft.network.chat.Component.literal(
                                "Unstable Cannon: target cleared"), true);
                    } else {
                        var entity = MarsCannonsSessions.cannon(player, false);
                        if (entity instanceof MarsCannonEntity cannon) {
                            player.displayClientMessage(net.minecraft.network.chat.Component.literal(
                                    cannon.requestAttack() ? "Unstable Cannon: charging" :
                                            "Unstable Cannon: not ready (cooldown or busy)."), true);
                        } else {
                            player.displayClientMessage(net.minecraft.network.chat.Component.literal(
                                    "Unstable Cannon: summon your cannons first."), true);
                        }
                    }
                }
                case RAILGUN, SPECIAL_RAILGUN -> {
                    var entity = MarsCannonsSessions.cannon(player, true);
                    if (entity instanceof MarsCannonEntity cannon) {
                        boolean started = cannon.requestAttack(payload.action() == SPECIAL_RAILGUN);
                        player.displayClientMessage(net.minecraft.network.chat.Component.literal(
                                !started ? "Railgun: not ready (cooldown or busy)." :
                                        payload.action() == SPECIAL_RAILGUN
                                                ? "Railgun: 360 spin attack charging" : "Railgun: charging"), true);
                    } else {
                        player.displayClientMessage(net.minecraft.network.chat.Component.literal(
                                "Railgun: summon your cannons first."), true);
                    }
                }
                default -> { }
            }
        });
    }
}
