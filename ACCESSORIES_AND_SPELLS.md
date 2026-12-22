# Accessories and spell integration

Requested scope: all reference accessories should function as intended, and spells must integrate with Iron's Spells 'n Spellbooks while respecting its restrictions.

## Reference inventory
The supplied roacw-1.2.4.jar contains Curios slot definitions and tags under data/curios and data/roacw/curios, including back, belt, hands, necklace, sheath and spellbook tags. The spellbook tag lists nightmare_tome, auric_codex and earthen_paladin_oath. These are reference identifiers, not proof of implemented items. Check all item registrations, behavior, dependencies and mappings against the reference before porting.

## Acceptance criteria
- Inventory every reference accessory and spell, including intended effects and source evidence. Do not infer behavior from names alone.
- Implement compatible Curios slots, item tags, equip/unequip effects and tooltips. Verify effects do not persist or stack incorrectly.
- Use the target version of Iron's Spells APIs and its supported spell registration and spellbook mechanisms. Respect spell eligibility, mana costs, cooldowns, cast conditions, school restrictions, and server-side validation as applicable.
- Verify spell acquisition and casting through supported spellbooks, and compatibility with multiplayer and resource reloads.
- Test accessory effects and spell behavior in game; distinguish implemented, compiled, and verified status. Do not mark missing behavior complete.
- Preserve the existing approved project scope and document missing source evidence or API limitations.
