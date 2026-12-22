package com.ashenremnants.item;

import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.api.spells.IPresetSpellContainer;
import io.redspace.ironsspellbooks.api.spells.ISpellContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;

/** Source JAR: Singularity has a preset level-five Black Hole spell. */
public class SingularityItem extends SourceWeaponItem implements IPresetSpellContainer {
    public SingularityItem(Tier tier, Properties properties) {
        super(tier, properties, "singularity");
    }

    @Override
    public void initializeSpellContainer(ItemStack stack) {
        if (stack == null || ISpellContainer.isSpellContainer(stack)) return;
        var container = ISpellContainer.create(1, true, false).mutableCopy();
        container.addSpell(SpellRegistry.BLACK_HOLE_SPELL.get(), 5, true);
        ISpellContainer.set(stack, container.toImmutable());
    }
}
