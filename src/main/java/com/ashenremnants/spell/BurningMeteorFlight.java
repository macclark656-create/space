package com.ashenremnants.spell;

import java.util.ArrayList;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

/** Server-authoritative meteor flights. Visual entity and original dragonfire are still pending. */
public final class BurningMeteorFlight {
    private static final ArrayList<BurningMeteorFlight> ACTIVE = new ArrayList<>();
    private final ServerLevel level;
    private final LivingEntity owner;
    private final Vec3 target;
    private final float direct, area;
    private Vec3 position;
    private double speed = 0.35;
    private int age;

    private BurningMeteorFlight(ServerLevel level, LivingEntity owner, Vec3 start,
                               Vec3 target, float direct, float area) {
        this.level = level;
        this.owner = owner;
        this.position = start;
        this.target = target;
        this.direct = direct;
        this.area = area;
    }

    public static void launch(ServerLevel level, LivingEntity owner, Vec3 target,
                              float direct, float area, int count) {
        var random = owner.getRandom();
        for (int i = 0; i < count; i++) {
            double angle = random.nextDouble() * Math.PI * 2;
            double radius = Math.sqrt(random.nextDouble()) * 6;
            Vec3 end = target.add(Math.cos(angle) * radius, 0, Math.sin(angle) * radius);
            double a = random.nextDouble() * Math.PI * 2;
            double r = Math.sqrt(random.nextDouble()) * 12;
            Vec3 start = end.add(Math.cos(a) * r, 20 + random.nextDouble() * 10, Math.sin(a) * r);
            ACTIVE.add(new BurningMeteorFlight(level, owner, start, end, direct, area));
        }
    }

    public static void onServerTick(ServerTickEvent.Post event) {
        var it = ACTIVE.iterator();
        while (it.hasNext()) {
            var meteor = it.next();
            if (meteor.tick()) it.remove();
        }
    }

    private boolean tick() {
        if (!owner.isAlive() || owner.level() != level || ++age > 200
                || !level.hasChunkAt(net.minecraft.core.BlockPos.containing(position))) return true;
        Vec3 delta = target.subtract(position);
        double distance = delta.length();
        speed = Math.min(2.0, speed + 0.05);
        Vec3 next = distance <= speed ? target : position.add(delta.scale(speed / distance));
        var hit = level.clip(new ClipContext(position, next, ClipContext.Block.COLLIDER,
                ClipContext.Fluid.NONE, owner));
        if (hit.getType() != HitResult.Type.MISS) {
            impact(hit.getLocation());
            return true;
        }
        AABB path = new AABB(position, next).inflate(0.45);
        for (LivingEntity entity : level.getEntitiesOfClass(LivingEntity.class, path,
                e -> e != owner && e.isAlive() && !owner.isAlliedTo(e))) {
            entity.hurt(level.damageSources().indirectMagic(owner, owner), direct);
            entity.setRemainingFireTicks(Math.max(entity.getRemainingFireTicks(), 200));
            impact(entity.position());
            return true;
        }
        position = next;
        level.sendParticles(ParticleTypes.FLAME, position.x, position.y, position.z, 5, .18, .18, .18, .02);
        level.sendParticles(ParticleTypes.SMOKE, position.x, position.y, position.z, 2, .1, .1, .1, .01);
        if (distance <= speed) {
            impact(position);
            return true;
        }
        return false;
    }

    private void impact(Vec3 point) {
        float radius = BurningMeteorParameters.EXPLOSION_RADIUS;
        AABB bounds = new AABB(point, point).inflate(radius);
        for (LivingEntity entity : level.getEntitiesOfClass(LivingEntity.class, bounds,
                e -> e != owner && e.isAlive() && !owner.isAlliedTo(e))) {
            if (entity.distanceToSqr(point) <= radius * radius) {
                entity.hurt(level.damageSources().indirectMagic(owner, owner), area);
                entity.setRemainingFireTicks(Math.max(entity.getRemainingFireTicks(), 200));
            }
        }
        level.sendParticles(ParticleTypes.FLAME, point.x, point.y, point.z, 30, .7, .7, .7, .08);
        level.sendParticles(ParticleTypes.EXPLOSION, point.x, point.y, point.z, 1, 0, 0, 0, 0);
        level.playSound(null, point.x, point.y, point.z, SoundEvents.GENERIC_EXPLODE,
                SoundSource.PLAYERS, 1, 1);
    }
}
