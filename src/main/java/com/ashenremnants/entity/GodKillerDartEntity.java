package com.ashenremnants.entity;

import java.util.UUID;

import com.ashenremnants.registry.ModEffects;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.entity.ambient.AmbientCreature;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.Level;

/**
 * Independently implemented Auric Tesla dart.
 * Server-side steering, target acquisition and hit handling are authoritative.
 * Vanilla projectile tracking synchronizes position and velocity to clients.
 */
public class GodKillerDartEntity extends Arrow {
    private static final int HOMING_DELAY_TICKS = 6;
    private static final int MAX_LIFETIME_TICKS = 200;
    private static final int NO_TARGET_LIFETIME_TICKS = 100;
    private static final int RETARGET_INTERVAL_TICKS = 5;
    private static final double RETARGET_START_RADIUS = 10.0;
    private static final double RETARGET_RADIUS_GROWTH_PER_TICK = 0.3;
    private static final double RETARGET_MAX_RADIUS = 40.0;
    private static final double PROXIMITY_HIT_RADIUS = 1.2;
    private static final double TURN_RATE_RADIANS = Math.toRadians(14.0);
    private static final float HIT_DAMAGE = 8.0F;

    private UUID homingTargetId;
    private boolean acquiredTargetAtLeastOnce;
    private int retargetStartTick;

    public GodKillerDartEntity(EntityType<? extends Arrow> type, Level level) {
        super(type, level);
        setNoGravity(true);
        this.retargetStartTick = 0;
    }

    public void setHomingTarget(LivingEntity target) {
        if (level().isClientSide) return;
        if (target != null && isValidTarget(target)) {
            homingTargetId = target.getUUID();
            acquiredTargetAtLeastOnce = true;
        } else {
            homingTargetId = null;
            acquiredTargetAtLeastOnce = false;
            retargetStartTick = tickCount;
        }
    }

    /** Mirrors the reference's hostile LivingEntity exclusions without requiring Monster subclasses. */
    public static boolean isViableHostileTarget(LivingEntity target, Entity owner) {
        if (!target.isAlive() || target.isRemoved() || target == owner
                || target instanceof Animal
                || target instanceof WaterAnimal
                || target instanceof AmbientCreature
                || target instanceof Villager
                || target instanceof Player) {
            return false;
        }
        return !(owner instanceof LivingEntity livingOwner) || !livingOwner.isAlliedTo(target);
    }

    @Override
    public void tick() {
        if (!level().isClientSide) {
            if (tickCount >= MAX_LIFETIME_TICKS
                    || (!acquiredTargetAtLeastOnce && tickCount >= NO_TARGET_LIFETIME_TICKS)) {
                discard();
                return;
            }
            if (tickCount >= HOMING_DELAY_TICKS) steerTowardTarget();
        }

        super.tick();

        if (!level().isClientSide && !isRemoved()) {
            if (level() instanceof ServerLevel server) {
                Vec3 p = position();
                server.sendParticles(ParticleTypes.ELECTRIC_SPARK,
                        p.x, p.y, p.z, 1, 0.015, 0.015, 0.015, 0.005);
            }
            checkProximityHit();
            if (tickCount >= MAX_LIFETIME_TICKS
                    || (!acquiredTargetAtLeastOnce && tickCount >= NO_TARGET_LIFETIME_TICKS)) {
                discard();
            }
        }
    }

