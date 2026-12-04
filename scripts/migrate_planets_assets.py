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

        # Asteroids Blocks, Items, Armor, Vehicles & Entities
        "block.galacticraftplanets.asteroid_rock_0": legacy_or("tile.asteroids_block.asteroid_rock_0.name", "Asteroid Rock"),
        "block.galacticraftplanets.asteroid_rock_1": legacy_or("tile.asteroids_block.asteroid_rock_1.name", "Asteroid Rock"),
        "block.galacticraftplanets.asteroid_rock_2": legacy_or("tile.asteroids_block.asteroid_rock_2.name", "Asteroid Rock"),
        "block.galacticraftplanets.ore_aluminum_asteroids": legacy_or("tile.asteroids_block.ore_aluminum.name", "Asteroid Aluminum Ore"),
        "block.galacticraftplanets.ore_ilmenite": legacy_or("tile.asteroids_block.ore_ilmenite.name", "Ilmenite Ore"),
        "block.galacticraftplanets.ore_iron_asteroids": legacy_or("tile.asteroids_block.ore_iron.name", "Asteroid Iron Ore"),
        "block.galacticraftplanets.block_titanium": legacy_or("tile.asteroids_block.titanium_block.name", "Block of Titanium"),
        "block.galacticraftplanets.dense_ice": legacy_or("tile.dense_ice.name", "Dense Ice"),
        "block.galacticraftplanets.walkway": legacy_or("tile.walkway.name", "Walkway"),
        "block.galacticraftplanets.beam_reflector": legacy_or("tile.beam_reflector.name", "Energy Beam Reflector"),
        "block.galacticraftplanets.beam_receiver": legacy_or("tile.beam_receiver.name", "Energy Beam Receiver"),
        "block.galacticraftplanets.short_range_telepad": legacy_or("tile.telepad_short.name", "Short-Range Telepad"),
        "block.galacticraftplanets.miner_base": legacy_or("tile.miner_base.name", "Astro Miner Base"),
        "item.galacticraftplanets.titanium_ingot": legacy_or("item.ingot_titanium.name", "Titanium Ingot"),
        "item.galacticraftplanets.shard_iron": legacy_or("item.shard_iron.name", "Iron Shard"),
        "item.galacticraftplanets.shard_titanium": legacy_or("item.shard_titanium.name", "Titanium Shard"),
        "item.galacticraftplanets.dust_titanium": legacy_or("item.dust_titanium.name", "Titanium Dust"),
        "item.galacticraftplanets.compressed_titanium": legacy_or("item.compressed_titanium.name", "Compressed Titanium"),
        "item.galacticraftplanets.heavy_plating_t3": legacy_or("item.reinforced_plate_t3.name", "Heavy-Duty Plate (Tier 3)"),
        "item.galacticraftplanets.heavy_nose_cone": legacy_or("item.heavy_nose_cone.name", "Heavy Nose Cone"),
        "item.galacticraftplanets.orion_drive": legacy_or("item.orion_drive.name", "Orion Drive"),
        "item.galacticraftplanets.beam_core": legacy_or("item.beam_core.name", "Beam Core"),
        "item.galacticraftplanets.atmospheric_valve": legacy_or("item.atmospheric_valve.name", "Atmospheric Valve"),
        "item.galacticraftplanets.thermal_cloth": legacy_or("item.thermal_cloth.name", "Thermal Cloth"),
        "item.galacticraftplanets.canister_lox": legacy_or("item.canister_lox_full.name", "Liquid Oxygen Canister"),
        "item.galacticraftplanets.canister_ln2": legacy_or("item.canister_ln2_full.name", "Liquid Nitrogen Canister"),
        "item.galacticraftplanets.methane_canister": legacy_or("item.methane_canister_full.name", "Methane Canister"),
        "item.galacticraftplanets.strange_seed": legacy_or("item.strange_seed.name", "Strange Seed"),
        "item.galacticraftplanets.thermal_helmet": legacy_or("item.thermal_helm.name", "Thermal Padding Helm"),
        "item.galacticraftplanets.thermal_chestplate": legacy_or("item.thermal_chestplate.name", "Thermal Padding Chestpiece"),
        "item.galacticraftplanets.thermal_leggings": legacy_or("item.thermal_leggings.name", "Thermal Padding Leggings"),
        "item.galacticraftplanets.thermal_boots": legacy_or("item.thermal_boots.name", "Thermal Padding Boots"),
        "item.galacticraftplanets.titanium_pickaxe": legacy_or("item.titanium_pickaxe.name", "Titanium Pickaxe"),
        "item.galacticraftplanets.titanium_axe": legacy_or("item.titanium_axe.name", "Titanium Axe"),
        "item.galacticraftplanets.titanium_shovel": legacy_or("item.titanium_shovel.name", "Titanium Shovel"),
        "item.galacticraftplanets.titanium_hoe": legacy_or("item.titanium_hoe.name", "Titanium Hoe"),
        "item.galacticraftplanets.titanium_sword": legacy_or("item.titanium_sword.name", "Titanium Sword"),
        "item.galacticraftplanets.titanium_helmet": legacy_or("item.titanium_helmet.name", "Titanium Helmet"),
        "item.galacticraftplanets.titanium_chestplate": legacy_or("item.titanium_chestplate.name", "Titanium Chestplate"),
        "item.galacticraftplanets.titanium_leggings": legacy_or("item.titanium_leggings.name", "Titanium Leggings"),
        "item.galacticraftplanets.titanium_boots": legacy_or("item.titanium_boots.name", "Titanium Boots"),
        "item.galacticraftplanets.rocket_t3": legacy_or("item.tier3_rocket.name", "Tier 3 Rocket"),
        "item.galacticraftplanets.astro_miner": legacy_or("item.astro_miner.name", "Astro Miner"),
        "item.galacticraftplanets.grapple_hook": legacy_or("item.grapple.name", "Grapple Hook"),
        "entity.galacticraftplanets.rocket_t3": "Tier 3 Rocket",
        "entity.galacticraftplanets.astro_miner": "Astro Miner",
        "entity.galacticraftplanets.grapple_hook": "Grapple Hook",

        # Venus Blocks, Items, Thermal T2 Armor, Machines & Entities
        "block.galacticraftplanets.venus_rock_0": legacy_or("tile.venus_block.venus_rock_0.name", "Soft Venus Rock"),
        "block.galacticraftplanets.venus_rock_1": legacy_or("tile.venus_block.venus_rock_1.name", "Hard Venus Rock"),
        "block.galacticraftplanets.venus_rock_2": legacy_or("tile.venus_block.venus_rock_2.name", "Volcanic Rock"),
        "block.galacticraftplanets.venus_rock_3": legacy_or("tile.venus_block.venus_rock_3.name", "Pumice"),
        "block.galacticraftplanets.venus_rock_scorched": legacy_or("tile.venus_rock_scorched.name", "Scorched Venus Rock"),
        "block.galacticraftplanets.dungeon_brick_venus_1": legacy_or("tile.venus_block.venus_dungeon_brick.name", "Venus Dungeon Brick"),
        "block.galacticraftplanets.dungeon_brick_venus_2": "Cracked Venus Dungeon Brick",
        "block.galacticraftplanets.ore_aluminum_venus": legacy_or("tile.venus_block.venus_ore_aluminum.name", "Venus Aluminum Ore"),
        "block.galacticraftplanets.ore_copper_venus": legacy_or("tile.venus_block.venus_ore_copper.name", "Venus Copper Ore"),
        "block.galacticraftplanets.ore_galena": legacy_or("tile.venus_block.venus_ore_galena.name", "Galena Ore"),
        "block.galacticraftplanets.ore_quartz_venus": legacy_or("tile.venus_block.venus_ore_quartz.name", "Venus Quartz Ore"),
        "block.galacticraftplanets.ore_silicon_venus": legacy_or("tile.venus_block.venus_ore_silicon.name", "Venus Silicon Ore"),
        "block.galacticraftplanets.ore_tin_venus": legacy_or("tile.venus_block.venus_ore_tin.name", "Venus Tin Ore"),
        "block.galacticraftplanets.ore_solar": legacy_or("tile.venus_block.venus_ore_solar.name", "Solar Ore"),
        "block.galacticraftplanets.block_lead": legacy_or("tile.venus_block.lead_block.name", "Block of Lead"),
        "block.galacticraftplanets.spout": legacy_or("tile.spout.name", "Sulfuric Vent Spout"),
        "block.galacticraftplanets.web_torch": legacy_or("tile.web_torch.name", "Web Torch"),
        "block.galacticraftplanets.crashed_probe": legacy_or("tile.crashed_probe.name", "Crashed Probe"),
        "block.galacticraftplanets.geothermal_generator": legacy_or("tile.geothermal_generator.name", "Geothermal Generator"),
        "block.galacticraftplanets.solar_array_module": legacy_or("tile.solar_array_module.name", "Solar Array Module"),
        "block.galacticraftplanets.solar_array_controller": legacy_or("tile.solar_array_controller.name", "Solar Array Controller"),
        "block.galacticraftplanets.laser_turret": legacy_or("tile.laser_turret.name", "Laser Turret"),
        "block.galacticraftplanets.treasure_chest_t3": legacy_or("tile.treasure_t3.name", "Tier 3 Treasure Chest"),
        "block.galacticraftplanets.venus_dungeon_spawner": "Venus Dungeon Boss Spawner",
        "block.galacticraftplanets.sulphuric_acid": legacy_or("tile.sulphuric_acid.name", "Sulphuric Acid"),
        "item.galacticraftplanets.shield_controller": legacy_or("item.shield_controller.name", "Shield Controller"),
        "item.galacticraftplanets.ingot_lead": legacy_or("item.ingot_lead.name", "Lead Ingot"),
        "item.galacticraftplanets.radioisotope_core": legacy_or("item.radioisotope_core.name", "Radioisotope Core"),
        "item.galacticraftplanets.thermal_fabric": legacy_or("item.thermal_fabric.name", "Thermal Fabric"),
        "item.galacticraftplanets.solar_dust": legacy_or("item.solar_dust.name", "Solar Dust"),
        "item.galacticraftplanets.thin_solar_wafer": legacy_or("item.thin_solar_wafer.name", "Thin Solar Wafer"),
        "item.galacticraftplanets.solar_module_2": legacy_or("item.solar_module_2.name", "Solar Array Panel"),
        "item.galacticraftplanets.thermal_cloth_t2": "Tier 2 Thermal Cloth",
        "item.galacticraftplanets.atomic_battery": legacy_or("item.atomic_battery.name", "Atomic Battery"),
        "item.galacticraftplanets.volcanic_pickaxe": legacy_or("item.volcanic_pickaxe.name", "Volcanic Pickaxe"),
        "item.galacticraftplanets.dungeon_key_t3": legacy_or("item.key.t3.name", "Tier 3 Dungeon Key"),
        "item.galacticraftplanets.bucket_sulphuric_acid": legacy_or("item.bucket_sulphuric_acid.name", "Sulphuric Acid Bucket"),
        "item.galacticraftplanets.thermal_helmet_t2": legacy_or("item.thermal_helm_t2.name", "Thermal Padding T2 Helm"),
        "item.galacticraftplanets.thermal_chestplate_t2": legacy_or("item.thermal_chestplate_t2.name", "Thermal Padding T2 Chestpiece"),
        "item.galacticraftplanets.thermal_leggings_t2": legacy_or("item.thermal_leggings_t2.name", "Thermal Padding T2 Leggings"),
        "item.galacticraftplanets.thermal_boots_t2": legacy_or("item.thermal_boots_t2.name", "Thermal Padding T2 Boots"),
        "item.galacticraftplanets.juicer_spawn_egg": "Juicer Spawn Egg",
        "item.galacticraftplanets.spider_queen_spawn_egg": "Spider Queen Spawn Egg",
        "entity.galacticraftplanets.juicer": legacy_or("entity.juicer.name", "Juicer"),
        "entity.galacticraftplanets.spider_queen": legacy_or("entity.spider_queen.name", "Spider Queen"),
        "entity.galacticraftplanets.entry_pod_venus": "Venus Entry Pod",
    })

    with open(en_us_path, "w", encoding="utf-8") as out:
        json.dump(en_us_121, out, ensure_ascii=False, indent=2)

    print(
        f"Migrated Planets: {block_tex_count} block textures/meta, "
        f"{item_tex_count} item textures/meta, {obj_count} obj/mtl models, {lang_count} lang files"
    )


if __name__ == "__main__":
    main()
