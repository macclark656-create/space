package com.ashenremnants.entity;

import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.phys.Vec3;

/** Flight steering with bounded acceleration and arrival damping. */
public class RavenMoveControl extends MoveControl {
    private final DarkRavenEntity raven;
    public RavenMoveControl(DarkRavenEntity raven) {
        super(raven);
        this.raven = raven;
    }
    @Override public void tick() {
        Vec3 delta = new Vec3(wantedX - raven.getX(), wantedY - raven.getY(), wantedZ - raven.getZ());
        double distance = delta.length();
        Vec3 desired = distance < 0.1 || speedModifier <= 0 ? Vec3.ZERO
                : delta.scale(Math.min(speedModifier, distance) / distance);
        Vec3 velocity = raven.getDeltaMovement().lerp(desired, 0.35);
        if (raven.horizontalCollision || raven.verticalCollision) {
            velocity = velocity.add(0, 0.15, 0);
        }
        raven.setDeltaMovement(velocity);
        if (distance > 0.1 && speedModifier > 0) {
            raven.setYRot((float)(Math.atan2(delta.z, delta.x) * 180 / Math.PI) - 90);
            raven.yBodyRot = raven.getYRot();
        }
    }
}
