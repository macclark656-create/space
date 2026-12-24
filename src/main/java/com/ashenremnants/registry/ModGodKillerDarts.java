package com.ashenremnants.registry;

import com.ashenremnants.AshenRemnants;
import com.ashenremnants.entity.GodKillerDartEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModGodKillerDarts {
    private ModGodKillerDarts() {}

    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(Registries.ENTITY_TYPE, AshenRemnants.MODID);

    public static final DeferredHolder<EntityType<?>, EntityType<GodKillerDartEntity>> GOD_KILLER_DART =
            ENTITIES.register("god_killer_dart", () -> EntityType.Builder
                    .of(GodKillerDartEntity::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(8)
                    .updateInterval(1)
                    .build("ashenremnants:god_killer_dart"));
}
