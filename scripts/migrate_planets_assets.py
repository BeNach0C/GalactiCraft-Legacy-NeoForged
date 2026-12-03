#!/usr/bin/env python3
"""Migrate Galacticraft Legacy (1.12.2) Planets assets to NeoForge 1.21.1 layout."""

import json
import os
import shutil

SOURCE_BASE = "../Legacy Source/src/main/resources/assets/galacticraftplanets"
DEST_BASE = "src/main/resources/assets/galacticraftplanets"


def copy_tree_clean(src: str, dst: str) -> int:
    count = 0
    if not os.path.exists(src):
        return 0
    for root, _, files in os.walk(src):
        rel = os.path.relpath(root, src)
        target_dir = dst if rel == "." else os.path.join(dst, rel)
        os.makedirs(target_dir, exist_ok=True)
        for filename in files:
            shutil.copy2(os.path.join(root, filename), os.path.join(target_dir, filename))
            count += 1
    return count


def parse_lang(path: str) -> dict[str, str]:
    entries: dict[str, str] = {}
    with open(path, "r", encoding="utf-8") as handle:
        for raw_line in handle:
            line = raw_line.strip()
            if not line or line.startswith("#") or line.startswith("//"):
                continue
            if "=" in line:
                key, value = line.split("=", 1)
                entries[key.strip()] = value.strip()
    return entries


