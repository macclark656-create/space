package com.ashenremnants.command;

import com.ashenremnants.AshenRemnants;
import com.ashenremnants.ability.MarsCannonsActivation;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

/** Server-side test controls for the existing cannon session. */
@EventBusSubscriber(modid = AshenRemnants.MODID)
public final class MarsCannonCommands {
    private MarsCannonCommands() {}

    @SubscribeEvent
    public static void register(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("ashenremnants")
                .then(Commands.literal("mars_cannons")
                        .then(Commands.literal("summon").executes(ctx -> {
                            var player = ctx.getSource().getPlayerOrException();
                            if (!MarsCannonsActivation.summon(player)) {
                                ctx.getSource().sendFailure(Component.literal("Equip the full Exo-Tech set and check for an active session or cooldown."));
                                return 0;
                            }
                            ctx.getSource().sendSuccess(() -> Component.literal("Mars cannon session started."), false);
                            return 1;
                        }))
                        .then(Commands.literal("dismiss").executes(ctx -> {
                            var player = ctx.getSource().getPlayerOrException();
                            MarsCannonsActivation.dismiss(player, 0);
                            ctx.getSource().sendSuccess(() -> Component.literal("Mars cannon session dismissed."), false);
                            return 1;
                        }))));
    }
}
