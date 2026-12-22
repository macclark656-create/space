package com.ashenremnants.spell;

import com.ashenremnants.AshenRemnants;
import io.redspace.ironsspellbooks.api.config.DefaultConfig;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.registry.SchoolRegistry;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import io.redspace.ironsspellbooks.api.spells.CastSource;
import io.redspace.ironsspellbooks.api.spells.CastType;
import io.redspace.ironsspellbooks.api.spells.SpellRarity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** Partial port. Geo school is not present in the target dependency set;
 * holy is a temporary mapping pending the Geo school integration. */
public class ImpalingColumnSpell extends AbstractSpell {
    private static final ResourceLocation ID =
            ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, "impaling_column");
    private final DefaultConfig config = new DefaultConfig()
            .setMinRarity(SpellRarity.RARE)
            .setSchoolResource(SchoolRegistry.HOLY_RESOURCE)
            .setMaxLevel(5).setCooldownSeconds(30).setAllowCrafting(false).build();

    public ImpalingColumnSpell() {
        manaCostPerLevel = 15;
        baseSpellPower = 10;
        spellPowerPerLevel = 5;
        castTime = 15;
        baseManaCost = 75;
    }

    @Override public CastType getCastType() { return CastType.LONG; }
    @Override public DefaultConfig getDefaultConfig() { return config; }
    @Override public ResourceLocation getSpellResource() { return ID; }

    @Override
    public void onCast(Level level, int spellLevel, LivingEntity caster,
                       CastSource source, MagicData magicData) {
        if (level instanceof ServerLevel server) {
            Vec3 look = caster.getLookAngle();
            Vec3 horizontal = new Vec3(look.x, 0, look.z).normalize();
            if (horizontal.lengthSqr() > 0) {
                Vec3 side = new Vec3(-horizontal.z, 0, horizontal.x);
                int count = 5 + spellLevel;
                for (int i = 0; i < count; i++) {
                    double distance = 2 + i * 2.5;
                    double jitter = (caster.getRandom().nextDouble() - .5) * 1.2;
                    Vec3 point = caster.position().add(horizontal.scale(distance)).add(side.scale(jitter));
                    // Ground probe, bounded to avoid loading remote chunks.
                    if (!server.hasChunkAt(net.minecraft.core.BlockPos.containing(point))) continue;
                    var hit = server.clip(new net.minecraft.world.level.ClipContext(
                            point.add(0, 4, 0), point.add(0, -10, 0),
                            net.minecraft.world.level.ClipContext.Block.COLLIDER,
                            net.minecraft.world.level.ClipContext.Fluid.NONE, caster));
                    if (hit.getType() == net.minecraft.world.phys.HitResult.Type.MISS) continue;
                    ImpalingColumnStrike.schedule(server, caster, hit.getLocation(),
                            i * 3 + caster.getRandom().nextInt(3), getSpellPower(spellLevel, caster),
                            1 + (float)i / (count - 1) * 1.3f);
                }
            }
        }
        super.onCast(level, spellLevel, caster, source, magicData);
    }
}
