package com.ashenremnants.event;

import com.ashenremnants.AshenRemnants;
import com.ashenremnants.registry.ModItems;
import io.redspace.ironsspellbooks.api.registry.AttributeRegistry;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingEquipmentChangeEvent;
import net.neoforged.neoforge.event.ItemAttributeModifierEvent;

/**
 * Adds Iron's Spells attributes to our gear at runtime (so we never touch the
 * attribute registry during item registration) and handles the two set bonuses.
 */
@EventBusSubscriber(modid = AshenRemnants.MODID)
public final class GearAttributeHandler {
    private static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(AshenRemnants.MODID, path);
    }

    // ---------- per-item attributes ----------
    @SubscribeEvent
    public static void onItemAttributes(ItemAttributeModifierEvent event) {
        Item item = event.getItemStack().getItem();

        // Voidweave: caster pieces
        if (item == ModItems.VOIDWEAVE_HOOD.get())
            add(event, AttributeRegistry.MAX_MANA, "voidweave_hood_mana", 60, Operation.ADD_VALUE, EquipmentSlotGroup.HEAD);
        else if (item == ModItems.VOIDWEAVE_ROBE.get()) {
            add(event, AttributeRegistry.MAX_MANA, "voidweave_robe_mana", 100, Operation.ADD_VALUE, EquipmentSlotGroup.CHEST);
            add(event, AttributeRegistry.SPELL_POWER, "voidweave_robe_power", 0.05, Operation.ADD_MULTIPLIED_BASE, EquipmentSlotGroup.CHEST);
        } else if (item == ModItems.VOIDWEAVE_TROUSERS.get())
            add(event, AttributeRegistry.COOLDOWN_REDUCTION, "voidweave_legs_cdr", 0.05, Operation.ADD_MULTIPLIED_BASE, EquipmentSlotGroup.LEGS);
        else if (item == ModItems.VOIDWEAVE_BOOTS.get())
            add(event, AttributeRegistry.MANA_REGEN, "voidweave_boots_regen", 0.05, Operation.ADD_MULTIPLIED_BASE, EquipmentSlotGroup.FEET);

        // Ashen Plate: heavier, melee-leaning
        else if (item == ModItems.ASHEN_PLATE_CHESTPLATE.get())
            add(event, Attributes.ATTACK_DAMAGE, "ashen_plate_chest_dmg", 1.0, Operation.ADD_VALUE, EquipmentSlotGroup.CHEST);
        else if (item == ModItems.ASHEN_PLATE_BOOTS.get())
            add(event, Attributes.MOVEMENT_SPEED, "ashen_plate_boots_speed", -0.02, Operation.ADD_MULTIPLIED_BASE, EquipmentSlotGroup.FEET);

        // Exo-Tech: lightning-caster / skirmisher
        else if (item == ModItems.EXO_TECH_HELMET.get())
            add(event, AttributeRegistry.MAX_MANA, "exo_helmet_mana", 50, Operation.ADD_VALUE, EquipmentSlotGroup.HEAD);
        else if (item == ModItems.EXO_TECH_CHESTPLATE.get())
            add(event, AttributeRegistry.LIGHTNING_SPELL_POWER, "exo_chest_lightning", 0.10, Operation.ADD_MULTIPLIED_BASE, EquipmentSlotGroup.CHEST);
        else if (item == ModItems.EXO_TECH_LEGGINGS.get())
            add(event, Attributes.MOVEMENT_SPEED, "exo_legs_speed", 0.05, Operation.ADD_MULTIPLIED_BASE, EquipmentSlotGroup.LEGS);
        else if (item == ModItems.EXO_TECH_BOOTS.get())
            add(event, AttributeRegistry.COOLDOWN_REDUCTION, "exo_boots_cdr", 0.05, Operation.ADD_MULTIPLIED_BASE, EquipmentSlotGroup.FEET);

        // Auric Tesla: lightning-oriented armor attributes.
        else if (item == ModItems.AURIC_TESLA_HELMET.get())
            add(event, AttributeRegistry.MAX_MANA, "auric_helmet_mana", 75, Operation.ADD_VALUE, EquipmentSlotGroup.HEAD);
        else if (item == ModItems.AURIC_TESLA_CHESTPLATE.get())
            add(event, AttributeRegistry.LIGHTNING_SPELL_POWER, "auric_chest_lightning", 0.15, Operation.ADD_MULTIPLIED_BASE, EquipmentSlotGroup.CHEST);
        else if (item == ModItems.AURIC_TESLA_LEGGINGS.get())
            add(event, Attributes.MOVEMENT_SPEED, "auric_legs_speed", 0.04, Operation.ADD_MULTIPLIED_BASE, EquipmentSlotGroup.LEGS);
        else if (item == ModItems.AURIC_TESLA_BOOTS.get())
            add(event, AttributeRegistry.COOLDOWN_REDUCTION, "auric_boots_cdr", 0.05, Operation.ADD_MULTIPLIED_BASE, EquipmentSlotGroup.FEET);

        // Hexbound Scepter (mainhand caster weapon)
        else if (item == ModItems.HEXBOUND_SCEPTER.get()) {
            add(event, AttributeRegistry.SPELL_POWER, "scepter_power", 0.15, Operation.ADD_MULTIPLIED_BASE, EquipmentSlotGroup.MAINHAND);
            add(event, AttributeRegistry.MAX_MANA, "scepter_mana", 100, Operation.ADD_VALUE, EquipmentSlotGroup.MAINHAND);
        }
    }

    private static void add(ItemAttributeModifierEvent event, Holder<Attribute> attr, String name, double amount,
                            Operation op, EquipmentSlotGroup slot) {
        event.addModifier(attr, new AttributeModifier(id(name), amount, op), slot);
    }

    // ---------- full-set bonuses ----------
    private static final ResourceLocation PLATE_BONUS_DMG = id("set_ashen_plate_damage");
    private static final ResourceLocation PLATE_BONUS_KB = id("set_ashen_plate_kb");
    private static final ResourceLocation VOID_BONUS_POWER = id("set_voidweave_power");
    private static final ResourceLocation VOID_BONUS_MANA = id("set_voidweave_mana");

    private static final ResourceLocation EXO_BONUS_POWER = id("set_exo_power");
    private static final ResourceLocation EXO_BONUS_CDR = id("set_exo_cdr");
    private static final ResourceLocation EXO_BONUS_SPEED = id("set_exo_speed");
    private static final ResourceLocation AURIC_BONUS_LIGHTNING = id("set_auric_lightning");
    private static final ResourceLocation AURIC_BONUS_SPEED = id("set_auric_speed");

    /** Exo-Tech set bonus, part 2: the suit's dampeners halve fall damage. */
    @SubscribeEvent
    public static void onFall(net.neoforged.neoforge.event.entity.living.LivingFallEvent event) {
        if (event.getEntity() instanceof Player p && ExoSet.isWearing(p)) event.setDamageMultiplier(event.getDamageMultiplier() * 0.5F);
    }

    @SubscribeEvent
    public static void onEquipmentChange(LivingEquipmentChangeEvent event) {
        if (!(event.getEntity() instanceof Player player) || player.level().isClientSide()) return;
        if (event.getSlot().getType() != EquipmentSlot.Type.HUMANOID_ARMOR) return;

        boolean plate = hasSet(player, ModItems.ASHEN_PLATE_HELMET.get(), ModItems.ASHEN_PLATE_CHESTPLATE.get(),
                ModItems.ASHEN_PLATE_LEGGINGS.get(), ModItems.ASHEN_PLATE_BOOTS.get());
        boolean voidweave = hasSet(player, ModItems.VOIDWEAVE_HOOD.get(), ModItems.VOIDWEAVE_ROBE.get(),
                ModItems.VOIDWEAVE_TROUSERS.get(), ModItems.VOIDWEAVE_BOOTS.get());

        boolean auric = hasSet(player, ModItems.AURIC_TESLA_HELMET.get(), ModItems.AURIC_TESLA_CHESTPLATE.get(),
                ModItems.AURIC_TESLA_LEGGINGS.get(), ModItems.AURIC_TESLA_BOOTS.get());
        toggle(player, AttributeRegistry.LIGHTNING_SPELL_POWER, AURIC_BONUS_LIGHTNING, 0.20, Operation.ADD_MULTIPLIED_BASE, auric);
        toggle(player, Attributes.MOVEMENT_SPEED, AURIC_BONUS_SPEED, 0.08, Operation.ADD_MULTIPLIED_BASE, auric);

        boolean exo = ExoSet.isWearing(player);
        toggle(player, AttributeRegistry.SPELL_POWER, EXO_BONUS_POWER, 0.10, Operation.ADD_MULTIPLIED_BASE, exo);
        toggle(player, AttributeRegistry.COOLDOWN_REDUCTION, EXO_BONUS_CDR, 0.10, Operation.ADD_MULTIPLIED_BASE, exo);
        toggle(player, Attributes.MOVEMENT_SPEED, EXO_BONUS_SPEED, 0.10, Operation.ADD_MULTIPLIED_BASE, exo);

        toggle(player, Attributes.ATTACK_DAMAGE, PLATE_BONUS_DMG, 2.0, Operation.ADD_VALUE, plate);
        toggle(player, Attributes.KNOCKBACK_RESISTANCE, PLATE_BONUS_KB, 0.15, Operation.ADD_VALUE, plate);
        toggle(player, AttributeRegistry.SPELL_POWER, VOID_BONUS_POWER, 0.15, Operation.ADD_MULTIPLIED_BASE, voidweave);
        toggle(player, AttributeRegistry.MAX_MANA, VOID_BONUS_MANA, 100, Operation.ADD_VALUE, voidweave);
    }

    private static boolean hasSet(Player p, Item head, Item chest, Item legs, Item feet) {
        return p.getItemBySlot(EquipmentSlot.HEAD).is(head) && p.getItemBySlot(EquipmentSlot.CHEST).is(chest)
                && p.getItemBySlot(EquipmentSlot.LEGS).is(legs) && p.getItemBySlot(EquipmentSlot.FEET).is(feet);
    }

    private static void toggle(Player p, Holder<Attribute> attr, ResourceLocation id, double amount, Operation op, boolean on) {
        AttributeInstance inst = p.getAttribute(attr);
        if (inst == null) return;
        if (on) {
            if (inst.getModifier(id) == null) inst.addTransientModifier(new AttributeModifier(id, amount, op));
        } else {
            inst.removeModifier(id);
        }
    }

    private GearAttributeHandler() {}
}