def main() -> None:
    os.makedirs(DEST_BASE, exist_ok=True)

    block_tex_count = copy_tree_clean(
        os.path.join(SOURCE_BASE, "textures", "blocks"),
        os.path.join(DEST_BASE, "textures", "block"),
    )
    item_tex_count = copy_tree_clean(
        os.path.join(SOURCE_BASE, "textures", "items"),
        os.path.join(DEST_BASE, "textures", "item"),
    )

    for folder in ("gui", "misc", "model"):
        copy_tree_clean(os.path.join(SOURCE_BASE, "textures", folder), os.path.join(DEST_BASE, "textures", folder))

    # Copy Legacy armor textures to 1.21.1 ArmorMaterial.Layer default paths
    armor_src = os.path.join(SOURCE_BASE, "textures", "model", "armor")
    armor_dst = os.path.join(DEST_BASE, "textures", "models", "armor")
    os.makedirs(armor_dst, exist_ok=True)
    for name in ("desh", "titanium"):
        layer1 = os.path.join(armor_src, f"{name}_2.png")
        layer2 = os.path.join(armor_src, f"{name}_3.png")
        if os.path.isfile(layer1):
            shutil.copy2(layer1, os.path.join(armor_dst, f"{name}_layer_1.png"))
        if os.path.isfile(layer2):
            shutil.copy2(layer2, os.path.join(armor_dst, f"{name}_layer_2.png"))

    # Copy only .obj and .mtl files from models/
    models_src = os.path.join(SOURCE_BASE, "models")
    models_dst = os.path.join(DEST_BASE, "models")
    obj_count = 0
    for root, _, files in os.walk(models_src):
        rel = os.path.relpath(root, models_src)
        for filename in files:
            if filename.endswith((".obj", ".mtl")):
                target_dir = models_dst if rel == "." else os.path.join(models_dst, rel)
                os.makedirs(target_dir, exist_ok=True)
                shutil.copy2(os.path.join(root, filename), os.path.join(target_dir, filename))
                obj_count += 1

    # Convert all .lang files -> .json
    lang_src_dir = os.path.join(SOURCE_BASE, "lang")
    lang_dst_dir = os.path.join(DEST_BASE, "lang")
    os.makedirs(lang_dst_dir, exist_ok=True)

    en_us_legacy: dict[str, str] = {}
    lang_count = 0
    for fname in sorted(os.listdir(lang_src_dir)):
        if not fname.endswith(".lang"):
            continue
        parsed = parse_lang(os.path.join(lang_src_dir, fname))
        lang_code = fname[:-5].lower()
        if lang_code == "en_us":
            en_us_legacy = parsed
        with open(os.path.join(lang_dst_dir, f"{lang_code}.json"), "w", encoding="utf-8") as out:
            json.dump(parsed, out, ensure_ascii=False, indent=2)
        lang_count += 1

    en_us_path = os.path.join(lang_dst_dir, "en_us.json")
    en_us_121 = dict(en_us_legacy)

    def legacy_or(key: str, fallback: str) -> str:
        return en_us_legacy.get(key, fallback)

    en_us_121.update({
        "itemGroup.galacticraftplanets": "Galacticraft Planets",

        # Mars Terrain, Ores & Building Blocks
        "block.galacticraftplanets.mars_surface_rock": legacy_or("tile.mars.5.name", "Surface Martian Rock"),
        "block.galacticraftplanets.mars_subsurface_rock": legacy_or("tile.mars.6.name", "Sub-Surface Martian Rock"),
        "block.galacticraftplanets.mars_stone": legacy_or("tile.mars.9.name", "Martian Stone"),
        "block.galacticraftplanets.mars_cobblestone": legacy_or("tile.mars.4.name", "Mars Cobblestone"),
        "block.galacticraftplanets.mars_dungeon_brick": legacy_or("tile.mars.7.name", "Mars Dungeon Brick"),
        "block.galacticraftplanets.ore_copper_mars": legacy_or("tile.mars.0.name", "Martian Copper Ore"),
        "block.galacticraftplanets.ore_tin_mars": legacy_or("tile.mars.1.name", "Martian Tin Ore"),
        "block.galacticraftplanets.ore_desh_mars": legacy_or("tile.mars.2.name", "Desh Ore"),
        "block.galacticraftplanets.ore_iron_mars": legacy_or("tile.mars.3.name", "Martian Iron Ore"),
        "block.galacticraftplanets.block_desh": legacy_or("tile.mars.8.name", "Block of Desh"),
        "block.galacticraftplanets.mars_cobblestone_stairs": legacy_or("tile.mars_stairs_cobblestone.name", "Mars Cobblestone Stairs"),
        "block.galacticraftplanets.mars_brick_stairs": legacy_or("tile.mars_stairs_brick.name", "Mars Dungeon Brick Stairs"),
        "block.galacticraftplanets.cavernous_vine": legacy_or("tile.cavern_vines.name", "Cavernous Vines"),
        "block.galacticraftplanets.creeper_egg": legacy_or("tile.creeper_egg.name", "Slimeling Egg"),
        "block.galacticraftplanets.treasure_chest_t2": legacy_or("tile.treasure_t2.name", "Tier 2 Treasure Chest"),
        "block.galacticraftplanets.mars_dungeon_spawner": "Mars Dungeon Boss Spawner",
        "block.galacticraftplanets.terraformer": legacy_or("tile.mars_machine.0.name", "Terraformer"),
        "block.galacticraftplanets.cryogenic_chamber": legacy_or("tile.mars_machine.4.name", "Cryogenic Chamber"),
        "block.galacticraftplanets.launch_controller": legacy_or("tile.mars_machine.8.name", "Launch Controller"),
        "block.galacticraftplanets.gas_liquefier": legacy_or("tile.mars_machine_t2.0.name", "Gas Liquefier"),
        "block.galacticraftplanets.methane_synthesizer": legacy_or("tile.mars_machine_t2.4.name", "Methane Gas Synthesizer"),
        "block.galacticraftplanets.water_electrolyzer": legacy_or("tile.mars_machine_t2.8.name", "Water Electrolyzer"),
        "block.galacticraftplanets.sludge": legacy_or("tile.sludge.name", "Bacterial Sludge"),

        # Mars Items, Tools, Armor, Vehicles & Spawn Eggs
        "item.galacticraftplanets.desh_raw": legacy_or("item.null.raw_desh.name", "Raw Desh"),
        "item.galacticraftplanets.desh_ingot": legacy_or("item.null.ingot_desh.name", "Desh Ingot"),
        "item.galacticraftplanets.desh_stick": legacy_or("item.null.desh_stick.name", "Desh Stick"),
        "item.galacticraftplanets.compressed_desh": legacy_or("item.null.compressed_desh.name", "Compressed Desh"),
        "item.galacticraftplanets.heavy_plating_t2": legacy_or("item.null.reinforced_plate_t2.name", "Heavy-Duty Plate (Tier 2)"),
        "item.galacticraftplanets.carbon_fragments": legacy_or("item.carbon_fragments.name", "Carbon Fragments"),
        "item.galacticraftplanets.rocket_fins_t2": "Heavy Rocket Fins",
        "item.galacticraftplanets.dungeon_key_t2": legacy_or("item.key.t2.name", "Tier 2 Dungeon Key"),
        "item.galacticraftplanets.schematic_rocket_t3": legacy_or("item.schematic.rocket_t3.name", "NASA Workbench Schematic (Tier 3 Rocket)"),
        "item.galacticraftplanets.schematic_rocket_cargo": legacy_or("item.schematic.cargo_rocket.name", "NASA Workbench Schematic (Cargo Rocket)"),
        "item.galacticraftplanets.schematic_astro_miner": legacy_or("item.schematic.astro_miner.name", "NASA Workbench Schematic (Astro Miner)"),
        "item.galacticraftplanets.slimeling_cargo_bag": legacy_or("item.null.slimeling_cargo.name", "Slimeling Cargo Bag"),
        "item.galacticraftplanets.bucket_sludge": legacy_or("item.bucket_sludge.name", "Bacterial Sludge Bucket"),
        "item.galacticraftplanets.bucket_methane": "Liquid Methane Bucket",
        "item.galacticraftplanets.desh_pickaxe": legacy_or("item.desh_pick.name", "Desh Pickaxe"),
        "item.galacticraftplanets.desh_axe": legacy_or("item.desh_axe.name", "Desh Axe"),
        "item.galacticraftplanets.desh_shovel": legacy_or("item.desh_spade.name", "Desh Shovel"),
        "item.galacticraftplanets.desh_hoe": legacy_or("item.desh_hoe.name", "Desh Hoe"),
        "item.galacticraftplanets.desh_sword": legacy_or("item.desh_sword.name", "Desh Sword"),
        "item.galacticraftplanets.desh_helmet": legacy_or("item.desh_helmet.name", "Desh Helmet"),
        "item.galacticraftplanets.desh_chestplate": legacy_or("item.desh_chestplate.name", "Desh Chestplate"),
        "item.galacticraftplanets.desh_leggings": legacy_or("item.desh_leggings.name", "Desh Leggings"),
        "item.galacticraftplanets.desh_boots": legacy_or("item.desh_boots.name", "Desh Boots"),
        "item.galacticraftplanets.rocket_t2": legacy_or("item.spaceship_tier2.t2_rocket.name", "Tier 2 Rocket"),
        "item.galacticraftplanets.cargo_rocket": legacy_or("item.spaceship_tier2.cargo_rocket.name", "Automatic Cargo Rocket"),
        "item.galacticraftplanets.sludgeling_spawn_egg": "Sludgeling Spawn Egg",
        "item.galacticraftplanets.slimeling_spawn_egg": "Slimeling Spawn Egg",
        "item.galacticraftplanets.creeper_boss_spawn_egg": "Evolved Creeper Boss Spawn Egg",

        # Mars Entities
        "entity.galacticraftplanets.rocket_t2": "Tier 2 Rocket",
        "entity.galacticraftplanets.cargo_rocket": "Cargo Rocket",
        "entity.galacticraftplanets.sludgeling": legacy_or("entity.sludgeling.name", "Sludgeling"),
        "entity.galacticraftplanets.slimeling": legacy_or("entity.slimeling.name", "Slimeling"),
        "entity.galacticraftplanets.creeper_boss": legacy_or("entity.creeper_boss.name", "Evolved Creeper Boss"),
    })

    with open(en_us_path, "w", encoding="utf-8") as out:
        json.dump(en_us_121, out, ensure_ascii=False, indent=2)

    print(
        f"Migrated Planets: {block_tex_count} block textures/meta, "
        f"{item_tex_count} item textures/meta, {obj_count} obj/mtl models, {lang_count} lang files"
    )


if __name__ == "__main__":
    main()
