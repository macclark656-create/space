package com.ashenremnants.entity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/** Server-authoritative summon. Charge state is transient; ownership and lifetime persist. */
public class DarkRavenEntity extends PathfinderMob {
    private static final net.minecraft.network.syncher.EntityDataAccessor<Integer> PHASE =
            net.minecraft.network.syncher.SynchedEntityData.defineId(DarkRavenEntity.class,
                    net.minecraft.network.syncher.EntityDataSerializers.INT);
    @Override protected void defineSynchedData(net.minecraft.network.syncher.SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(PHASE, 0);
    }
    public int chargePhase() { return entityData.get(PHASE); }
    private void phase(int value) { entityData.set(PHASE, value); }
    private UUID ownerId;
    private float damage = 2;
    private int remaining = 12000;
    private int windup, dash, cooldown;
    private Vec3 destination;
    private final Set<UUID> victims = new HashSet<>();

    public DarkRavenEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        setNoGravity(true);
    }
    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 25)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 32)
                .add(Attributes.ATTACK_DAMAGE, 2);
    }
    public void initialize(LivingEntity owner, float health, float damage) {
        ownerId = owner.getUUID();
        this.damage = damage;
        getAttribute(Attributes.MAX_HEALTH).setBaseValue(Math.max(1, health));
        setHealth(getMaxHealth());
    }
    public LivingEntity owner() {
        if (ownerId != null && level() instanceof ServerLevel server
                && server.getEntity(ownerId) instanceof LivingEntity living) return living;
        return null;
    }
    private boolean valid(LivingEntity target, LivingEntity owner) {
        return target != null && target.isAlive() && target != owner && target != this
                && !(target instanceof DarkRavenEntity)
                && !owner.isAlliedTo(target) && target.distanceToSqr(owner) < 1024;
    }
    @Override public void tick() {
        super.tick();
        if (level().isClientSide) return;
        LivingEntity owner = owner();
        if (--remaining <= 0 || owner == null || !owner.isAlive()) {
            discard();
            return;
        }
        if (cooldown > 0) cooldown--;
        LivingEntity target = getTarget();
        if (!valid(target, owner)) {
            target = owner.getLastHurtMob();
            if (!valid(target, owner)) target = owner.getLastHurtByMob();
            if (!valid(target, owner)) target = null;
            setTarget(target);
            windup = dash = 0;
        }
        if (target == null) {
            phase(0);
            Vec3 follow = owner.position().add(0, 1.5, 0).subtract(position());
            setDeltaMovement(follow.length() > 2 ? follow.normalize().scale(0.3) : Vec3.ZERO);
            return;
        }
        getLookControl().setLookAt(target, 30, 30);
        if (dash > 0) {
            phase(2);
            setDeltaMovement(destination.subtract(position()).normalize().scale(0.9));
            if (distanceToSqr(target) < 2.25 && victims.add(target.getUUID())) {
                target.hurt(damageSources().mobAttack(this), damage);
                playSound(net.minecraft.sounds.SoundEvents.PHANTOM_BITE, 0.6f, 1.2f);
            }
            if (--dash == 0) { phase(0); cooldown = 20; victims.clear(); }
        } else if (windup > 0) {
            phase(1);
            setDeltaMovement(Vec3.ZERO);
            if (--windup == 0) {
                destination = target.getEyePosition().add(target.position().subtract(position()).normalize().scale(3));
                dash = 12;
                phase(2);
                playSound(net.minecraft.sounds.SoundEvents.PHANTOM_FLAP, 0.6f, 1.3f);
                victims.clear();
            }
        } else if (cooldown == 0) {
            phase(0);
            double distance = distanceTo(target);
            if (distance > 8 && distance < 24 && random.nextFloat() < 0.15f) {
                Vec3 p = target.position().subtract(target.getLookAngle().scale(4)).add(0, 1, 0);
                if (level().noCollision(this, getBoundingBox().move(p.subtract(position())))) {
                    teleportTo(p.x, p.y, p.z);
                }
            }
            if (distance < 8) { windup = 12; phase(1); }
            else setDeltaMovement(target.getEyePosition().subtract(position()).normalize().scale(0.35));
        }
    }
    @Override public boolean isAlliedTo(Entity other) {
        LivingEntity owner = owner();
        return other == owner || other instanceof DarkRavenEntity || super.isAlliedTo(other)
                || (owner != null && owner.isAlliedTo(other));
    }
    @Override public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (ownerId != null) tag.putUUID("Owner", ownerId);
        tag.putFloat("RavenDamage", damage);
        tag.putInt("Remaining", remaining);
    }
    @Override public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.hasUUID("Owner")) ownerId = tag.getUUID("Owner");
        if (tag.contains("RavenDamage")) damage = tag.getFloat("RavenDamage");
        if (tag.contains("Remaining")) remaining = tag.getInt("Remaining");
    }
}
