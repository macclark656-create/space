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
