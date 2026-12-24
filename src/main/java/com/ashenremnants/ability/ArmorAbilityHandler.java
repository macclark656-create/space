package com.ashenremnants.ability;

import com.ashenremnants.AshenRemnants;
import com.ashenremnants.registry.ModEffects;
import com.ashenremnants.registry.ModItems;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.animal.Bee;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import com.ashenremnants.entity.GodKillerDartEntity;
import com.ashenremnants.registry.ModGodKillerDarts;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.tags.DamageTypeTags;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

import java.util.Comparator;
import java.util.List;

/**
 * Server-side reference armor abilities. Cooldowns and active flight expiry
 * are stored in player persistent data so relogging cannot reset them.
 */
@EventBusSubscriber(modid = AshenRemnants.MODID)
public final class ArmorAbilityHandler {
    private static final String AURIC_REVIVE_READY = "ashenremnants_auric_revive_ready";
    private static final String AURIC_REVIVE_REMAINING = "ashenremnants_auric_revive_remaining";
    private static final String AURIC_DASH_READY = "ashenremnants_auric_dash_ready";
    private static final String EARTHEN_READY = "ashenremnants_earthen_ready";
    private static final String PLAGUE_READY = "ashenremnants_plague_ready";
    private static final String PLAGUE_UNTIL = "ashenremnants_plague_until";
    private static final String PLAGUE_GRANTED = "ashenremnants_plague_granted";
    private static final String PLAGUE_NEXT_BEE = "ashenremnants_plague_next_bee";
    private static final int PLAGUE_BEE_INTERVAL = 20 * 5;

    private static final long AURIC_REVIVE_COOLDOWN = 20L * (15 + 60 * 5); // charge duration, then five-minute exhaustion
    private static final long AURIC_DASH_COOLDOWN = 20L * 30; // compiled source: 600 ticks
    private static final long EARTHEN_COOLDOWN = 20L * 60;
    private static final int EARTHEN_DURATION = 20 * 15;
    private static final long PLAGUE_COOLDOWN = 20L * 90;
    private static final int PLAGUE_DURATION = 20 * 20;

    private ArmorAbilityHandler() {}

    private static long now(ServerPlayer player) {
        return player.getServer().overworld().getGameTime();
    }

    private static boolean fullAuric(ServerPlayer player) {
        return player.getItemBySlot(EquipmentSlot.HEAD).is(ModItems.AURIC_TESLA_HELMET.get())
                && player.getItemBySlot(EquipmentSlot.CHEST).is(ModItems.AURIC_TESLA_CHESTPLATE.get())
                && player.getItemBySlot(EquipmentSlot.LEGS).is(ModItems.AURIC_TESLA_LEGGINGS.get())
                && player.getItemBySlot(EquipmentSlot.FEET).is(ModItems.AURIC_TESLA_BOOTS.get());
    }

    private static boolean fullEarthen(ServerPlayer player) {
        return player.getItemBySlot(EquipmentSlot.HEAD).is(ModItems.EARTHEN_PALADIN_HELMET.get())
                && player.getItemBySlot(EquipmentSlot.CHEST).is(ModItems.EARTHEN_PALADIN_CHESTPLATE.get())
                && player.getItemBySlot(EquipmentSlot.LEGS).is(ModItems.EARTHEN_PALADIN_LEGGINGS.get())
                && player.getItemBySlot(EquipmentSlot.FEET).is(ModItems.EARTHEN_PALADIN_BOOTS.get());
    }

    private static boolean fullPlague(ServerPlayer player) {
        return player.getItemBySlot(EquipmentSlot.HEAD).is(ModItems.PLAGUEBRINGER_HELMET.get())
                && player.getItemBySlot(EquipmentSlot.CHEST).is(ModItems.PLAGUEBRINGER_CHESTPLATE.get())
                && player.getItemBySlot(EquipmentSlot.LEGS).is(ModItems.PLAGUEBRINGER_LEGGINGS.get())
                && player.getItemBySlot(EquipmentSlot.FEET).is(ModItems.PLAGUEBRINGER_BOOTS.get());
    }

    @SubscribeEvent
    public static void onPlagueBeeHit(LivingDamageEvent.Post event) {
        if (event.getSource().getEntity() instanceof Bee bee
                && bee.getPersistentData().hasUUID("ashenremnants_plague_owner")) {
            event.getEntity().addEffect(new MobEffectInstance(ModEffects.PLAGUE, 200, 0));
        }
    }

