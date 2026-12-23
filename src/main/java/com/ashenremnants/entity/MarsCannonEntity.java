package com.ashenremnants.entity;

import com.ashenremnants.ability.MarsCannonsSessions;
import java.util.UUID;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** Visual-only, transient follower. No combat or collision behavior. */
public abstract class MarsCannonEntity extends Entity implements software.bernie.geckolib.animatable.GeoEntity {
    private final software.bernie.geckolib.animatable.instance.AnimatableInstanceCache animationCache =
            software.bernie.geckolib.util.GeckoLibUtil.createInstanceCache(this);

    @Override public software.bernie.geckolib.animatable.instance.AnimatableInstanceCache getAnimatableInstanceCache() {
        return animationCache;
    }

    private static final net.minecraft.network.syncher.EntityDataAccessor<Integer> ANIMATION =
            net.minecraft.network.syncher.SynchedEntityData.defineId(MarsCannonEntity.class,
                    net.minecraft.network.syncher.EntityDataSerializers.INT);
    private static final net.minecraft.network.syncher.EntityDataAccessor<Integer> OWNER_ENTITY_ID =
            net.minecraft.network.syncher.SynchedEntityData.defineId(MarsCannonEntity.class,
                    net.minecraft.network.syncher.EntityDataSerializers.INT);
    private static final net.minecraft.network.syncher.EntityDataAccessor<Integer> LOCK_TARGET_ENTITY_ID =
            net.minecraft.network.syncher.SynchedEntityData.defineId(MarsCannonEntity.class,
                    net.minecraft.network.syncher.EntityDataSerializers.INT);
    private int animationTicks;
    private long nextAttackTick;
    private boolean specialSpinAttack;

    /** Start the existing charge/action animation sequence on the server. */
    public boolean requestAttack() { return requestAttack(false); }

    /** Start a railgun attack, optionally enabling the dedicated 360-degree special. */
    public boolean requestAttack(boolean specialSpin) {
        if (!(level() instanceof ServerLevel server) || entityData.get(ANIMATION) != 1
                || server.getGameTime() < nextAttackTick) return false;
        nextAttackTick = server.getGameTime() + 80;
        specialSpinAttack = isRailgun() && specialSpin;
        setAnimationState(2, 15);
        return true;
    }

    /** Server-side animation states: 0 spawn, 1 idle, 2 charge, 3 action. */
    public void setAnimationState(int state, int ticks) {
        if (level().isClientSide || state < 0 || state > 3) return;
        entityData.set(ANIMATION, state);
        animationTicks = Math.max(0, ticks);
    }

