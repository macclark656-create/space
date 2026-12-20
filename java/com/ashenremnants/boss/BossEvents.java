package com.ashenremnants.boss;

import com.ashenremnants.AshenRemnants;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;

@EventBusSubscriber(modid = AshenRemnants.MODID)
public final class BossEvents {
    @SubscribeEvent
    public static void onDeath(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof AshenBoss boss)) return;
        if (!(event.getEntity().level() instanceof ServerLevel level)) return;
        BossProgressData data = BossProgressData.get(level.getServer());
        if (data.markDefeated(boss.bossType())) {
            level.getServer().getPlayerList().broadcastSystemMessage(
                    Component.translatable("boss.ashenremnants.defeated", Component.translatable(boss.bossType().langKey())), false);
        }
    }

    private BossEvents() {}
}
