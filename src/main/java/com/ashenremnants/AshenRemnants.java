package com.ashenremnants;

import com.ashenremnants.ability.AuricChargeLifecycle;
import com.ashenremnants.registry.ModArmorMaterials;
import com.ashenremnants.registry.ModItems;
import com.ashenremnants.registry.ModEffects;
import com.ashenremnants.registry.ModSpells;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(AshenRemnants.MODID)
public class AshenRemnants {
    public static final String MODID = "ashenremnants";

    public AshenRemnants(IEventBus modBus) {
        modBus.addListener(com.ashenremnants.network.MarsCannonsPayload::register);
        modBus.addListener(com.ashenremnants.network.ArmorAbilityPayload::register);
        ModArmorMaterials.ARMOR_MATERIALS.register(modBus);
        ModItems.ITEMS.register(modBus);
        ModItems.TABS.register(modBus);
        ModEffects.EFFECTS.register(modBus);
        ModSpells.SPELLS.register(modBus);
        com.ashenremnants.registry.ModRavens.ENTITIES.register(modBus);
        com.ashenremnants.registry.ModMarsCannons.ENTITIES.register(modBus);
        com.ashenremnants.registry.ModGodKillerDarts.ENTITIES.register(modBus);
        modBus.addListener(com.ashenremnants.registry.ModRavens::attributes);
        net.neoforged.neoforge.common.NeoForge.EVENT_BUS.addListener(AuricChargeLifecycle::onEffectExpired);
        net.neoforged.neoforge.common.NeoForge.EVENT_BUS.addListener(AuricChargeLifecycle::onEffectRemoved);
        net.neoforged.neoforge.common.NeoForge.EVENT_BUS.addListener(com.ashenremnants.ability.MarsCannonsSessions::onServerTick);
        net.neoforged.neoforge.common.NeoForge.EVENT_BUS.addListener((net.neoforged.neoforge.event.server.ServerStoppingEvent event) -> com.ashenremnants.ability.MarsCannonsSessions.clear());
        net.neoforged.neoforge.common.NeoForge.EVENT_BUS.addListener(com.ashenremnants.spell.PestilenceCloud::onServerTick);
        net.neoforged.neoforge.common.NeoForge.EVENT_BUS.addListener(com.ashenremnants.spell.DreadPulse::onServerTick);
        net.neoforged.neoforge.common.NeoForge.EVENT_BUS.addListener(com.ashenremnants.spell.BurningMeteorFlight::onServerTick);
        net.neoforged.neoforge.common.NeoForge.EVENT_BUS.addListener(com.ashenremnants.spell.ImpalingColumnStrike::onServerTick);
    }
}
