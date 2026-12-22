package com.ashenremnants.registry;

import com.ashenremnants.AshenRemnants;
import com.simibubi.create.content.processing.sequenced.SequencedAssemblyItem;
import io.redspace.ironsspellbooks.api.spells.ISpellContainer;
import io.redspace.ironsspellbooks.registries.ItemRegistry;
import com.ashenremnants.item.AttributeAccessoryItem;
import com.ashenremnants.item.AttributeAccessoryItem.Mod;
import com.ashenremnants.item.EmberfangRapierItem;
import com.ashenremnants.item.ExoTechArmorItem;
import com.ashenremnants.item.AuricTeslaArmorItem;
import com.ashenremnants.item.ArsenalT1ArmorItem;
import io.redspace.ironsspellbooks.api.registry.AttributeRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.*;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AshenRemnants.MODID);
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, AshenRemnants.MODID);

    private static final List<Supplier<? extends Item>> TAB_ORDER = new ArrayList<>();

    private static <T extends Item> DeferredItem<T> tab(DeferredItem<T> item) {
        TAB_ORDER.add(item);
        return item;
    }

    // Source weapon items: registered and exposed in the main creative tab.
    public static final DeferredItem<SwordItem> BELLADONNA_SPIRIT_STAFF = tab(ITEMS.register("belladonna_spirit_staff", () ->
            new com.ashenremnants.item.SourceWeaponItem(ModTiers.ASHEN, new Item.Properties().stacksTo(1)
                    .attributes(SwordItem.createAttributes(ModTiers.ASHEN, 3, -2.4F)), "belladonna_spirit_staff")));
    public static final DeferredItem<SwordItem> CORVID_HARBINGER_STAFF = tab(ITEMS.register("corvid_harbinger_staff", () ->
            new com.ashenremnants.item.SourceWeaponItem(ModTiers.ASHEN, new Item.Properties().stacksTo(1)
                    .attributes(SwordItem.createAttributes(ModTiers.ASHEN, 3, -2.4F)), "corvid_harbinger_staff")));
    public static final DeferredItem<SwordItem> DEFILED_GREATSWORD = tab(ITEMS.register("defiled_greatsword", () ->
            new com.ashenremnants.item.SourceWeaponItem(ModTiers.ASHEN, new Item.Properties().stacksTo(1)
                    .attributes(SwordItem.createAttributes(ModTiers.ASHEN, 3, -2.4F)), "defiled_greatsword")));
    public static final DeferredItem<SwordItem> EARTH_SPLITTER = tab(ITEMS.register("earth_splitter", () ->
            new com.ashenremnants.item.SourceWeaponItem(ModTiers.ASHEN, new Item.Properties().stacksTo(1)
                    .attributes(SwordItem.createAttributes(ModTiers.ASHEN, 3, -2.4F)), "earth_splitter")));
    public static final DeferredItem<SwordItem> ENDO_HYDRA_STAFF = tab(ITEMS.register("endo_hydra_staff", () ->
            new com.ashenremnants.item.SourceWeaponItem(ModTiers.ASHEN, new Item.Properties().stacksTo(1)
                    .attributes(SwordItem.createAttributes(ModTiers.ASHEN, 3, -2.4F)), "endo_hydra_staff")));
    public static final DeferredItem<SwordItem> HIGH_RULER_SWORD = tab(ITEMS.register("high_ruler_sword", () ->
            new com.ashenremnants.item.SourceWeaponItem(ModTiers.ASHEN, new Item.Properties().stacksTo(1)
                    .attributes(SwordItem.createAttributes(ModTiers.ASHEN, 3, -2.4F)), "high_ruler_sword")));
    public static final DeferredItem<SwordItem> MURASAMA_BLADE = tab(ITEMS.register("murasama_blade", () ->
            new com.ashenremnants.item.SourceWeaponItem(ModTiers.ASHEN, new Item.Properties().stacksTo(1)
                    .attributes(SwordItem.createAttributes(ModTiers.ASHEN, 3, -2.4F)), "murasama_blade")));
    public static final DeferredItem<SwordItem> PHASEBLADE = tab(ITEMS.register("phaseblade", () ->
            new com.ashenremnants.item.SourceWeaponItem(ModTiers.ASHEN, new Item.Properties().stacksTo(1)
                    .attributes(SwordItem.createAttributes(ModTiers.ASHEN, 3, -2.4F)), "phaseblade")));
    public static final DeferredItem<SwordItem> PHASESLAYER = tab(ITEMS.register("phaseslayer", () ->
            new com.ashenremnants.item.SourceWeaponItem(ModTiers.ASHEN, new Item.Properties().stacksTo(1)
                    .attributes(SwordItem.createAttributes(ModTiers.ASHEN, 3, -2.4F)), "phaseslayer")));
    public static final DeferredItem<SwordItem> THE_BURNING_SKY = tab(ITEMS.register("the_burning_sky", () ->
            new com.ashenremnants.item.SourceWeaponItem(ModTiers.ASHEN, new Item.Properties().stacksTo(1)
                    .attributes(SwordItem.createAttributes(ModTiers.ASHEN, 3, -2.4F)), "the_burning_sky")));
    public static final DeferredItem<SwordItem> THE_HIVE = tab(ITEMS.register("the_hive", () ->
            new com.ashenremnants.item.SourceWeaponItem(ModTiers.ASHEN, new Item.Properties().stacksTo(1)
                    .attributes(SwordItem.createAttributes(ModTiers.ASHEN, 3, -2.4F)), "the_hive")));

    public static final DeferredItem<SwordItem> SINGULARITY = tab(ITEMS.register("singularity", () ->
            new com.ashenremnants.item.SourceWeaponItem(ModTiers.ASHEN, new Item.Properties().stacksTo(1)
                    .attributes(SwordItem.createAttributes(ModTiers.ASHEN, 3, -2.4F)), "singularity")));

    // ---- materials ----
    public static final DeferredItem<Item> EXO_PRISM = ITEMS.registerSimpleItem("exo_prism");
    public static final DeferredItem<Item> MYSTERIOUS_CIRCUITRY = ITEMS.registerSimpleItem("mysterious_circuitry");

    // ---- Exo-Tech (manufactured with Create machinery; see data/ashenremnants/recipe/exo) ----
    public static final DeferredItem<Item> EXO_ALLOY_INGOT = tab(ITEMS.registerSimpleItem("exo_alloy_ingot"));
    public static final DeferredItem<Item> EXO_PLATING = tab(ITEMS.registerSimpleItem("exo_plating"));
    public static final DeferredItem<Item> EXO_CIRCUIT = tab(ITEMS.registerSimpleItem("exo_circuit"));
    // Exo Mechs progression material; the encounter drop is wired when its boss entity is implemented.
    public static final DeferredItem<Item> EXO_MECHS_CORE = tab(ITEMS.registerSimpleItem("exo_mechs_core"));
    // Transitional item used only inside the Exo Circuit sequenced-assembly recipe (not in the creative tab).
    public static final DeferredItem<SequencedAssemblyItem> INCOMPLETE_EXO_CIRCUIT =
            ITEMS.register("incomplete_exo_circuit", () -> new SequencedAssemblyItem(new Item.Properties()));

    public static final DeferredItem<ExoTechArmorItem> EXO_TECH_HELMET = tab(exoArmor(ArmorItem.Type.HELMET, 45));
    public static final DeferredItem<ExoTechArmorItem> EXO_TECH_CHESTPLATE = tab(exoArmor(ArmorItem.Type.CHESTPLATE, 45));
    public static final DeferredItem<ExoTechArmorItem> EXO_TECH_LEGGINGS = tab(exoArmor(ArmorItem.Type.LEGGINGS, 45));
    public static final DeferredItem<ExoTechArmorItem> EXO_TECH_BOOTS = tab(exoArmor(ArmorItem.Type.BOOTS, 45));

    // Auric Tesla: independent Blockbench geometry, texture, and GeckoLib renderer.
    public static final DeferredItem<AuricTeslaArmorItem> AURIC_TESLA_HELMET = tab(auricTeslaArmor(ArmorItem.Type.HELMET));
    public static final DeferredItem<AuricTeslaArmorItem> AURIC_TESLA_CHESTPLATE = tab(auricTeslaArmor(ArmorItem.Type.CHESTPLATE));
    public static final DeferredItem<AuricTeslaArmorItem> AURIC_TESLA_LEGGINGS = tab(auricTeslaArmor(ArmorItem.Type.LEGGINGS));
    public static final DeferredItem<AuricTeslaArmorItem> AURIC_TESLA_BOOTS = tab(auricTeslaArmor(ArmorItem.Type.BOOTS));

    public static final DeferredItem<ArsenalT1ArmorItem> ARSENAL_T1_HELMET = tab(arsenalT1Armor(ArmorItem.Type.HELMET));
    public static final DeferredItem<ArsenalT1ArmorItem> ARSENAL_T1_CHESTPLATE = tab(arsenalT1Armor(ArmorItem.Type.CHESTPLATE));
    public static final DeferredItem<ArsenalT1ArmorItem> ARSENAL_T1_LEGGINGS = tab(arsenalT1Armor(ArmorItem.Type.LEGGINGS));
    public static final DeferredItem<ArsenalT1ArmorItem> ARSENAL_T1_BOOTS = tab(arsenalT1Armor(ArmorItem.Type.BOOTS));

    // ---- source armor sets ----
    public static final DeferredItem<com.ashenremnants.item.DistortedEnvoyArmorItem> DISTORTED_ENVOY_HELMET = tab(ITEMS.register("distorted_envoy_helmet", () ->
            new com.ashenremnants.item.DistortedEnvoyArmorItem(ModArmorMaterials.DISTORTED_ENVOY, ArmorItem.Type.HELMET, new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(45)))));
    public static final DeferredItem<com.ashenremnants.item.DistortedEnvoyArmorItem> DISTORTED_ENVOY_CHESTPLATE = tab(ITEMS.register("distorted_envoy_chestplate", () ->
            new com.ashenremnants.item.DistortedEnvoyArmorItem(ModArmorMaterials.DISTORTED_ENVOY, ArmorItem.Type.CHESTPLATE, new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(45)))));
    public static final DeferredItem<com.ashenremnants.item.DistortedEnvoyArmorItem> DISTORTED_ENVOY_LEGGINGS = tab(ITEMS.register("distorted_envoy_leggings", () ->
            new com.ashenremnants.item.DistortedEnvoyArmorItem(ModArmorMaterials.DISTORTED_ENVOY, ArmorItem.Type.LEGGINGS, new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(45)))));
    public static final DeferredItem<com.ashenremnants.item.DistortedEnvoyArmorItem> DISTORTED_ENVOY_BOOTS = tab(ITEMS.register("distorted_envoy_boots", () ->
            new com.ashenremnants.item.DistortedEnvoyArmorItem(ModArmorMaterials.DISTORTED_ENVOY, ArmorItem.Type.BOOTS, new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(45)))));
    public static final DeferredItem<com.ashenremnants.item.EarthenPaladinArmorItem> EARTHEN_PALADIN_HELMET = tab(ITEMS.register("earthen_paladin_helmet", () ->
            new com.ashenremnants.item.EarthenPaladinArmorItem(ModArmorMaterials.EARTHEN_PALADIN, ArmorItem.Type.HELMET, new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(50)))));
    public static final DeferredItem<com.ashenremnants.item.EarthenPaladinArmorItem> EARTHEN_PALADIN_CHESTPLATE = tab(ITEMS.register("earthen_paladin_chestplate", () ->
            new com.ashenremnants.item.EarthenPaladinArmorItem(ModArmorMaterials.EARTHEN_PALADIN, ArmorItem.Type.CHESTPLATE, new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(50)))));
    public static final DeferredItem<com.ashenremnants.item.EarthenPaladinArmorItem> EARTHEN_PALADIN_LEGGINGS = tab(ITEMS.register("earthen_paladin_leggings", () ->
            new com.ashenremnants.item.EarthenPaladinArmorItem(ModArmorMaterials.EARTHEN_PALADIN, ArmorItem.Type.LEGGINGS, new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(50)))));
    public static final DeferredItem<com.ashenremnants.item.EarthenPaladinArmorItem> EARTHEN_PALADIN_BOOTS = tab(ITEMS.register("earthen_paladin_boots", () ->
            new com.ashenremnants.item.EarthenPaladinArmorItem(ModArmorMaterials.EARTHEN_PALADIN, ArmorItem.Type.BOOTS, new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(50)))));
    public static final DeferredItem<com.ashenremnants.item.FearmongerArmorItem> FEARMONGER_HELMET = tab(ITEMS.register("fearmonger_helmet", () ->
            new com.ashenremnants.item.FearmongerArmorItem(ModArmorMaterials.FEARMONGER, ArmorItem.Type.HELMET, new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(45)))));
    public static final DeferredItem<com.ashenremnants.item.FearmongerArmorItem> FEARMONGER_CHESTPLATE = tab(ITEMS.register("fearmonger_chestplate", () ->
            new com.ashenremnants.item.FearmongerArmorItem(ModArmorMaterials.FEARMONGER, ArmorItem.Type.CHESTPLATE, new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(45)))));
    public static final DeferredItem<com.ashenremnants.item.FearmongerArmorItem> FEARMONGER_LEGGINGS = tab(ITEMS.register("fearmonger_leggings", () ->
            new com.ashenremnants.item.FearmongerArmorItem(ModArmorMaterials.FEARMONGER, ArmorItem.Type.LEGGINGS, new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(45)))));
    public static final DeferredItem<com.ashenremnants.item.FearmongerArmorItem> FEARMONGER_BOOTS = tab(ITEMS.register("fearmonger_boots", () ->
            new com.ashenremnants.item.FearmongerArmorItem(ModArmorMaterials.FEARMONGER, ArmorItem.Type.BOOTS, new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(45)))));
    public static final DeferredItem<com.ashenremnants.item.PlaguebringerArmorItem> PLAGUEBRINGER_HELMET = tab(ITEMS.register("plaguebringer_helmet", () ->
            new com.ashenremnants.item.PlaguebringerArmorItem(ModArmorMaterials.PLAGUEBRINGER, ArmorItem.Type.HELMET, new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(45)))));
    public static final DeferredItem<com.ashenremnants.item.PlaguebringerArmorItem> PLAGUEBRINGER_CHESTPLATE = tab(ITEMS.register("plaguebringer_chestplate", () ->
            new com.ashenremnants.item.PlaguebringerArmorItem(ModArmorMaterials.PLAGUEBRINGER, ArmorItem.Type.CHESTPLATE, new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(45)))));
    public static final DeferredItem<com.ashenremnants.item.PlaguebringerArmorItem> PLAGUEBRINGER_LEGGINGS = tab(ITEMS.register("plaguebringer_leggings", () ->
            new com.ashenremnants.item.PlaguebringerArmorItem(ModArmorMaterials.PLAGUEBRINGER, ArmorItem.Type.LEGGINGS, new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(45)))));
    public static final DeferredItem<com.ashenremnants.item.PlaguebringerArmorItem> PLAGUEBRINGER_BOOTS = tab(ITEMS.register("plaguebringer_boots", () ->
            new com.ashenremnants.item.PlaguebringerArmorItem(ModArmorMaterials.PLAGUEBRINGER, ArmorItem.Type.BOOTS, new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(45)))));

    // ---- weapons ----
    public static final DeferredItem<EmberfangRapierItem> EMBERFANG_RAPIER =
            tab(ITEMS.register("emberfang_rapier", () -> new EmberfangRapierItem(ModTiers.ASHEN, new Item.Properties())));
    public static final DeferredItem<AxeItem> ASHEN_WARHAMMER =
            tab(ITEMS.register("ashen_warhammer", () -> new AxeItem(ModTiers.ASHEN,
                    new Item.Properties().attributes(AxeItem.createAttributes(ModTiers.ASHEN, 6.5F, -3.3F)))));
    public static final DeferredItem<SwordItem> STORMGLASS_DAGGER =
            tab(ITEMS.register("stormglass_dagger", () -> new SwordItem(ModTiers.STORMGLASS,
                    new Item.Properties().attributes(SwordItem.createAttributes(ModTiers.STORMGLASS, 1, -1.6F)))));
    // Hexbound Scepter: plain item; its spell attributes are added in GearAttributeHandler.
    public static final DeferredItem<Item> HEXBOUND_SCEPTER =
            tab(ITEMS.register("hexbound_scepter", () -> new Item(new Item.Properties().stacksTo(1).rarity(Rarity.RARE))));

    // ---- accessories (Accessories mod) ----
    public static final DeferredItem<AttributeAccessoryItem> EMBER_SIGNET = tab(ITEMS.register("ember_signet", () ->
            new AttributeAccessoryItem(new Item.Properties().stacksTo(1), List.of(
                    new Mod(() -> Attributes.ATTACK_DAMAGE, "ember_signet_dmg", 1.5, Operation.ADD_VALUE)))));
    public static final DeferredItem<AttributeAccessoryItem> VOIDTHREAD_AMULET = tab(ITEMS.register("voidthread_amulet", () ->
            new AttributeAccessoryItem(new Item.Properties().stacksTo(1), List.of(
                    new Mod(() -> AttributeRegistry.MAX_MANA, "voidthread_mana", 150, Operation.ADD_VALUE),
                    new Mod(() -> AttributeRegistry.MANA_REGEN, "voidthread_regen", 0.10, Operation.ADD_MULTIPLIED_BASE)))));
    public static final DeferredItem<AttributeAccessoryItem> CINDERHEART_CHARM = tab(ITEMS.register("cinderheart_charm", () ->
            new AttributeAccessoryItem(new Item.Properties().stacksTo(1), List.of(
                    new Mod(() -> Attributes.MAX_HEALTH, "cinderheart_hp", 4.0, Operation.ADD_VALUE),
                    new Mod(() -> AttributeRegistry.FIRE_SPELL_POWER, "cinderheart_fire", 0.10, Operation.ADD_MULTIPLIED_BASE)))));
    public static final DeferredItem<AttributeAccessoryItem> ASHEN_SASH = tab(ITEMS.register("ashen_sash", () ->
            new AttributeAccessoryItem(new Item.Properties().stacksTo(1), List.of(
                    new Mod(() -> Attributes.ARMOR_TOUGHNESS, "ashen_sash_tough", 1.0, Operation.ADD_VALUE),
                    new Mod(() -> Attributes.KNOCKBACK_RESISTANCE, "ashen_sash_kb", 0.10, Operation.ADD_VALUE)))));

    // ---- RoACW-inspired utility and spell accessories ----
    // These are original Ashen Remnants implementations, not copied source assets/code.
    public static final DeferredItem<AttributeAccessoryItem> AFFINITY_RING_BRIMSTONE = tab(accessory("affinity_ring_brimstone",
            new Mod(() -> AttributeRegistry.FIRE_SPELL_POWER, "affinity_brimstone_fire", 0.12, Operation.ADD_MULTIPLIED_BASE)));
    public static final DeferredItem<AttributeAccessoryItem> AFFINITY_RING_DRAGONFIRE = tab(accessory("affinity_ring_dragonfire",
            new Mod(() -> AttributeRegistry.FIRE_SPELL_POWER, "affinity_dragonfire_fire", 0.08, Operation.ADD_MULTIPLIED_BASE),
            new Mod(() -> AttributeRegistry.MANA_REGEN, "affinity_dragonfire_regen", 0.08, Operation.ADD_MULTIPLIED_BASE)));
    public static final DeferredItem<AttributeAccessoryItem> AFFINITY_RING_EARTHEN = tab(accessory("affinity_ring_earthen",
            new Mod(() -> Attributes.ARMOR, "affinity_earthen_armor", 1.0, Operation.ADD_VALUE),
            new Mod(() -> Attributes.MAX_HEALTH, "affinity_earthen_health", 2.0, Operation.ADD_VALUE)));
    public static final DeferredItem<AttributeAccessoryItem> AFFINITY_RING_EXO = tab(accessory("affinity_ring_exo",
            new Mod(() -> AttributeRegistry.MAX_MANA, "affinity_exo_mana", 100.0, Operation.ADD_VALUE),
            new Mod(() -> AttributeRegistry.MANA_REGEN, "affinity_exo_regen", 0.08, Operation.ADD_MULTIPLIED_BASE)));
    public static final DeferredItem<AttributeAccessoryItem> AFFINITY_RING_PLAGUE = tab(accessory("affinity_ring_plague",
            new Mod(() -> Attributes.MAX_HEALTH, "affinity_plague_health", 2.0, Operation.ADD_VALUE),
            new Mod(() -> Attributes.MOVEMENT_SPEED, "affinity_plague_speed", 0.03, Operation.ADD_MULTIPLIED_BASE)));

    public static final DeferredItem<AttributeAccessoryItem> ALCHEMICAL_DECANTER = tab(accessory("alchemical_decanter",
            new Mod(() -> AttributeRegistry.MAX_MANA, "decanter_mana", 75.0, Operation.ADD_VALUE),
            new Mod(() -> AttributeRegistry.MANA_REGEN, "decanter_regen", 0.10, Operation.ADD_MULTIPLIED_BASE)));
    public static final DeferredItem<AttributeAccessoryItem> AURIC_CODEX = tab(accessory("auric_codex",
            new Mod(() -> AttributeRegistry.MAX_MANA, "auric_codex_mana", 125.0, Operation.ADD_VALUE)));
    public static final DeferredItem<AttributeAccessoryItem> EARTHEN_PALADIN_OATH = tab(accessory("earthen_paladin_oath",
            new Mod(() -> Attributes.ARMOR, "earthen_oath_armor", 2.0, Operation.ADD_VALUE),
            new Mod(() -> Attributes.MAX_HEALTH, "earthen_oath_health", 2.0, Operation.ADD_VALUE)));
    public static final DeferredItem<AttributeAccessoryItem> ELDRITCH_SOUL_ARTIFACT = tab(accessory("eldritch_soul_artifact",
            new Mod(() -> AttributeRegistry.MAX_MANA, "eldritch_artifact_mana", 100.0, Operation.ADD_VALUE),
            new Mod(() -> Attributes.MAX_HEALTH, "eldritch_artifact_health", 2.0, Operation.ADD_VALUE)));
    public static final DeferredItem<AttributeAccessoryItem> ETHEREAL_TALISMAN = tab(accessory("ethereal_talisman",
            new Mod(() -> Attributes.MOVEMENT_SPEED, "ethereal_talisman_speed", 0.04, Operation.ADD_MULTIPLIED_BASE),
            new Mod(() -> AttributeRegistry.MANA_REGEN, "ethereal_talisman_regen", 0.05, Operation.ADD_MULTIPLIED_BASE)));
    public static final DeferredItem<AttributeAccessoryItem> EVASION_SCARF = tab(accessory("evasion_scarf",
            new Mod(() -> Attributes.MOVEMENT_SPEED, "evasion_scarf_speed", 0.07, Operation.ADD_MULTIPLIED_BASE)));
    public static final DeferredItem<AttributeAccessoryItem> NIGHTMARE_TOME = tab(accessory("nightmare_tome",
            new Mod(() -> AttributeRegistry.MAX_MANA, "nightmare_tome_mana", 150.0, Operation.ADD_VALUE),
            new Mod(() -> AttributeRegistry.MANA_REGEN, "nightmare_tome_regen", 0.08, Operation.ADD_MULTIPLIED_BASE)));
    public static final DeferredItem<AttributeAccessoryItem> STATIS_CURSE = tab(accessory("statis_curse",
            new Mod(() -> Attributes.MAX_HEALTH, "statis_curse_health", 4.0, Operation.ADD_VALUE),
            new Mod(() -> Attributes.ARMOR_TOUGHNESS, "statis_curse_toughness", 1.0, Operation.ADD_VALUE)));
    public static final DeferredItem<AttributeAccessoryItem> WINGS_OF_REBIRTH = tab(accessory("wings_of_rebirth",
            new Mod(() -> Attributes.MOVEMENT_SPEED, "wings_rebirth_speed", 0.04, Operation.ADD_MULTIPLIED_BASE),
            new Mod(() -> Attributes.MAX_HEALTH, "wings_rebirth_health", 2.0, Operation.ADD_VALUE)));

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TAB = TABS.register("main", () ->
            CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + AshenRemnants.MODID))
                    .icon(() -> new ItemStack(EXO_ALLOY_INGOT.get()))
                    .displayItems((params, out) -> {
                        TAB_ORDER.forEach(s -> out.accept(s.get()));
                        // Test access to the Exo-Tech spell: Iron's Spells scrolls, levels 1-5.
                        for (int lvl = 1; lvl <= 5; lvl++) {
                            ItemStack scroll = new ItemStack(ItemRegistry.SCROLL.get());
                            ISpellContainer.createScrollContainer(ModSpells.EXO_DISCHARGE.get(), lvl, scroll);
                            out.accept(scroll);
                        }
                    })
                    .build());

    private static DeferredItem<AttributeAccessoryItem> accessory(String name, Mod... mods) {
        return ITEMS.register(name, () -> new AttributeAccessoryItem(
                new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON), List.of(mods)));
    }

    private static DeferredItem<ExoTechArmorItem> exoArmor(ArmorItem.Type type, int durabilityMult) {
        String name = switch (type) {
            case HELMET -> "exo_tech_helmet";
            case CHESTPLATE -> "exo_tech_chestplate";
            case LEGGINGS -> "exo_tech_leggings";
            case BOOTS -> "exo_tech_boots";
            case BODY -> throw new IllegalArgumentException("Exo-Tech armor does not support the body slot");
        };
        return ITEMS.register(name, () -> new ExoTechArmorItem(ModArmorMaterials.EXO_TECH, type,
                new Item.Properties().durability(type.getDurability(durabilityMult))));
    }

    private static DeferredItem<ArsenalT1ArmorItem> arsenalT1Armor(ArmorItem.Type type) {
        String name = switch (type) {
            case HELMET -> "arsenal_t1_visor";
            case CHESTPLATE -> "arsenal_t1_cloak";
            case LEGGINGS -> "arsenal_t1_pants";
            case BOOTS -> "arsenal_t1_boots";
            case BODY -> throw new IllegalArgumentException("Arsenal T1 armor does not support the body slot");
        };
        return ITEMS.register(name, () -> new ArsenalT1ArmorItem(ModArmorMaterials.ARSENAL_T1, type,
                new Item.Properties().durability(type.getDurability(45))));
    }

    private static DeferredItem<AuricTeslaArmorItem> auricTeslaArmor(ArmorItem.Type type) {
        String name = switch (type) {
            case HELMET -> "auric_tesla_helmet";
            case CHESTPLATE -> "auric_tesla_chestplate";
            case LEGGINGS -> "auric_tesla_leggings";
            case BOOTS -> "auric_tesla_boots";
            case BODY -> throw new IllegalArgumentException("Auric Tesla armor does not support the body slot");
        };
        return ITEMS.register(name, () -> new AuricTeslaArmorItem(ModArmorMaterials.AURIC_TESLA, type,
                new Item.Properties().durability(type.getDurability(45))));
    }

    private static DeferredItem<ArmorItem> armor(String name, net.minecraft.core.Holder<ArmorMaterial> mat, ArmorItem.Type type, int durabilityMult) {
        return ITEMS.register(name, () -> new ArmorItem(mat, type, new Item.Properties().durability(type.getDurability(durabilityMult))));
    }

    private ModItems() {}
}
