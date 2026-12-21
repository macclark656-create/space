# Armor localization scope cleanup — 2026-12-21

- Removed the four Ashen Plate item-name keys and four Voidweave item-name keys from both `assets/ashenremnants/lang/en_us.json` and `src/main/resources/assets/ashenremnants/lang/en_us.json`.
- These sets are excluded from the active lineup because the uploaded RoACW 1.2.4 reference JAR contains no matching armor resources. Their item registrations, models, textures, layer textures, and recipes had already been removed; this closes the leftover localization gap.
- Confirmed GitHub code search returns no remaining `ashen_plate` or `voidweave` identifiers.
- Commits: `e4f2730a96ad26238a2da75da7c7ffb148ae0259`, `1565117a82588317bf4460c857f2e74bccf132eb`.
- No runtime Java or gameplay behavior changed. CI remains queued; no build or in-game validation is claimed.
