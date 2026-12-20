package com.ashenremnants.registry;

import com.ashenremnants.AshenRemnants;
import com.simibubi.create.content.processing.sequenced.SequencedAssemblyItem;
import io.redspace.ironsspellbooks.api.spells.ISpellContainer;
import io.redspace.ironsspellbooks.registries.ItemRegistry;
import com.ashenremnants.item.AttributeAccessoryItem;
import com.ashenremnants.item.AttributeAccessoryItem.Mod;
import com.ashenremnants.item.EmberfangRapierItem;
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

    // ---- materials ----
    public static final DeferredItem<Item> ASH_INGOT = tab(ITEMS.registerSimpleItem("ash_ingot"));
    public static final DeferredItem<Item> VOID_THREAD = tab(ITEMS.registerSimpleItem("void_thread"));

    // ---- Ashen Plate (heavy, melee-leaning) ----
    public static final DeferredItem<ArmorItem> ASHEN_PLATE_HELMET = tab(armor("ashen_plate_helmet", ModArmorMaterials.ASHEN_PLATE, ArmorItem.Type.HELMET, 34));
    public static final DeferredItem<ArmorItem> ASHEN_PLATE_CHESTPLATE = tab(armor("ashen_plate_chestplate", ModArmorMaterials.ASHEN_PLATE, ArmorItem.Type.CHESTPLATE, 34));
    public static final DeferredItem<ArmorItem> ASHEN_PLATE_LEGGINGS = tab(armor("ashen_plate_leggings", ModArmorMaterials.ASHEN_PLATE, ArmorItem.Type.LEGGINGS, 34));
    public static final DeferredItem<ArmorItem> ASHEN_PLATE_BOOTS = tab(armor("ashen_plate_boots", ModArmorMaterials.ASHEN_PLATE, ArmorItem.Type.BOOTS, 34));

    // ---- Voidweave (light, caster-leaning) ----
    public static final DeferredItem<ArmorItem> VOIDWEAVE_HOOD = tab(armor("voidweave_hood", ModArmorMaterials.VOIDWEAVE, ArmorItem.Type.HELMET, 20));
    public static final DeferredItem<ArmorItem> VOIDWEAVE_ROBE = tab(armor("voidweave_robe", ModArmorMaterials.VOIDWEAVE, ArmorItem.Type.CHESTPLATE, 20));
    public static final DeferredItem<ArmorItem> VOIDWEAVE_TROUSERS = tab(armor("voidweave_trousers", ModArmorMaterials.VOIDWEAVE, ArmorItem.Type.LEGGINGS, 20));
    public static final DeferredItem<ArmorItem> VOIDWEAVE_BOOTS = tab(armor("voidweave_boots", ModArmorMaterials.VOIDWEAVE, ArmorItem.Type.BOOTS, 20));

    // ---- Exo-Tech (manufactured with Create machinery; see data/ashenremnants/recipe/exo) ----
    public static final DeferredItem<Item> EXO_ALLOY_INGOT = tab(ITEMS.registerSimpleItem("exo_alloy_ingot"));
    public static final DeferredItem<Item> EXO_PLATING = tab(ITEMS.registerSimpleItem("exo_plating"));
    public static final DeferredItem<Item> EXO_CIRCUIT = tab(ITEMS.registerSimpleItem("exo_circuit"));
    // Transitional item used only inside the Exo Circuit sequenced-assembly recipe (not in the creative tab).
    public static final DeferredItem<SequencedAssemblyItem> INCOMPLETE_EXO_CIRCUIT =
            ITEMS.register("incomplete_exo_circuit", () -> new SequencedAssemblyItem(new Item.Properties()));

    public static final DeferredItem<ArmorItem> EXO_TECH_HELMET = tab(armor("exo_tech_helmet", ModArmorMaterials.EXO_TECH, ArmorItem.Type.HELMET, 45));
    public static final DeferredItem<ArmorItem> EXO_TECH_CHESTPLATE = tab(armor("exo_tech_chestplate", ModArmorMaterials.EXO_TECH, ArmorItem.Type.CHESTPLATE, 45));
    public static final DeferredItem<ArmorItem> EXO_TECH_LEGGINGS = tab(armor("exo_tech_leggings", ModArmorMaterials.EXO_TECH, ArmorItem.Type.LEGGINGS, 45));
    public static final DeferredItem<ArmorItem> EXO_TECH_BOOTS = tab(armor("exo_tech_boots", ModArmorMaterials.EXO_TECH, ArmorItem.Type.BOOTS, 45));

    // ---- Auric Tesla (golden lightning-focused armor; visual reference: user-circled gold set) ----
    public static final DeferredItem<Item> AURIC_ALLOY = tab(ITEMS.registerSimpleItem("auric_alloy"));
    public static final DeferredItem<ArmorItem> AURIC_TESLA_HELMET = tab(armor("auric_tesla_helmet", ModArmorMaterials.AURIC_TESLA, ArmorItem.Type.HELMET, 45));
    public static final DeferredItem<ArmorItem> AURIC_TESLA_CHESTPLATE = tab(armor("auric_tesla_chestplate", ModArmorMaterials.AURIC_TESLA, ArmorItem.Type.CHESTPLATE, 45));
    public static final DeferredItem<ArmorItem> AURIC_TESLA_LEGGINGS = tab(armor("auric_tesla_leggings", ModArmorMaterials.AURIC_TESLA, ArmorItem.Type.LEGGINGS, 45));
    public static final DeferredItem<ArmorItem> AURIC_TESLA_BOOTS = tab(armor("auric_tesla_boots", ModArmorMaterials.AURIC_TESLA, ArmorItem.Type.BOOTS, 45));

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

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TAB = TABS.register("main", () ->
            CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + AshenRemnants.MODID))
                    .icon(() -> new ItemStack(ASH_INGOT.get()))
                    .displayItems((params, out) -> {
                        TAB_ORDER.forEach(s -> out.accept(s.get()));
                        // Test access to the Exo-Tech spell: Iron's Spells scrolls, levels 1-5.
                        for (int lvl = 1; lvl <= 5; lvl++) {
                            ItemStack scroll = new ItemStack(ItemRegistry.SCROLL.get());
                            ISpellContainer.createScrollContainer(ModSpells.EXO_DISCHARGE.get(), lvl, scroll);
                            out.accept(scroll);
                        }
                        for (int lvl = 1; lvl <= 5; lvl++) {
                            ItemStack scroll = new ItemStack(ItemRegistry.SCROLL.get());
                            ISpellContainer.createScrollContainer(ModSpells.AURIC_TESLA_SURGE.get(), lvl, scroll);
                            out.accept(scroll);
                        }
                    })
                    .build());

    private static DeferredItem<ArmorItem> armor(String name, net.minecraft.core.Holder<ArmorMaterial> mat, ArmorItem.Type type, int durabilityMult) {
        return ITEMS.register(name, () -> new ArmorItem(mat, type, new Item.Properties().durability(type.getDurability(durabilityMult))));
    }

    private ModItems() {}
}
