package com.ashenremnants.spell;

import java.util.ArrayList;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import com.ashenremnants.registry.ModEffects;

/** Server-authoritative stationary cloud. Based on the reference
 * PlagueCloudEntity damage cadence and PestilenceCloakCloudEntity owner bounds.
 * Runtime tracking is not persistent across server restarts.
 */
public final class PestilenceCloud {
    private static final ArrayList<PestilenceCloud> ACTIVE = new ArrayList<>();
    private final ServerLevel level;
    private final LivingEntity owner;
    private final AreaEffectCloud visual;
    private final float radius, damage;
    private int age;
    private final int lifetime;

    private PestilenceCloud(ServerLevel level, LivingEntity owner, float radius,
                           int lifetime, float damage) {
        this.level = level;
        this.owner = owner;
        this.radius = radius;
        this.lifetime = lifetime;
        this.damage = damage;
        visual = new AreaEffectCloud(level, owner.getX(), owner.getY(), owner.getZ());
        visual.setOwner(owner);
        visual.setRadius(radius);
        visual.setDuration(lifetime);
        visual.setWaitTime(0);
        visual.setRadiusPerTick(0);
        visual.setRadiusOnUse(0);
        visual.setDurationOnUse(0);
        visual.setParticle(ParticleTypes.ENTITY_EFFECT);
    }

    public static void launch(ServerLevel level, LivingEntity owner, float radius,
                              int lifetime, float damage) {
        var cloud = new PestilenceCloud(level, owner, radius, lifetime, damage);
        if (level.addFreshEntity(cloud.visual)) ACTIVE.add(cloud);
    }

    public static void onServerTick(ServerTickEvent.Post event) {
        var iterator = ACTIVE.iterator();
        while (iterator.hasNext()) {
            var cloud = iterator.next();
            if (cloud.tick()) iterator.remove();
        }
    }

    private boolean tick() {
        if (visual.isRemoved() || !owner.isAlive() || owner.level() != level || ++age > lifetime) {
            visual.discard();
            return true;
        }
        var p = visual.position();
        // Reference uses a rectangular owner check extending one block below
        // and 3.5 blocks above the cloud origin.
        AABB ownerArea = new AABB(p.x-radius, p.y-1, p.z-radius,
                p.x+radius, p.y+3.5, p.z+radius);
        if (ownerArea.contains(owner.position())) {
            owner.addEffect(new MobEffectInstance(ModEffects.PESTILENCE_CLOAK_BUFF, 10, 0, false, false));
        }
        if (age % 20 == 0) {
            AABB bounds = new AABB(p.x - radius, p.y - 0.25, p.z - radius,
                    p.x + radius, p.y + 0.5, p.z + radius);
            for (LivingEntity target : level.getEntitiesOfClass(LivingEntity.class, bounds,
                    t -> t.isAlive() && !(t instanceof Player) && t != owner && !owner.isAlliedTo(t))) {
                target.hurt(level.damageSources().indirectMagic(visual, owner), damage);
                target.addEffect(new MobEffectInstance(ModEffects.PLAGUE, 200, 0), owner);
            }
        }
        return false;
    }
}