    @SubscribeEvent
    public static void onDeath(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)
                || event.getSource().is(DamageTypeTags.BYPASSES_INVULNERABILITY)) return;
        if (!player.getItemBySlot(EquipmentSlot.CHEST).is(ModItems.AURIC_TESLA_CHESTPLATE.get())) return;

        CompoundTag data = player.getPersistentData();
        long now = now(player);
        if (player.hasEffect(ModEffects.AURIC_CHARGE)
                || data.getInt(AURIC_REVIVE_REMAINING) > 0
                || data.getLong(AURIC_REVIVE_READY) > now) return;

        data.putInt(AURIC_REVIVE_REMAINING, (int) AURIC_REVIVE_COOLDOWN);
        data.putLong(AURIC_REVIVE_READY, now + AURIC_REVIVE_COOLDOWN);
        player.setHealth(10.0F);
        player.addEffect(new MobEffectInstance(ModEffects.AURIC_CHARGE, 300, 0, false, true, true));
        if (player.level() instanceof ServerLevel level) {
            level.sendParticles(ParticleTypes.TOTEM_OF_UNDYING, player.getX(), player.getY() + 1.0,
                    player.getZ(), 48, 0.8, 1.0, 0.8, 0.15);
        }
        player.displayClientMessage(net.minecraft.network.chat.Component.literal(
                "Auric Revive! Restored to 5 hearts. Ready again in about 5m15s."), true);
        event.setCanceled(true);
    }

    public static void auricDash(ServerPlayer player) {
        if (!fullAuric(player)) {
            player.displayClientMessage(net.minecraft.network.chat.Component.literal(
                    "Auric Dash requires the complete Auric Tesla set."), true);
            return;
        }
        CompoundTag data = player.getPersistentData();
        long now = now(player);
        if (data.getLong(AURIC_DASH_READY) > now) {
            sendCooldown(player, "Auric Dash", data.getLong(AURIC_DASH_READY) - now);
            return;
        }
        data.putLong(AURIC_DASH_READY, now + AURIC_DASH_COOLDOWN);

        Vec3 look = player.getLookAngle();
        Vec3 dash = new Vec3(look.x, 0.1, look.z).normalize().scale(4.0);
        player.setDeltaMovement(dash);
        player.hasImpulse = true;

        AABB hitArea = player.getBoundingBox().move(dash);
        List<LivingEntity> targets = player.level().getEntitiesOfClass(LivingEntity.class, hitArea,
                target -> target != player && target.isAlive() && !player.isAlliedTo(target));
        float healing = 0.0F;
        for (LivingEntity target : targets) {
            float healthBefore = target.getHealth();
            float absorptionBefore = target.getAbsorptionAmount();
            if (target.hurt(player.damageSources().playerAttack(player), 30.0F)) {
                // Base heal plus 20% of damage actually removed from health/absorption.
                float damageDealt = Math.max(0.0F,
                        healthBefore + absorptionBefore
                                - target.getHealth() - target.getAbsorptionAmount());
                healing += 10.0F + damageDealt * 0.20F;
                target.knockback(1.2, -dash.x, -dash.z);
            }
        }
        if (healing > 0.0F) player.heal(healing);

        spawnDarts(player);
        player.displayClientMessage(net.minecraft.network.chat.Component.literal(
                "Auric Dash! 8 God Killer Darts launched. Cooldown: 30 seconds."), true);
    }

    private static void spawnDarts(ServerPlayer player) {
        ServerLevel level = player.serverLevel();
        Vec3 look = player.getLookAngle().normalize();
        Vec3 right = look.cross(new Vec3(0, 1, 0)).normalize();
        if (right.lengthSqr() < 1.0E-4) right = new Vec3(1, 0, 0);
        Vec3 center = player.position().subtract(look.scale(2.0)).add(0, 1.0, 0);

        Monster target = level.getEntitiesOfClass(Monster.class,
                        player.getBoundingBox().inflate(24.0),
                        mob -> mob.isAlive() && mob.hasLineOfSight(player)
                                && player.distanceToSqr(mob) <= 24.0 * 24.0
                                && !player.isAlliedTo(mob))
                .stream().min(Comparator.comparingDouble(player::distanceToSqr)).orElse(null);
        // Always create the complete eight-dart volley. If no valid target is
        // available, the darts launch along the player's look direction and
        // safely expire rather than silently suppressing the ability's volley.
        for (int i = 0; i < 8; i++) {
            double angle = Math.PI * 2.0 * i / 8.0;
            Vec3 offset = right.scale(Math.cos(angle) * 0.5)
                    .add(0, Math.sin(angle) * 0.5, 0);
            GodKillerDartEntity dart = new GodKillerDartEntity(ModGodKillerDarts.GOD_KILLER_DART.get(), level);
            dart.setOwner(player);
            dart.setPos(center.add(offset));
            dart.setBaseDamage(8.0);
            dart.setHomingTarget(target);
            Vec3 aim = target == null ? look : target.getEyePosition().subtract(dart.position()).normalize();
            dart.shoot(aim.x, aim.y, aim.z, 1.4F, 0.0F);
            level.addFreshEntity(dart);
        }
    }

    public static void earthenPulse(ServerPlayer player) {
        if (!fullEarthen(player)) {
            player.displayClientMessage(net.minecraft.network.chat.Component.literal(
                    "Earthen Protection requires the complete Earthen Paladin set."), true);
            return;
        }
        CompoundTag data = player.getPersistentData();
        long now = now(player);
        if (data.getLong(EARTHEN_READY) > now) {
            sendCooldown(player, "Earthen Protection", data.getLong(EARTHEN_READY) - now);
            return;
        }
        data.putLong(EARTHEN_READY, now + EARTHEN_COOLDOWN);
        player.addEffect(new MobEffectInstance(ModEffects.EARTHEN_PROTECTION, EARTHEN_DURATION, 0, false, true, true));

        AABB area = player.getBoundingBox().inflate(10.0);
        List<Player> allies = player.level().getEntitiesOfClass(Player.class, area,
                other -> other != player && other.isAlive() && !other.isSpectator());
        for (Player ally : allies) {
            ally.addEffect(new MobEffectInstance(ModEffects.EARTHEN_ALLY, EARTHEN_DURATION, 0, false, true, true));
        }
        if (player.level() instanceof ServerLevel level) {
            level.sendParticles(ParticleTypes.HAPPY_VILLAGER, player.getX(), player.getY() + 1.0,
                    player.getZ(), 48, 2.5, 1.0, 2.5, 0.08);
        }
        player.displayClientMessage(net.minecraft.network.chat.Component.literal(
                "Earthen Protection activated! 15 seconds. Cooldown: 60 seconds."), true);
    }

    public static void plagueBoost(ServerPlayer player) {
        if (!fullPlague(player)) {
            player.displayClientMessage(net.minecraft.network.chat.Component.literal(
                    "Plaguebringer Boost requires the complete Plaguebringer set."), true);
            return;
        }
        CompoundTag data = player.getPersistentData();
        long now = now(player);
        if (data.getLong(PLAGUE_READY) > now) {
            sendCooldown(player, "Plaguebringer Boost", data.getLong(PLAGUE_READY) - now);
            return;
        }
        data.putLong(PLAGUE_READY, now + PLAGUE_COOLDOWN);
        data.putLong(PLAGUE_UNTIL, now + PLAGUE_DURATION);
        data.putLong(PLAGUE_NEXT_BEE, now + PLAGUE_BEE_INTERVAL);
        if (!player.getAbilities().mayfly) {
            player.getAbilities().mayfly = true;
            data.putBoolean(PLAGUE_GRANTED, true);
            player.onUpdateAbilities();
        } else {
            data.putBoolean(PLAGUE_GRANTED, false);
        }
        player.displayClientMessage(net.minecraft.network.chat.Component.literal(
                "Plaguebringer jets activated! 20 seconds. Cooldown: 90 seconds."), true);
    }

    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event) {
        CompoundTag original = event.getOriginal().getPersistentData();
        CompoundTag replacement = event.getEntity().getPersistentData();
        copyLongIfPresent(original, replacement, AURIC_REVIVE_READY);
        copyIntIfPresent(original, replacement, AURIC_REVIVE_REMAINING);
        copyLongIfPresent(original, replacement, AURIC_DASH_READY);
        copyLongIfPresent(original, replacement, EARTHEN_READY);
        copyLongIfPresent(original, replacement, PLAGUE_READY);
    }

    private static void copyLongIfPresent(CompoundTag source, CompoundTag target, String key) {
        if (source.contains(key)) target.putLong(key, source.getLong(key));
    }

    private static void copyIntIfPresent(CompoundTag source, CompoundTag target, String key) {
        if (source.contains(key)) target.putInt(key, source.getInt(key));
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || player.level().isClientSide()) return;
        CompoundTag data = player.getPersistentData();
        int reviveRemaining = data.getInt(AURIC_REVIVE_REMAINING);
        if (reviveRemaining > 0) {
            data.putInt(AURIC_REVIVE_REMAINING, reviveRemaining - 1);
        }

        long now = now(player);
        long until = data.getLong(PLAGUE_UNTIL);
        if (until <= 0L) return;

        if (!fullPlague(player) || now >= until) {
            revokePlagueFlight(player, data);
            data.putLong(PLAGUE_UNTIL, 0L);
            return;
        }
        // Restore this ability's permission after a reconnect/respawn if it was the source.
        if (data.getBoolean(PLAGUE_GRANTED) && !player.getAbilities().mayfly) {
            player.getAbilities().mayfly = true;
            player.onUpdateAbilities();
        }
        if (now >= data.getLong(PLAGUE_NEXT_BEE)) {
            spawnPlagueBeeWave(player);
            data.putLong(PLAGUE_NEXT_BEE, now + PLAGUE_BEE_INTERVAL);
        }
        if (player.tickCount % 20 == 0) {
            player.displayClientMessage(net.minecraft.network.chat.Component.literal(
                    "Plaguebringer Flight: " + Math.max(0, (int) ((until - now + 19) / 20)) + "s"), true);
        }
    }

    /**
     * Recreates the reference jet-boost support wave cadence. The reference uses
     * a custom PlagueBeeEntity; until that entity is independently recreated,
     * vanilla bees provide server-side targeting/attack behavior without copying
     * the reference mod's proprietary implementation or assets.
     */
    private static void spawnPlagueBeeWave(ServerPlayer player) {
        if (!(player.level() instanceof ServerLevel level)) return;
        List<LivingEntity> targets = level.getEntitiesOfClass(LivingEntity.class,
                player.getBoundingBox().inflate(24.0),
                target -> target != player && target.isAlive() && target instanceof Enemy);
        if (targets.isEmpty()) return;

        int count = 1 + player.getRandom().nextInt(3);
        for (int i = 0; i < count; i++) {
            LivingEntity target = targets.get(player.getRandom().nextInt(targets.size()));
            double angle = player.getRandom().nextDouble() * Math.PI * 2.0;
            double radius = 1.25 + player.getRandom().nextDouble() * 0.75;
            double x = player.getX() + Math.cos(angle) * radius;
            double y = player.getY() + 0.5 + player.getRandom().nextDouble() * 1.5;
            double z = player.getZ() + Math.sin(angle) * radius;

            Bee bee = new Bee(net.minecraft.world.entity.EntityType.BEE, level);
            bee.setPos(x, y, z);
            bee.setTarget(target);
            bee.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(3.0);
            bee.getPersistentData().putUUID("ashenremnants_plague_owner", player.getUUID());
            Vec3 initial = target.getEyePosition().subtract(bee.position()).normalize().scale(0.8);
            bee.setDeltaMovement(initial);
            level.addFreshEntity(bee);
        }
    }

    private static void revokePlagueFlight(ServerPlayer player, CompoundTag data) {
        if (data.getBoolean(PLAGUE_GRANTED)) {
            player.getAbilities().flying = false;
            player.getAbilities().mayfly = false;
            player.onUpdateAbilities();
            data.putBoolean(PLAGUE_GRANTED, false);
        }
        data.putLong(PLAGUE_NEXT_BEE, 0L);
    }

    private static void sendCooldown(ServerPlayer player, String name, long ticks) {
        long seconds = Math.max(1, (ticks + 19) / 20);
        player.displayClientMessage(net.minecraft.network.chat.Component.literal(
                name + " cooldown: " + seconds + "s"), true);
    }
}