    @Override public void registerControllers(software.bernie.geckolib.animation.AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new software.bernie.geckolib.animation.AnimationController<>(this, "mars", 0, state -> {
            int phase = entityData.get(ANIMATION);
            String animation;
            if (isRailgun()) {
                animation = switch (phase) {
                    case 0 -> "RailgunSpawn";
                    case 2 -> "RailgunCompressed";
                    case 3 -> "RailgunCompressedSpinSwipe";
                    default -> "RailgunUncompressedIdle";
                };
            } else {
                animation = switch (phase) {
                    case 0 -> "UnstableEnergyCannonSpawn";
                    case 2 -> "UnstableEnergyCannonChargeup";
                    case 3 -> "UnstableEnergyCannonShoot";
                    default -> "UnstableEnergyCannonIdle";
                };
            }
            return state.setAndContinue(software.bernie.geckolib.animation.RawAnimation.begin().thenPlay(animation));
        }));
    }

    /** Update the server-authoritative target that both cannons track. */
    public void setLockTargetEntityId(int entityId) {
        if (!level().isClientSide) entityData.set(LOCK_TARGET_ENTITY_ID, entityId);
    }

    public boolean isRailgun() { return side == 1; }
    private UUID ownerId;
    private final int side;

    protected MarsCannonEntity(EntityType<?> type, Level level, int side) {
        super(type, level);
        this.side = side;
        setNoGravity(true);
        noPhysics = true;
    }

    public void initialize(ServerPlayer owner) {
        ownerId = owner.getUUID();
        entityData.set(OWNER_ENTITY_ID, owner.getId());
        entityData.set(LOCK_TARGET_ENTITY_ID, -1);
        setAnimationState(0, 40);
        follow(owner);
    }

    private void follow(net.minecraft.world.entity.player.Player owner) {
        // Follow the player's head yaw so the cannon pair turns as soon as the
        // player looks left or right, rather than waiting for the body to turn.
        float headYaw = owner.getYHeadRot();
        double yaw = Math.toRadians(headYaw);
        Vec3 right = new Vec3(Math.cos(yaw), 0.0, Math.sin(yaw)).normalize();
        // Use the full 3D view direction so the cannon mounts travel with both
        // horizontal head turns and vertical looking. Build a matching up axis
        // perpendicular to the view and the left/right shoulder axis.
        Vec3 forward = owner.getLookAngle().normalize();
        Vec3 up = forward.cross(right).normalize();
        // Keep both full-size cannons outside and above/behind the shoulders,
        // with the entire mount offset rotating smoothly with the player's view.
        Vec3 offset = right.scale(side * 2.15).subtract(forward.scale(1.45))
                .add(up.scale(0.75));
        Vec3 target = owner.position().add(offset);

        // Smoothly catch up instead of snapping to a new offset every tick.
        if (tickCount <= 1 || distanceToSqr(target) > 64.0) {
            setPos(target);
        } else {
            setPos(position().lerp(target, 0.32));
        }
        // Keep the cannon bodies anchored to the player's torso, but aim their
        // barrels toward the selected target. The target entity ID is synchronized
        // so every tracking client sees the same aiming direction.
        Vec3 aim = owner.getLookAngle();
        int targetId = entityData.get(LOCK_TARGET_ENTITY_ID);
        Entity targetEntity = targetId < 0 ? null : level().getEntity(targetId);
        if (targetEntity instanceof net.minecraft.world.entity.LivingEntity living
                && living.isAlive()) {
            aim = living.getBoundingBox().getCenter().subtract(position()).normalize();
        }
        if (aim.lengthSqr() > 1.0E-6) {
            float aimYaw = (float) (Math.toDegrees(Math.atan2(-aim.x, aim.z)));
            float aimPitch = (float) (-Math.toDegrees(Math.asin(
                    net.minecraft.util.Mth.clamp(aim.y / aim.length(), -1.0, 1.0))));
            setYRot(net.minecraft.util.Mth.rotLerp(0.32F, getYRot(), aimYaw));
            setXRot(net.minecraft.util.Mth.rotLerp(0.32F, getXRot(), aimPitch));
        } else {
            setYRot(net.minecraft.util.Mth.rotLerp(0.32F, getYRot(), headYaw));
            setXRot(net.minecraft.util.Mth.rotLerp(0.32F, getXRot(), 0.0F));
        }
    }

    @Override public void tick() {
        super.tick();
        // Follow the owner's view locally as well as on the server. Otherwise the
        // rendered follower can lag behind camera turns between tracking updates.
        if (level().isClientSide) {
            var owner = level().getEntity(entityData.get(OWNER_ENTITY_ID));
            if (owner instanceof net.minecraft.world.entity.player.Player player) {
                follow(player);
            }
        }
        if (level() instanceof ServerLevel level) {
            if (ownerId == null || !(level.getPlayerByUUID(ownerId) instanceof ServerPlayer owner)
                    || !MarsCannonsSessions.owns(owner, this)) {
                discard();
                return;
            }
            follow(owner);
            // During the unstable cannon's charge, show a small marker on its
            // current lock target. The target is reacquired at fire time as well.
            // The railgun's compressed spin-swipe is a complete 360-degree sweep.
            // Emit particles throughout the animation instead of one burst after it ends.
            if (isRailgun() && specialSpinAttack && entityData.get(ANIMATION) == 3 && animationTicks > 0) {
                spawnRailgunSpinEffect(level, 43 - animationTicks);
            }
            if (!isRailgun() && level.getGameTime() % 3L == 0L) {
                // Persistent lock indicator: visible immediately after selecting a target,
                // not just during the cannon's charge animation.
                var locked = MarsCannonsSessions.selectedTarget(owner);
                if (locked != null) {
                    Vec3 mark = locked.getBoundingBox().getCenter();
                    double radius = Math.max(0.45, locked.getBbWidth() * 0.8);
                    for (int i = 0; i < 8; i++) {
                        double angle = (Math.PI * 2.0 * i) / 8.0 + level.getGameTime() * 0.08;
                        level.sendParticles(net.minecraft.core.particles.ParticleTypes.END_ROD,
                                mark.x + Math.cos(angle) * radius, mark.y + 0.25,
                                mark.z + Math.sin(angle) * radius, 1, 0.01, 0.025, 0.01, 0.0);
                    }
                    level.sendParticles(net.minecraft.core.particles.ParticleTypes.ELECTRIC_SPARK,
                            mark.x, mark.y + locked.getBbHeight() * 0.65, mark.z,
                            2, 0.08, 0.08, 0.08, 0.01);
                }
            }
            if (!isRailgun() && entityData.get(ANIMATION) == 2 && animationTicks % 2 == 0) {
                var chargingTarget = MarsCannonsSessions.selectedTarget(owner);
                if (chargingTarget != null) {
                    Vec3 mark = chargingTarget.getBoundingBox().getCenter();
                    level.sendParticles(net.minecraft.core.particles.ParticleTypes.PORTAL,
                            mark.x, mark.y, mark.z, 3, 0.12, 0.12, 0.12, 0.02);
                }
            }
            if (animationTicks > 0 && --animationTicks == 0) {
                if (entityData.get(ANIMATION) == 2) {
                    setAnimationState(3, isRailgun() ? 43 : 20);
                    performGameAttack(owner, level);
                }
                else {
                    setAnimationState(1, 0);
                    specialSpinAttack = false;
                }
            }
        }
    }

    /** Render a continuous full-circle energy slash synchronized to the spin animation. */
    private void spawnRailgunSpinEffect(ServerLevel level, int elapsedTicks) {
        double progress = (double) elapsedTicks / 43.0;
        double angle = progress * Math.PI * 2.0;
        Vec3 center = position().add(0.0, 0.65, 0.0);
        double radius = 2.25;
        // Draw a short, bright arc around the complete rotation to make the swing readable.
        for (int i = -3; i <= 3; i++) {
            double a = angle + i * 0.105;
            double x = center.x + Math.cos(a) * radius;
            double z = center.z + Math.sin(a) * radius;
            double y = center.y + Math.sin(a * 2.0) * 0.28;
            level.sendParticles(net.minecraft.core.particles.ParticleTypes.ELECTRIC_SPARK,
                    x, y, z, 2, 0.035, 0.045, 0.035, 0.01);
            if (i % 2 == 0) {
                level.sendParticles(net.minecraft.core.particles.ParticleTypes.CRIT,
                        x, y, z, 1, 0.02, 0.02, 0.02, 0.015);
            }
        }
        // A moving inner streak ties the effect to the cannon barrel.
        Vec3 streak = center.add(Math.cos(angle) * 1.25, 0.12, Math.sin(angle) * 1.25);
        level.sendParticles(net.minecraft.core.particles.ParticleTypes.END_ROD,
                streak.x, streak.y, streak.z, 2, 0.04, 0.04, 0.04, 0.015);
    }

    /** Server-authoritative attacks with visible beam, muzzle, and impact particles. */
    private void performGameAttack(ServerPlayer owner, ServerLevel level) {
        if (!MarsCannonsSessions.owns(owner, this)) return;

        net.minecraft.world.entity.LivingEntity target = MarsCannonsSessions.selectedTarget(owner);
        // The Unstable Cannon must honor the player's explicit lock; never silently
        // substitute a nearby enemy. The railgun may still use aim-assisted targeting.
        if (target == null && isRailgun()) target = findLockTarget(owner, level, 28.0);
        Vec3 muzzle = position().add(0.0, 0.15, 0.0);
        Vec3 aimPoint = target != null ? target.getBoundingBox().getCenter()
                : owner.getEyePosition().add(owner.getLookAngle().scale(28.0));

        if (isRailgun()) {
            // Bright, fast rail shot: muzzle flash, a tight electric trail, and impact burst.
            level.sendParticles(net.minecraft.core.particles.ParticleTypes.FLASH,
                    muzzle.x, muzzle.y, muzzle.z, 1, 0, 0, 0, 0);
            sendBeam(level, muzzle, aimPoint, net.minecraft.core.particles.ParticleTypes.ELECTRIC_SPARK, 3);
            sendBeam(level, muzzle, aimPoint, net.minecraft.core.particles.ParticleTypes.END_ROD, 1);
            if (target != null && target.hurt(level.damageSources().playerAttack(owner), 12.0F)) {
                Vec3 impact = target.getBoundingBox().getCenter();
                level.sendParticles(net.minecraft.core.particles.ParticleTypes.CRIT,
                        impact.x, impact.y, impact.z, 18, 0.35, 0.35, 0.35, 0.18);
                level.sendParticles(net.minecraft.core.particles.ParticleTypes.ELECTRIC_SPARK,
                        impact.x, impact.y, impact.z, 24, 0.4, 0.4, 0.4, 0.12);
            }
        } else {
            // Unstable cannon acquires the closest visible target near the owner's aim,
            // then draws a sustained-looking energy beam and damages that locked target.
            level.sendParticles(net.minecraft.core.particles.ParticleTypes.FLASH,
                    muzzle.x, muzzle.y, muzzle.z, 1, 0, 0, 0, 0);
            sendBeam(level, muzzle, aimPoint, net.minecraft.core.particles.ParticleTypes.END_ROD, 3);
            sendBeam(level, muzzle, aimPoint, net.minecraft.core.particles.ParticleTypes.PORTAL, 5);
            sendBeam(level, muzzle, aimPoint, net.minecraft.core.particles.ParticleTypes.ELECTRIC_SPARK, 2);
            level.sendParticles(net.minecraft.core.particles.ParticleTypes.SOUL_FIRE_FLAME,
                    muzzle.x, muzzle.y, muzzle.z, 12, 0.16, 0.16, 0.16, 0.025);
            if (target != null && target.hurt(level.damageSources().playerAttack(owner), 8.0F)) {
                Vec3 impact = target.getBoundingBox().getCenter();
                level.sendParticles(net.minecraft.core.particles.ParticleTypes.POOF,
                        impact.x, impact.y, impact.z, 10, 0.3, 0.3, 0.3, 0.06);
                level.sendParticles(net.minecraft.core.particles.ParticleTypes.END_ROD,
                        impact.x, impact.y, impact.z, 16, 0.25, 0.25, 0.25, 0.08);
            }
        }
    }

    /** Select a visible living target close to the player's crosshair, with a small lock-on cone. */
    private net.minecraft.world.entity.LivingEntity findLockTarget(ServerPlayer owner, ServerLevel level,
                                                                     double range) {
        Vec3 eye = owner.getEyePosition();
        Vec3 look = owner.getLookAngle().normalize();
        double minDot = Math.cos(Math.toRadians(13.0));
        return level.getEntitiesOfClass(net.minecraft.world.entity.LivingEntity.class,
                        owner.getBoundingBox().inflate(range),
                        candidate -> candidate != owner && candidate.isAlive() && !candidate.isSpectator()
                                && owner.hasLineOfSight(candidate))
                .stream()
                .filter(candidate -> {
                    Vec3 direction = candidate.getBoundingBox().getCenter().subtract(eye);
                    return direction.lengthSqr() <= range * range
                            && direction.normalize().dot(look) >= minDot;
                })
                .min(java.util.Comparator.comparingDouble(candidate -> {
                    Vec3 direction = candidate.getBoundingBox().getCenter().subtract(eye).normalize();
                    // Favor targets nearest the crosshair, then nearer targets.
                    return (1.0 - direction.dot(look)) * 20.0
                            + eye.distanceTo(candidate.getBoundingBox().getCenter()) * 0.01;
                })).orElse(null);
    }

    /** Draw a particle beam without creating a client-only projectile entity. */
    private static void sendBeam(ServerLevel level, Vec3 from, Vec3 to,
                                 net.minecraft.core.particles.SimpleParticleType particle, int density) {
        Vec3 delta = to.subtract(from);
        int steps = Math.max(1, (int) Math.ceil(delta.length() * 2.0));
        for (int i = 0; i <= steps; i++) {
            Vec3 point = from.add(delta.scale((double) i / steps));
            level.sendParticles(particle, point.x, point.y, point.z,
                    density, 0.025, 0.025, 0.025, 0.015);
        }
    }

    @Override protected void defineSynchedData(net.minecraft.network.syncher.SynchedEntityData.Builder builder) {
        builder.define(ANIMATION, 0);
        builder.define(OWNER_ENTITY_ID, -1);
        builder.define(LOCK_TARGET_ENTITY_ID, -1);
    }
    @Override protected void readAdditionalSaveData(CompoundTag tag) { discard(); }
    @Override protected void addAdditionalSaveData(CompoundTag tag) {}
    @Override public boolean shouldBeSaved() { return false; }
}