    private void steerTowardTarget() {
        if (!(level() instanceof ServerLevel server)) return;
        LivingEntity target = resolveTarget(server);
        if (target == null && tickCount % RETARGET_INTERVAL_TICKS == 0) {
            double elapsed = Math.max(0, tickCount - retargetStartTick);
            double radius = Math.min(RETARGET_START_RADIUS
                    + elapsed * RETARGET_RADIUS_GROWTH_PER_TICK, RETARGET_MAX_RADIUS);
            AABB search = getBoundingBox().inflate(radius);
            double radiusSquared = radius * radius;
            target = server.getEntitiesOfClass(LivingEntity.class, search,
                            candidate -> isValidTarget(candidate)
                                    && distanceToSqr(candidate) <= radiusSquared)
                    .stream().min((a, b) -> Double.compare(distanceToSqr(a), distanceToSqr(b)))
                    .orElse(null);
            if (target != null) {
                homingTargetId = target.getUUID();
                acquiredTargetAtLeastOnce = true;
            }
        }
        if (target == null) return;

        Vec3 velocity = getDeltaMovement();
        double speed = velocity.length();
        if (speed < 1.0E-5) return;

        Vec3 current = velocity.scale(1.0 / speed);
        Vec3 desired = target.getEyePosition().subtract(position()).normalize();
        if (desired.lengthSqr() < 1.0E-8) return;

        double dot = Mth.clamp(current.dot(desired), -1.0, 1.0);
        double angle = Math.acos(dot);
        if (angle < 1.0E-5) return;

        Vec3 steered;
        if (angle <= TURN_RATE_RADIANS) {
            steered = desired;
        } else {
            double sinAngle = Math.sin(angle);
            if (Math.abs(sinAngle) < 1.0E-5) {
                Vec3 axis = current.cross(new Vec3(0.0, 1.0, 0.0));
                if (axis.lengthSqr() < 1.0E-5) axis = current.cross(new Vec3(1.0, 0.0, 0.0));
                steered = rotateAroundAxis(current, axis.normalize(), TURN_RATE_RADIANS);
            } else {
                double remaining = angle - TURN_RATE_RADIANS;
                steered = current.scale(Math.sin(remaining) / sinAngle)
                        .add(desired.scale(Math.sin(TURN_RATE_RADIANS) / sinAngle))
                        .normalize();
            }
        }
        setDeltaMovement(steered.scale(speed));
        hasImpulse = true;
    }

    private LivingEntity resolveTarget(ServerLevel server) {
        if (homingTargetId == null) return null;
        Entity found = server.getEntity(homingTargetId);
        if (found instanceof LivingEntity target && isValidTarget(target)) return target;

        // Missing, dead, unloaded or otherwise invalid targets trigger a fresh,
        // bounded acquisition search instead of retaining a stale entity object.
        homingTargetId = null;
        retargetStartTick = tickCount;
        return null;
    }

    private boolean isValidTarget(LivingEntity target) {
        return target.level() == level() && isViableHostileTarget(target, getOwner());
    }

    private void checkProximityHit() {
        if (isRemoved() || !(level() instanceof ServerLevel server)) return;
        LivingEntity target = resolveTarget(server);
        if (target != null
                && distanceToSqr(target) <= PROXIMITY_HIT_RADIUS * PROXIMITY_HIT_RADIUS) {
            onHitEntity(new EntityHitResult(target));
        }
    }

    private static Vec3 rotateAroundAxis(Vec3 vector, Vec3 axis, double angle) {
        double cos = Math.cos(angle);
        double sin = Math.sin(angle);
        return vector.scale(cos)
                .add(axis.cross(vector).scale(sin))
                .add(axis.scale(axis.dot(vector) * (1.0 - cos)))
                .normalize();
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        Entity hit = result.getEntity();
        if (hit instanceof LivingEntity living && living.isAlive()
                && hit != getOwner()
                && (!(getOwner() instanceof LivingEntity owner) || !owner.isAlliedTo(living))) {
            boolean damaged = living.hurt(damageSources().arrow(this, getOwner()), HIT_DAMAGE);
            living.addEffect(new MobEffectInstance(ModEffects.GOD_SLAYER_INFERNO, 100, 0));
            if (damaged && level() instanceof ServerLevel server) {
                Vec3 impact = living.getBoundingBox().getCenter();
                server.sendParticles(ParticleTypes.ELECTRIC_SPARK,
                        impact.x, impact.y, impact.z, 12, 0.18, 0.18, 0.18, 0.025);
                server.sendParticles(ParticleTypes.END_ROD,
                        impact.x, impact.y, impact.z, 4, 0.10, 0.10, 0.10, 0.01);
            }
        }
        discard();
    }

    @Override
    protected void onHitBlock(net.minecraft.world.phys.BlockHitResult result) {
        if (!level().isClientSide && level() instanceof ServerLevel server) {
            Vec3 impact = result.getLocation();
            server.sendParticles(ParticleTypes.ELECTRIC_SPARK,
                    impact.x, impact.y, impact.z, 8, 0.12, 0.12, 0.12, 0.02);
        }
        discard();
    }
}
