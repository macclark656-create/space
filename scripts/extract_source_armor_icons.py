"""Reuse the reference JAR's actual inventory textures; no generated placeholder art."""
from pathlib import Path
from zipfile import ZipFile
import json

root = Path("src/main/resources/assets/ashenremnants")
slots = {
    "earthen_paladin": ["helmet", "chestplate", "leggings", "greaves"],
    "fearmonger": ["greathelm", "platemail", "legplates", "greaves"],
    "plaguebringer": ["visor", "frame", "leggings", "pistons"],
}
target_slots = ["helmet", "chestplate", "leggings", "boots"]
with ZipFile("roacw-1.2.4 (1).jar") as jar:
    for armor, names in slots.items():
        for source_slot, target_slot in zip(names, target_slots):
            source = f"{armor}_{source_slot}"
            target = f"{armor}_{target_slot}"
            texture = root / "textures" / "item" / f"{target}.png"
            texture.parent.mkdir(parents=True, exist_ok=True)
            texture.write_bytes(jar.read(f"assets/roacw/textures/item/{source}.png"))
            model = root / "models" / "item" / f"{target}.json"
            model.parent.mkdir(parents=True, exist_ok=True)
            model.write_text(json.dumps({"parent": "minecraft:item/generated", "textures": {"layer0": f"ashenremnants:item/{target}"}}, indent=2) + "\n", encoding="utf-8")
            print(f"{source} -> {target}")

# Restore the Arsenal T1 source art from the supplied archive, not the
# generated prototype. This runs before the build.
with ZipFile("roacw-1.2.4 (1).jar") as jar:
    for src, dest in {
        "assets/roacw/geo/item/armor/arsenal_t1_armor.geo.json": "geo/armor/arsenal_t1_armor.geo.json",
        "assets/roacw/textures/item/armor/arsenal_t1_armor.png": "textures/armor/arsenal_t1_armor.png",
        "assets/roacw/textures/item/armor/arsenal_t1_armor_glowmask.png": "textures/armor/arsenal_t1_armor_glowmask.png",
    }.items():
        out = root / dest
        out.parent.mkdir(parents=True, exist_ok=True)
        out.write_bytes(jar.read(src))
    lang = json.loads(jar.read("assets/roacw/lang/en_us.json"))
    names = {
        "earthen_paladin": ["helmet", "chestplate", "leggings", "greaves"],
        "fearmonger": ["greathelm", "platemail", "legplates", "greaves"],
        "plaguebringer": ["visor", "frame", "leggings", "pistons"],
    }
    path = root / "lang" / "en_us.json"
    translations = json.loads(path.read_text(encoding="utf-8"))
    for armor, source_slots in names.items():
        for source, target in zip(source_slots, target_slots):
            translations[f"item.ashenremnants.{armor}_{target}"] = lang[f"item.roacw.{armor}_{source}"]
    path.write_text(json.dumps(translations, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")

# Restore the original Arsenal inventory icons as well.
with ZipFile("roacw-1.2.4 (1).jar") as jar:
    for slot in ["visor", "cloak", "pants", "boots"]:
        dest = root / "textures" / "item" / f"arsenal_t1_{slot}.png"
        dest.parent.mkdir(parents=True, exist_ok=True)
        dest.write_bytes(jar.read(f"assets/roacw/textures/item/arsenal_{slot}.png"))
