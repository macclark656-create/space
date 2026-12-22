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
    private Vec3 chargeDirection = Vec3.ZERO;
    private final Set<UUID> victims = new HashSet<>();

    public DarkRavenEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        setNoGravity(true);
        this.moveControl = new RavenMoveControl(this);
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
                && !owner.isAlliedTo(target) && target.distanceToSqr(owner) < 576;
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
            if (follow.length() > 2) getMoveControl().setWantedPosition(owner.getX(), owner.getY() + 1.5, owner.getZ(), 0.3);
            else getMoveControl().setWantedPosition(getX(), getY(), getZ(), 0);
            return;
        }
        getLookControl().setLookAt(target, 30, 30);
        if (dash > 0) {
            phase(2);
            getMoveControl().setWantedPosition(destination.x, destination.y, destination.z, 2.5);
            if (distanceToSqr(target) < 2.25 && victims.add(target.getUUID())) {
                target.hurt(damageSources().mobAttack(this), damage);
                playSound(net.minecraft.sounds.SoundEvents.PHANTOM_BITE, 0.6f, 1.2f);
            }
            if (--dash == 0 || position().distanceToSqr(destination) < 1) { dash = 0; phase(0); cooldown = 20; victims.clear(); }
        } else if (windup > 0) {
            phase(1);
            getMoveControl().setWantedPosition(getX(), getY(), getZ(), 0);
            if (--windup == 0) {
                chargeDirection = target.position().subtract(position()).normalize();
                destination = target.position().add(chargeDirection.scale(5)).add(0, 1.75, 0);
                dash = 40;
                phase(2);
                playSound(net.minecraft.sounds.SoundEvents.PHANTOM_FLAP, 0.6f, 1.3f);
                victims.clear();
            }
        } else if (cooldown == 0) {
            phase(0);
            double distance = distanceTo(target);
            if (distance > 8 && distance < 24 && random.nextFloat() < 0.2f) {
                for (int attempt = 0; attempt < 8; attempt++) {
                    double angle = random.nextDouble() * Math.PI * 2;
                    double radius = 3 + random.nextDouble() * 3;
                    Vec3 p = target.position().add(Math.cos(angle) * radius, 1.75, Math.sin(angle) * radius);
                    if (level().noCollision(this, getBoundingBox().move(p.subtract(position())))) {
                        teleportTo(p.x, p.y, p.z);
                        distance = distanceTo(target);
                        break;
                    }
                }
            }
            if (distance < 8) { windup = 8; phase(1); }
            else getMoveControl().setWantedPosition(target.getX(), target.getY() + 1.75, target.getZ(), 0.35);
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
