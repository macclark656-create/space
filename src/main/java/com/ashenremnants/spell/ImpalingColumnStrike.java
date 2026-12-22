package com.ashenremnants.spell;

import java.util.ArrayList;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

/** Timed ground strikes; original shard models and animations remain to be ported. */
public final class ImpalingColumnStrike {
    private static final ArrayList<ImpalingColumnStrike> ACTIVE = new ArrayList<>();
    private final ServerLevel level;
    private final LivingEntity owner;
    private final Vec3 point;
    private final float damage, scale;
    private int delay;

    private ImpalingColumnStrike(ServerLevel level, LivingEntity owner, Vec3 point,
                                int delay, float damage, float scale) {
        this.level = level;
        this.owner = owner;
        this.point = point;
        this.delay = delay;
        this.damage = damage;
        this.scale = scale;
    }

    public static void schedule(ServerLevel level, LivingEntity owner, Vec3 point,
                                int delay, float damage, float scale) {
        ACTIVE.add(new ImpalingColumnStrike(level, owner, point, delay, damage, scale));
    }

    public static void onServerTick(ServerTickEvent.Post event) {
        var it = ACTIVE.iterator();
        while (it.hasNext()) {
            var strike = it.next();
            if (!strike.owner.isAlive() || strike.owner.level() != strike.level
                    || !strike.level.hasChunkAt(net.minecraft.core.BlockPos.containing(strike.point))) {
                it.remove();
            } else if (strike.delay-- <= 0) {
                strike.hit();
                it.remove();
            }
        }
    }

    private void hit() {
        AABB bounds = new AABB(point, point).inflate(0.65 * scale, 1.5 * scale, 0.65 * scale);
        for (LivingEntity target : level.getEntitiesOfClass(LivingEntity.class, bounds,
                e -> e != owner && e.isAlive() && !owner.isAlliedTo(e))) {
            target.hurt(level.damageSources().indirectMagic(owner, owner), damage);
        }
        level.sendParticles(ParticleTypes.CRIT, point.x, point.y + scale, point.z,
                18, .3 * scale, .6 * scale, .3 * scale, .1);
        level.playSound(null, point.x, point.y, point.z, SoundEvents.STONE_BREAK,
                SoundSource.PLAYERS, 1, .8f);
    }
}
