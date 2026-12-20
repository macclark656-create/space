package com.ashenremnants.boss;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.EnumSet;
import java.util.Set;

/** World-wide boss defeat tracking, stored with the overworld. */
public class BossProgressData extends SavedData {
    private static final String NAME = "ashenremnants_boss_progress";
    private static final String KEY = "defeated";

    private final Set<BossType> defeated = EnumSet.noneOf(BossType.class);

    public static final SavedData.Factory<BossProgressData> FACTORY =
            new SavedData.Factory<>(BossProgressData::new, BossProgressData::load, null);

    public static BossProgressData get(MinecraftServer server) {
        return server.overworld().getDataStorage().computeIfAbsent(FACTORY, NAME);
    }

    public static BossProgressData load(CompoundTag tag, HolderLookup.Provider registries) {
        BossProgressData data = new BossProgressData();
        for (Tag t : tag.getList(KEY, Tag.TAG_STRING)) {
            BossType type = BossType.byId(t.getAsString());
            if (type != null) data.defeated.add(type);
        }
        return data;
    }

    @Override
    public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
        ListTag list = new ListTag();
        for (BossType t : defeated) list.add(StringTag.valueOf(t.id()));
        tag.put(KEY, list);
        return tag;
    }

    public boolean isDefeated(BossType type) { return defeated.contains(type); }

    public boolean markDefeated(BossType type) {
        boolean changed = defeated.add(type);
        if (changed) setDirty();
        return changed;
    }

    public void clear() { defeated.clear(); setDirty(); }

    public boolean prerequisitesMet(BossType type) {
        return type.prerequisites().stream().allMatch(defeated::contains);
    }

    /** Both final bosses beaten: gates the ultimate crafting recipes later. */
    public boolean finalPairDefeated() {
        return defeated.contains(BossType.IRONCLAD_TRINITY) && defeated.contains(BossType.ASHEN_WITCH_QUEEN);
    }
}
