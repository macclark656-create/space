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

    @Override public void registerControllers(software.bernie.geckolib.animation.AnimatableManager.ControllerRegistrar controllers) {}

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
        follow(owner);
    }

    private void follow(ServerPlayer owner) {
        double yaw = Math.toRadians(owner.getYRot());
        Vec3 offset = new Vec3(-Math.cos(yaw) * side * 1.5, 1.3,
                -Math.sin(yaw) * side * 1.5);
        setPos(owner.position().add(offset));
        setYRot(owner.getYRot());
    }

    @Override public void tick() {
        super.tick();
        if (level() instanceof ServerLevel level) {
            if (ownerId == null || !(level.getPlayerByUUID(ownerId) instanceof ServerPlayer owner)
                    || !MarsCannonsSessions.owns(owner, this)) {
                discard();
                return;
            }
            follow(owner);
        }
    }

    @Override protected void defineSynchedData(net.minecraft.network.syncher.SynchedEntityData.Builder builder) {}
    @Override protected void readAdditionalSaveData(CompoundTag tag) { discard(); }
    @Override protected void addAdditionalSaveData(CompoundTag tag) {}
    @Override public boolean shouldBeSaved() { return false; }
}
