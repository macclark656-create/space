#!/usr/bin/env python3
"""Generates the original Exo-Tech placeholder-quality textures (items, armor layers, spell icon).
Usage: python3 scripts/gen_exo_textures.py   (needs Pillow)"""
from PIL import Image, ImageDraw
import random, os

ROOT = os.path.join(os.path.dirname(__file__), "..", "src", "main", "resources", "assets", "ashenremnants", "textures")
STEEL = [(38, 44, 58, 255), (58, 68, 88, 255), (84, 98, 122, 255), (122, 138, 160, 255)]
TEAL = (40, 235, 215, 255); TEAL_D = (14, 120, 118, 255); DARK = (16, 18, 26, 255)

def save(img, *path):
    p = os.path.join(ROOT, *path); os.makedirs(os.path.dirname(p), exist_ok=True); img.save(p)

def new(w=16, h=16): return Image.new("RGBA", (w, h), (0, 0, 0, 0))

def ingot():
    im = new(); d = ImageDraw.Draw(im)
    d.polygon([(2, 10), (5, 5), (14, 5), (11, 10)], fill=STEEL[2], outline=DARK)
    d.polygon([(2, 10), (11, 10), (11, 12), (2, 12)], fill=STEEL[1], outline=DARK)
    d.line([(6, 7), (11, 7)], fill=TEAL); return im

def plating():
    im = new(); d = ImageDraw.Draw(im)
    d.rectangle([2, 3, 13, 12], fill=STEEL[2], outline=DARK); d.rectangle([2, 3, 13, 4], fill=STEEL[3])
    for x, y in ((4, 6), (11, 6), (4, 10), (11, 10)): d.point((x, y), fill=DARK)
    d.line([(6, 8), (9, 8)], fill=TEAL); return im

def circuit(done=True):
    im = new(); d = ImageDraw.Draw(im)
    d.rectangle([2, 2, 13, 13], fill=(18, 70, 66, 255) if done else (40, 48, 52, 255), outline=DARK)
    c = TEAL if done else TEAL_D
    d.line([(4, 5), (8, 5), (8, 9), (12, 9)], fill=c); d.line([(4, 11), (7, 11)], fill=c); d.line([(10, 4), (10, 7)], fill=c)
    for p in ((4, 5), (12, 9), (7, 11), (10, 4)): d.point(p, fill=(220, 255, 250, 255))
    if not done: d.rectangle([6, 6, 9, 8], fill=STEEL[1])
    return im

def piece(kind):
    im = new(); d = ImageDraw.Draw(im)
    if kind == "helmet":
        d.rectangle([3, 3, 12, 11], fill=STEEL[2], outline=DARK); d.rectangle([3, 3, 12, 4], fill=STEEL[3])
        d.rectangle([5, 7, 10, 8], fill=TEAL); d.rectangle([3, 9, 4, 12], fill=STEEL[1]); d.rectangle([11, 9, 12, 12], fill=STEEL[1])
    elif kind == "chestplate":
        d.polygon([(2, 3), (13, 3), (14, 8), (12, 13), (3, 13), (1, 8)], fill=STEEL[2], outline=DARK)
        d.rectangle([2, 3, 13, 4], fill=STEEL[3]); d.rectangle([7, 6, 8, 10], fill=TEAL); d.rectangle([5, 8, 10, 9], fill=TEAL_D)
    elif kind == "leggings":
        d.rectangle([3, 2, 12, 6], fill=STEEL[2], outline=DARK); d.rectangle([3, 7, 6, 14], fill=STEEL[2], outline=DARK)
        d.rectangle([9, 7, 12, 14], fill=STEEL[2], outline=DARK); d.line([(4, 4), (11, 4)], fill=TEAL)
    else:
        d.rectangle([2, 8, 6, 13], fill=STEEL[2], outline=DARK); d.rectangle([9, 8, 13, 13], fill=STEEL[2], outline=DARK)
        d.rectangle([2, 12, 6, 13], fill=STEEL[1]); d.rectangle([9, 12, 13, 13], fill=STEEL[1]); d.point((4, 10), fill=TEAL); d.point((11, 10), fill=TEAL)
    return im

def spell_icon():
    im = Image.new("RGBA", (16, 16), (10, 14, 24, 255)); d = ImageDraw.Draw(im)
    d.ellipse([1, 1, 14, 14], outline=TEAL_D); d.ellipse([3, 3, 12, 12], outline=TEAL)
    d.polygon([(9, 2), (5, 8), (8, 8), (6, 14), (11, 7), (8, 7)], fill=(235, 255, 252, 255), outline=TEAL)
    return im

def armor_layer(legs):
    rnd = random.Random(7 if legs else 3)
    im = Image.new("RGBA", (64, 32), (0, 0, 0, 0)); px = im.load()
    for y in range(32):
        for x in range(64):
            base = STEEL[1] if (x // 4 + y // 4) % 2 else STEEL[2]
            if rnd.random() < 0.08: base = STEEL[3]
            px[x, y] = base
    d = ImageDraw.Draw(im)
    for x in range(0, 64, 8): d.line([(x, 0), (x, 31)], fill=DARK)           # panel seams
    for y in (8, 16, 24): d.line([(0, y), (63, y)], fill=DARK)
    for x in range(2, 64, 8): d.line([(x, 10), (x, 14)], fill=TEAL)           # glow conduits
    d.line([(0, 20), (63, 20)], fill=TEAL_D)
    return im

if __name__ == "__main__":
    save(ingot(), "item", "exo_alloy_ingot.png"); save(plating(), "item", "exo_plating.png")
    save(circuit(True), "item", "exo_circuit.png"); save(circuit(False), "item", "incomplete_exo_circuit.png")
    for k in ("helmet", "chestplate", "leggings", "boots"): save(piece(k), "item", f"exo_tech_{k}.png")
    save(spell_icon(), "gui", "spell_icons", "exo_discharge.png")
    save(armor_layer(False), "models", "armor", "exo_tech_layer_1.png"); save(armor_layer(True), "models", "armor", "exo_tech_layer_2.png")
    print("exo textures written")
