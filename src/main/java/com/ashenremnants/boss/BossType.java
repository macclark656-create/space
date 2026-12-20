package com.ashenremnants.boss;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BiomeTags;
import net.neoforged.neoforge.common.Tags;

import java.util.List;
import java.util.Locale;

/**
 * The eight Ashen Remnants encounters. Internal IDs and display names are original;
 * the encounter inspiration is documented in DEVELOPMENT_ROADMAP.md.
 *
 * Progression: stage 1 -> 2 -> 3 -> 4 -> 5. The two stage-5 bosses are independent
 * of each other (either order); both only require the stage-4 bosses.
 */
public enum BossType {
    DUNE_WYRM         ("dune_wyrm",        1, Environment.DESERT),
    EMBER_ECHO        ("ember_echo",       2, Environment.OVERWORLD),
    TIDEBREAKER       ("tidebreaker",      2, Environment.OCEAN),
    PROFANED_SERAPH   ("profaned_seraph",  3, Environment.OVERWORLD_DAY),
    STAR_DEVOURER     ("star_devourer",    4, Environment.OVERWORLD_NIGHT),
    CINDER_DRAKE      ("cinder_drake",     4, Environment.JUNGLE),
    IRONCLAD_TRINITY  ("ironclad_trinity", 5, Environment.OVERWORLD),
    ASHEN_WITCH_QUEEN ("ashen_witch_queen",5, Environment.OVERWORLD);

    public enum Environment {
        OVERWORLD, OVERWORLD_DAY, OVERWORLD_NIGHT, DESERT, OCEAN, JUNGLE;

        public boolean allows(ServerLevel level, BlockPos pos) {
            // Compare resource keys by value, not object identity. This keeps the
            // environment check correct even if an equivalent key instance is supplied.
            if (!level.dimension().equals(net.minecraft.world.level.Level.OVERWORLD)) return false;
            return switch (this) {
                case OVERWORLD -> true;
                case OVERWORLD_DAY -> level.isDay();
                case OVERWORLD_NIGHT -> level.isNight();
                case DESERT -> level.getBiome(pos).is(Tags.Biomes.IS_DESERT);
                case OCEAN -> level.getBiome(pos).is(BiomeTags.IS_OCEAN);
                case JUNGLE -> level.getBiome(pos).is(BiomeTags.IS_JUNGLE);
            };
        }

        public String langKey() { return "summon.ashenremnants.env." + name().toLowerCase(Locale.ROOT); }
    }

    private final String id;
    private final int stage;
    private final Environment environment;

    BossType(String id, int stage, Environment environment) {
        this.id = id; this.stage = stage; this.environment = environment;
    }

    public String id() { return id; }
    public int stage() { return stage; }
    public Environment environment() { return environment; }
    public String langKey() { return "boss.ashenremnants." + id; }

    /** Bosses that must be defeated (world-wide) before this one can be summoned. */
    public List<BossType> prerequisites() {
        return switch (this) {
            case DUNE_WYRM -> List.of();
            case EMBER_ECHO, TIDEBREAKER -> List.of(DUNE_WYRM);
            case PROFANED_SERAPH -> List.of(EMBER_ECHO, TIDEBREAKER);
            case STAR_DEVOURER, CINDER_DRAKE -> List.of(PROFANED_SERAPH);
            case IRONCLAD_TRINITY, ASHEN_WITCH_QUEEN -> List.of(STAR_DEVOURER, CINDER_DRAKE);
        };
    }

    public static BossType byId(String id) {
        for (BossType t : values()) if (t.id.equals(id)) return t;
        return null;
    }
}
