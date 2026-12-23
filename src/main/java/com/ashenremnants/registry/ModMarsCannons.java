package com.ashenremnants.registry;

import com.ashenremnants.AshenRemnants;
import com.ashenremnants.entity.MarsRailgunEntity;
import com.ashenremnants.entity.MarsEnergyCannonEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModMarsCannons {
    private ModMarsCannons() {}
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(Registries.ENTITY_TYPE, AshenRemnants.MODID);
    public static final DeferredHolder<EntityType<?>, EntityType<MarsRailgunEntity>> RAILGUN =
            ENTITIES.register("mars_railgun", () -> EntityType.Builder
                    .of(MarsRailgunEntity::new, MobCategory.MISC)
                    .sized(0.5f, 0.5f).clientTrackingRange(8)
                    .build("ashenremnants:mars_railgun"));
    public static final DeferredHolder<EntityType<?>, EntityType<MarsEnergyCannonEntity>> ENERGY =
            ENTITIES.register("mars_energy_cannon", () -> EntityType.Builder
                    .of(MarsEnergyCannonEntity::new, MobCategory.MISC)
                    .sized(0.5f, 0.5f).clientTrackingRange(8)
                    .build("ashenremnants:mars_energy_cannon"));
}
