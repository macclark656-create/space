package com.ashenremnants.command;

import com.ashenremnants.AshenRemnants;
import com.ashenremnants.boss.BossProgressData;
import com.ashenremnants.boss.BossType;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

import java.util.Arrays;

/** /ashenremnants bosses [mark <id> | reset] (mark/reset need op level 2). */
@EventBusSubscriber(modid = AshenRemnants.MODID)
public final class AshenCommands {
    @SubscribeEvent
    public static void register(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("ashenremnants")
                .then(Commands.literal("bosses")
                        .executes(ctx -> list(ctx.getSource()))
                        .then(Commands.literal("mark").requires(s -> s.hasPermission(2))
                                .then(Commands.argument("boss", StringArgumentType.word())
                                        .suggests((c, b) -> SharedSuggestionProvider.suggest(
                                                Arrays.stream(BossType.values()).map(BossType::id), b))
                                        .executes(ctx -> set(ctx.getSource(), StringArgumentType.getString(ctx, "boss")))))
                        .then(Commands.literal("reset").requires(s -> s.hasPermission(2))
                                .executes(ctx -> {
                                    BossProgressData.get(ctx.getSource().getServer()).clear();
                                    ctx.getSource().sendSuccess(() -> Component.literal("Boss progress cleared."), true);
                                    return 1;
                                }))));
    }

    private static int list(CommandSourceStack src) {
        BossProgressData data = BossProgressData.get(src.getServer());
        for (BossType t : BossType.values()) {
            String mark = data.isDefeated(t) ? "[x] " : (data.prerequisitesMet(t) ? "[ ] " : "[locked] ");
            src.sendSuccess(() -> Component.literal(mark + "Stage " + t.stage() + ": ")
                    .append(Component.translatable(t.langKey())), false);
        }
        return BossType.values().length;
    }

    private static int set(CommandSourceStack src, String id) {
        BossType t = BossType.byId(id);
        if (t == null) { src.sendFailure(Component.literal("Unknown boss id: " + id)); return 0; }
        BossProgressData.get(src.getServer()).markDefeated(t);
        src.sendSuccess(() -> Component.literal("Marked defeated: ").append(Component.translatable(t.langKey())), true);
        return 1;
    }

    private AshenCommands() {}
}
