package com.ashenremnants.registry;

import com.ashenremnants.AshenRemnants;
import com.ashenremnants.entity.DarkRavenEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModRavens {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(Registries.ENTITY_TYPE, AshenRemnants.MODID);
    public static final DeferredHolder<EntityType<?>, EntityType<DarkRavenEntity>> DARK_RAVEN =
            ENTITIES.register("dark_raven", () -> EntityType.Builder
                    .of(DarkRavenEntity::new, MobCategory.MISC)
                    .sized(0.7f, 0.6f).clientTrackingRange(8).build("ashenremnants:dark_raven"));

    public static void attributes(EntityAttributeCreationEvent event) {
        event.put(DARK_RAVEN.get(), DarkRavenEntity.createAttributes().build());
    }
    private ModRavens() {}
}
