package com.ashenremnants.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public final class MarsRailgunEntity extends MarsCannonEntity {
    public MarsRailgunEntity(EntityType<? extends MarsRailgunEntity> type, Level level) {
        super(type, level, 1);
    }
}
