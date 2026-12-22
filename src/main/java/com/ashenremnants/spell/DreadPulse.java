package com.ashenremnants.spell;

import com.ashenremnants.AshenRemnants;
import com.ashenremnants.registry.ModEffects;
import io.redspace.ironsspellbooks.registries.ParticleRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/** Server-side timed pulse. The original reference uses a non-rendered entity
 * and a dragon-fire particle ring; this implementation tracks the pulse on ticks.
 */
public final class DreadPulse {
    private static final TagKey<EntityType<?>> IMMUNE = TagKey.create(
        Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "dread_immune_entities"));
    private static final ArrayList<DreadPulse> ACTIVE = new ArrayList<>();
    private final ServerLevel level;
    private final LivingEntity owner;
    private final Vec3 origin;
    private final float radius, threshold;
    private final int duration, amplifier;
    private final Set<UUID> affected = new HashSet<>();
    private float current;

    private DreadPulse(ServerLevel level, LivingEntity owner, float radius, float threshold, int duration) {
        this.level = level;
        this.owner = owner;
        this.origin = owner.position();
        this.radius = radius;
        this.threshold = threshold;
        this.duration = duration;
        this.amplifier = Math.max(0, Math.round((threshold - 20) / 5));
    }

    public static void start(ServerLevel level, LivingEntity owner, float radius, float threshold, int duration) {
        ACTIVE.add(new DreadPulse(level, owner, radius, threshold, duration));
    }

    public static void onServerTick(ServerTickEvent.Post event) {
        var it = ACTIVE.iterator();
        while (it.hasNext()) {
            DreadPulse pulse = it.next();
            if (!pulse.owner.isAlive() || pulse.owner.level() != pulse.level) {
                it.remove();
                continue;
            }
            pulse.tick();
            if (pulse.current >= pulse.radius) it.remove();
        }
    }

    private void tick() {
        float previous = current;
        current = Math.min(radius, current + 1.5f);
        for (int i = 0; i < 96; i++) {
            double angle = 2 * Math.PI * i / 96;
            level.sendParticles(ParticleRegistry.DRAGON_FIRE_PARTICLE.get(),
                origin.x + current * Math.cos(angle), origin.y + 0.05,
                origin.z + current * Math.sin(angle), 1, 0, 0, 0, 0);
        }
        AABB area = new AABB(origin.x-current, origin.y-current, origin.z-current,
                             origin.x+current, origin.y+current, origin.z+current);
        for (LivingEntity target : level.getEntitiesOfClass(LivingEntity.class, area)) {
            double distance = target.distanceToSqr(origin);
            if (target == owner || !target.isAlive() || owner.isAlliedTo(target)
                || target.getType().is(IMMUNE) || affected.contains(target.getUUID())
                || distance > current * current || (previous > 0 && distance <= previous * previous)
                || target.getHealth() > threshold) continue;
            target.addEffect(new MobEffectInstance(ModEffects.DREAD, duration, amplifier));
            affected.add(target.getUUID());
        }
    }
}
