package com.ashenremnants.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public final class MarsEnergyCannonEntity extends MarsCannonEntity {
    public MarsEnergyCannonEntity(EntityType<? extends MarsEnergyCannonEntity> type, Level level) {
        super(type, level, -1);
    }
}
