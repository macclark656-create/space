package com.ashenremnants.ability;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

/**
 * Server-thread-only ownership of the two summoned entities. Sessions are transient:
 * callers must create fresh entities after a restart or a dimension transition.
 * Entity implementations must also discard themselves when their owner/session is absent.
 */
public final class MarsCannonsSessions {
    private MarsCannonsSessions() {}
    private static final Map<UUID, Session> ACTIVE = new HashMap<>();
    private static final Map<UUID, Long> COOLDOWNS = new HashMap<>();
    private static final Map<UUID, UUID> SELECTED_TARGETS = new HashMap<>();
    private record Session(ServerLevel level, Entity railgun, Entity energy) {}

    /**
     * Spawn a fresh visual pair on the server thread. Factories must create new,
     * unspawned entities in the owner's level. No factory is called while a
     * session or cooldown prevents activation. A partial spawn is rolled back.
     */
    public static boolean summon(ServerPlayer owner, Supplier<? extends Entity> railFactory,
                                 Supplier<? extends Entity> energyFactory) {
        UUID id = owner.getUUID();
        ServerLevel level = owner.serverLevel();
        if (!MarsCannonsArmor.hasFullSet(owner) || ACTIVE.containsKey(id)
                || level.getServer().overworld().getGameTime() < COOLDOWNS.getOrDefault(id, 0L)) return false;
        Entity rail = railFactory.get();
        Entity energy = energyFactory.get();
        if (rail == null || energy == null || rail == energy
                || rail.level() != level || energy.level() != level
                || rail.isRemoved() || energy.isRemoved()) return false;
        boolean attached = false;
        try {
            if (!level.addFreshEntity(rail) || !level.addFreshEntity(energy)) return false;
            attached = attach(owner, rail, energy);
            return attached;
        } finally {
            if (!attached) {
                rail.discard();
                energy.discard();
            }
        }
    }

    /** Accept only a complete, distinct pair in the owner's current level. */
    public static boolean attach(ServerPlayer owner, Entity railgun, Entity energy) {
        UUID id = owner.getUUID();
        if (!MarsCannonsArmor.hasFullSet(owner) || ACTIVE.containsKey(id)
                || owner.serverLevel().getServer().overworld().getGameTime() < COOLDOWNS.getOrDefault(id, 0L)
                || railgun == energy || railgun.isRemoved() || energy.isRemoved()
                || railgun.level() != owner.level() || energy.level() != owner.level()
                || railgun.getUUID().equals(energy.getUUID())) return false;
        ACTIVE.put(id, new Session(owner.serverLevel(), railgun, energy));
        return true;
    }

    public static boolean owns(ServerPlayer owner, Entity cannon) {
        Session s = ACTIVE.get(owner.getUUID());
        return s != null && s.level() == owner.level()
                && (s.railgun() == cannon || s.energy() == cannon);
    }

    /** Dismiss only the requesting player's pair. Cooldown is in server ticks. */
    public static void dismiss(ServerPlayer owner, int cooldownTicks) {
        SELECTED_TARGETS.remove(owner.getUUID());
        Session s = ACTIVE.remove(owner.getUUID());
        if (s == null) return;
        s.railgun().discard();
        s.energy().discard();
        COOLDOWNS.put(owner.getUUID(), owner.serverLevel().getServer().overworld().getGameTime() + Math.max(0, cooldownTicks));
    }

    /** Set a manually selected target after server-side range and visibility validation. */
    public static boolean selectTarget(ServerPlayer owner, int entityId) {
        if (entityId < 0) {
            SELECTED_TARGETS.remove(owner.getUUID());
            syncTarget(owner, -1);
            return true;
        }
        if (!(owner.serverLevel().getEntity(entityId) instanceof LivingEntity target)
                || target == owner || !target.isAlive() || target.isSpectator()
                || owner.distanceToSqr(target) > 40.0 * 40.0 || !owner.hasLineOfSight(target)) return false;
        SELECTED_TARGETS.put(owner.getUUID(), target.getUUID());
        syncTarget(owner, target.getId());
        return true;
    }

    /** Returns the selected target only while it remains valid and visible. */
    public static LivingEntity selectedTarget(ServerPlayer owner) {
        UUID id = SELECTED_TARGETS.get(owner.getUUID());
        if (id == null) return null;
        Entity found = owner.serverLevel().getEntity(id);
        if (found instanceof LivingEntity target && target.isAlive() && !target.isSpectator()
                && owner.distanceToSqr(target) <= 40.0 * 40.0 && owner.hasLineOfSight(target)) return target;
        SELECTED_TARGETS.remove(owner.getUUID());
        syncTarget(owner, -1);
        return null;
    }

    private static void syncTarget(ServerPlayer owner, int entityId) {
        Session session = ACTIVE.get(owner.getUUID());
        if (session == null) return;
        if (session.railgun() instanceof com.ashenremnants.entity.MarsCannonEntity railgun) {
            railgun.setLockTargetEntityId(entityId);
        }
        if (session.energy() instanceof com.ashenremnants.entity.MarsCannonEntity energy) {
            energy.setLockTargetEntityId(entityId);
        }
    }

    public static void onServerTick(ServerTickEvent.Post event) {
        var server = event.getServer();
        var iterator = ACTIVE.entrySet().iterator();
        while (iterator.hasNext()) {
            var entry = iterator.next();
            var owner = server.getPlayerList().getPlayer(entry.getKey());
            var s = entry.getValue();
            if (owner == null || !MarsCannonsArmor.hasFullSet(owner)
                    || owner.level() != s.level() || s.railgun().isRemoved() || s.energy().isRemoved()) {
                s.railgun().discard();
                s.energy().discard();
                SELECTED_TARGETS.remove(entry.getKey());
                iterator.remove();
            }
        }
        long now = server.overworld().getGameTime();
        COOLDOWNS.entrySet().removeIf(e -> e.getValue() <= now);
    }

    /** Return only the requesting player's currently owned pair. */
    public static Entity cannon(ServerPlayer owner, boolean railgun) {
        var s = ACTIVE.get(owner.getUUID());
        if (s == null || s.level() != owner.level() || !MarsCannonsArmor.hasFullSet(owner)) return null;
        var entity = railgun ? s.railgun() : s.energy();
        return entity.isRemoved() ? null : entity;
    }

    /** Clear transient references on server shutdown. */
    public static void clear() {
        for (var s : ACTIVE.values()) {
            s.railgun().discard();
            s.energy().discard();
        }
        ACTIVE.clear();
        COOLDOWNS.clear();
        SELECTED_TARGETS.clear();
    }
}
