package com.ashenremnants.entity;

import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.phys.Vec3;

/** Flight steering with bounded acceleration and arrival damping. */
public class RavenMoveControl extends MoveControl {
    private final DarkRavenEntity raven;
    private double verticalAvoidance;
    public RavenMoveControl(DarkRavenEntity raven) {
        super(raven);
        this.raven = raven;
    }
    @Override public void tick() {
        Vec3 delta = new Vec3(wantedX - raven.getX(), wantedY - raven.getY(), wantedZ - raven.getZ());
        double distance = delta.length();
        Vec3 desired = distance < 0.2 || speedModifier <= 0 ? Vec3.ZERO
                : delta.scale(Math.min(0.3, speedModifier) * Math.min(1, distance / 1.5) / distance);
        Vec3 velocity = raven.getDeltaMovement().lerp(desired, 0.24);
        if (distance > 0.2 && speedModifier > 0) {
            Vec3 probe = raven.position().add(delta.scale(Math.min(1, 1.5 / distance)));
            if (!raven.level().noCollision(raven, raven.getBoundingBox().move(probe.subtract(raven.position())))) {
                verticalAvoidance = Math.min(0.3, verticalAvoidance + 0.08);
            } else verticalAvoidance *= 0.8;
            velocity = velocity.add(0, verticalAvoidance, 0);
        } else verticalAvoidance = 0;
        if (raven.horizontalCollision || raven.verticalCollision) velocity = velocity.add(0, 0.15, 0);
        raven.setDeltaMovement(velocity);
        if (distance > 0.1 && speedModifier > 0) {
            raven.setYRot((float)(Math.atan2(delta.z, delta.x) * 180 / Math.PI) - 90);
            raven.yBodyRot = raven.getYRot();
        }
    }
}
