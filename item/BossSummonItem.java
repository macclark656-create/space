package com.ashenremnants.item;

import com.ashenremnants.boss.AshenBoss;
import com.ashenremnants.boss.BossProgressData;
import com.ashenremnants.boss.BossType;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.function.Supplier;

/**
 * Generic boss summon item. Server-side checks: difficulty, progression,
 * environment, duplicate active boss and valid free space. The item is only
 * consumed when the boss actually spawns.
 */
public class BossSummonItem extends Item {
    private final BossType boss;
    private final Supplier<? extends EntityType<? extends Mob>> entityType;

    public BossSummonItem(Properties props, BossType boss, Supplier<? extends EntityType<? extends Mob>> entityType) {
        super(props.stacksTo(1));
        this.boss = boss;
        this.entityType = entityType;
    }

    public BossType boss() { return boss; }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!(level instanceof ServerLevel server)) return InteractionResultHolder.success(stack);

        if (server.getDifficulty() == Difficulty.PEACEFUL) return fail(player, stack, "summon.ashenremnants.peaceful");
        if (!BossProgressData.get(server.getServer()).prerequisitesMet(boss))
            return fail(player, stack, "summon.ashenremnants.locked");
        if (!boss.environment().allows(server, player.blockPosition()))
            return fail(player, stack, boss.environment().langKey());

        for (Entity e : server.getAllEntities())
            if (e instanceof AshenBoss b && b.bossType() == boss && e.isAlive())
                return fail(player, stack, "summon.ashenremnants.already_active");

        Mob mob = entityType.get().create(server);
        if (mob == null) return fail(player, stack, "summon.ashenremnants.cannot_spawn");

        Vec3 look = player.getLookAngle();
        Vec3 flat = new Vec3(look.x, 0, look.z).normalize();
        Vec3 pos = player.position().add(flat.scale(12.0));
        mob.moveTo(pos.x, pos.y, pos.z, player.getYRot() + 180.0F, 0.0F);
        if (!server.noCollision(mob)) return fail(player, stack, "summon.ashenremnants.no_space");

        BlockPos bp = mob.blockPosition();
        mob.finalizeSpawn(server, server.getCurrentDifficultyAt(bp), MobSpawnType.EVENT, null);
        server.addFreshEntity(mob);
        server.playSound(null, bp, SoundEvents.ENDER_DRAGON_GROWL, SoundSource.HOSTILE, 4.0F, 0.8F);
        server.getServer().getPlayerList().broadcastSystemMessage(
                Component.translatable("summon.ashenremnants.awakened", player.getDisplayName(),
                        Component.translatable(boss.langKey())), false);
        if (!player.getAbilities().instabuild) stack.shrink(1);
        return InteractionResultHolder.consume(stack);
    }

    private static InteractionResultHolder<ItemStack> fail(Player player, ItemStack stack, String key) {
        player.displayClientMessage(Component.translatable(key), true);
        return InteractionResultHolder.fail(stack);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext ctx, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("summon.ashenremnants.tooltip.stage", boss.stage())
                .withStyle(net.minecraft.ChatFormatting.GRAY));
        tooltip.add(Component.translatable(boss.environment().langKey()).withStyle(net.minecraft.ChatFormatting.DARK_GRAY));
    }
}
