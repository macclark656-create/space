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
    private int animationTicks;
    private long nextAttackTick;

    /** Start the existing charge/action animation sequence on the server. */
    public boolean requestAttack() {
        if (!(level() instanceof ServerLevel server) || entityData.get(ANIMATION) != 1
                || server.getGameTime() < nextAttackTick) return false;
        nextAttackTick = server.getGameTime() + 80;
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
        setAnimationState(0, 40);
        follow(owner);
    }

    private void follow(net.minecraft.world.entity.player.Player owner) {
        double yaw = Math.toRadians(owner.getYRot());
        Vec3 offset = new Vec3(-Math.cos(yaw) * side * 1.5, 1.3,
                -Math.sin(yaw) * side * 1.5);
        setPos(owner.position().add(offset));
        setYRot(owner.getYRot());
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
            if (animationTicks > 0 && --animationTicks == 0) {
                if (entityData.get(ANIMATION) == 2) {
                    setAnimationState(3, isRailgun() ? 43 : 20);
                    performGameAttack(owner, level);
                }
                else setAnimationState(1, 0);
            }
        }
    }

    /** Prototype Minecraft-only attack effects; tune against the source encounter later. */
    private void performGameAttack(ServerPlayer owner, ServerLevel level) {
        if (!MarsCannonsSessions.owns(owner, this)) return;
        if (isRailgun()) {
            var targets = level.getEntitiesOfClass(net.minecraft.world.entity.LivingEntity.class,
                    getBoundingBox().inflate(2.5), target -> target != owner && target.isAlive()
                            && owner.hasLineOfSight(target));
            for (var target : targets) {
                target.hurt(level.damageSources().playerAttack(owner), 6.0F);
            }
            level.sendParticles(net.minecraft.core.particles.ParticleTypes.SWEEP_ATTACK,
                    getX(), getY(), getZ(), 1, 0, 0, 0, 0);
        } else {
            var start = owner.getEyePosition();
            var end = owner.pick(24.0, 1.0F, false).getLocation();
            var hit = net.minecraft.world.entity.projectile.ProjectileUtil.getEntityHitResult(
                    owner, start, end, owner.getBoundingBox().expandTowards(end.subtract(start)).inflate(1.0),
                    target -> target instanceof net.minecraft.world.entity.LivingEntity && target.isAlive(),
                    start.distanceToSqr(end));
            if (hit != null) {
                hit.getEntity().hurt(level.damageSources().playerAttack(owner), 8.0F);
            }
            level.sendParticles(net.minecraft.core.particles.ParticleTypes.END_ROD,
                    getX(), getY(), getZ(), 8, 0.15, 0.15, 0.15, 0.03);
        }
    }

    @Override protected void defineSynchedData(net.minecraft.network.syncher.SynchedEntityData.Builder builder) {
        builder.define(ANIMATION, 0);
        builder.define(OWNER_ENTITY_ID, -1);
    }
    @Override protected void readAdditionalSaveData(CompoundTag tag) { discard(); }
    @Override protected void addAdditionalSaveData(CompoundTag tag) {}
    @Override public boolean shouldBeSaved() { return false; }
}
