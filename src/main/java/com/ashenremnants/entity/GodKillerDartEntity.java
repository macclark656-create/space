package com.ashenremnants.entity;

import java.util.UUID;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;

/**
 * Independently implemented Auric Tesla dart.
 *
 * Server-side steering is authoritative; vanilla projectile tracking synchronizes
 * the resulting position and velocity to clients. Reference-only hit effects that
 * have not yet been verified are deliberately not guessed here.
 */
public class GodKillerDartEntity extends Arrow {
    private static final int HOMING_DELAY_TICKS = 6;
    private static final int MAX_LIFETIME_TICKS = 200;
    private static final double TURN_RATE_RADIANS = Math.toRadians(14.0);
    private static final float HIT_DAMAGE = 8.0F;

    private UUID homingTargetId;

    public GodKillerDartEntity(EntityType<? extends Arrow> type, Level level) {
        super(type, level);
        setNoGravity(true);
    }

    public void setHomingTarget(LivingEntity target) {
        if (!level().isClientSide && target != null && target.isAlive()) {
            homingTargetId = target.getUUID();
        }
    }

    @Override
    public void tick() {
        if (!level().isClientSide && tickCount >= MAX_LIFETIME_TICKS - 1) {
            discard();
            return;
        }

        if (!level().isClientSide && tickCount >= HOMING_DELAY_TICKS) {
            steerTowardTarget();
        }

        super.tick();

        if (!level().isClientSide && !isRemoved()) {
            if (level() instanceof ServerLevel server) {
                Vec3 p = position();
                server.sendParticles(ParticleTypes.ELECTRIC_SPARK,
                        p.x, p.y, p.z, 1, 0.015, 0.015, 0.015, 0.005);
            }
            if (tickCount >= MAX_LIFETIME_TICKS) discard();
        }
    }

    private void steerTowardTarget() {
        if (!(level() instanceof ServerLevel server) || homingTargetId == null) return;
        Entity found = server.getEntity(homingTargetId);
        if (!(found instanceof Monster target) || !target.isAlive()
                || target.isRemoved() || target.level() != level()
                || getOwner() == target
                || (getOwner() instanceof LivingEntity owner && owner.isAlliedTo(target))) {
            // Do not retain stale or unavailable entity references. The dart
            // safely continues along its last synchronized trajectory.
            homingTargetId = null;
            return;
        }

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
                // Deterministic perpendicular direction for the near-opposite case.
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
                && hit != getOwner()) {
            living.hurt(damageSources().arrow(this, getOwner()), HIT_DAMAGE);
        }
        discard();
    }

    @Override
    protected void onHitBlock(net.minecraft.world.phys.BlockHitResult result) {
        discard();
    }
}
