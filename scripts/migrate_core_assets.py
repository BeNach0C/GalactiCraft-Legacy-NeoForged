#!/usr/bin/env python3
"""Migrate Galacticraft Legacy (1.12.2) Core assets to NeoForge 1.21.1 layout."""

import json
import os
import shutil

SOURCE_BASE = "../Legacy Source/src/main/resources/assets/galacticraftcore"
DEST_BASE = "src/main/resources/assets/galacticraftcore"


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

    copy_tree_clean(os.path.join(SOURCE_BASE, "sounds"), os.path.join(DEST_BASE, "sounds"))

    # Copy Legacy steel armor textures to 1.21.1 ArmorMaterial.Layer default paths
    armor_src = os.path.join(SOURCE_BASE, "textures", "model", "armor")
    armor_dst = os.path.join(DEST_BASE, "textures", "models", "armor")
    os.makedirs(armor_dst, exist_ok=True)
    if os.path.isfile(os.path.join(armor_src, "steel_2.png")):
        shutil.copy2(os.path.join(armor_src, "steel_2.png"), os.path.join(armor_dst, "steel_layer_1.png"))
    if os.path.isfile(os.path.join(armor_src, "steel_3.png")):
        shutil.copy2(os.path.join(armor_src, "steel_3.png"), os.path.join(armor_dst, "steel_layer_2.png"))

    sounds_json = os.path.join(SOURCE_BASE, "sounds.json")
    if os.path.isfile(sounds_json):
        shutil.copy2(sounds_json, os.path.join(DEST_BASE, "sounds.json"))

    # Copy only .obj and .mtl files from models/ (block/item JSON models are generated via datagen)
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

    # Copy bespoke 3D item JSON models (updating 1.12 blocks/ -> 1.21 block/)
    item_models_dst = os.path.join(models_dst, "item")
    os.makedirs(item_models_dst, exist_ok=True)
    for model_name in ("meteor_chunk.json", "meteor_chunk_hot.json"):
        src_model = os.path.join(models_src, "item", model_name)
        if os.path.isfile(src_model):
            with open(src_model, "r", encoding="utf-8") as mf:
                content = mf.read().replace("galacticraftcore:blocks/", "galacticraftcore:block/")
            with open(os.path.join(item_models_dst, model_name), "w", encoding="utf-8") as mf:
                mf.write(content)

    # Convert all 25 .lang files -> .json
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

    # Augment en_us.json with clean 1.21.1 block/item/fluid/tab keys sourced from en_us.lang
    en_us_path = os.path.join(lang_dst_dir, "en_us.json")
    en_us_121 = dict(en_us_legacy)

    def legacy_or(key: str, fallback: str) -> str:
        return en_us_legacy.get(key, fallback)

    en_us_121.update({
        "itemGroup.galacticraftcore.blocks": "Galacticraft Blocks",
        "itemGroup.galacticraftcore.items": "Galacticraft Items",
        "fluid_type.galacticraftcore.oil": legacy_or("tile.oil.name", "Crude Oil"),
        "fluid_type.galacticraftcore.fuel": legacy_or("tile.fuel.name", "Fuel"),
        "fluid_type.galacticraftcore.oxygen_gas": "Oxygen Gas",
        "fluid_type.galacticraftcore.hydrogen_gas": "Hydrogen Gas",

        # Phase 1 Blocks
        "block.galacticraftcore.deco_block_0": legacy_or("tile.basic_block_core.deco_block_0.name", "Tin Decoration Block"),
        "block.galacticraftcore.deco_block_1": legacy_or("tile.basic_block_core.deco_block_1.name", "Tin Wall Block"),
        "block.galacticraftcore.ore_copper_gc": legacy_or("tile.basic_block_core.ore_copper_gc.name", "Copper Ore"),
        "block.galacticraftcore.ore_tin_gc": legacy_or("tile.basic_block_core.ore_tin_gc.name", "Tin Ore"),
        "block.galacticraftcore.ore_aluminum_gc": legacy_or("tile.basic_block_core.ore_aluminum_gc.name", "Aluminum Ore"),
        "block.galacticraftcore.ore_silicon": legacy_or("tile.basic_block_core.ore_silicon.name", "Silicon Ore"),
        "block.galacticraftcore.block_copper_gc": legacy_or("tile.basic_block_core.block_copper_gc.name", "Copper Block"),
        "block.galacticraftcore.block_tin_gc": legacy_or("tile.basic_block_core.block_tin_gc.name", "Block of Tin"),
        "block.galacticraftcore.block_aluminum_gc": legacy_or("tile.basic_block_core.block_aluminum_gc.name", "Aluminum Block"),
        "block.galacticraftcore.block_meteoric_iron_gc": legacy_or("tile.basic_block_core.block_meteoric_iron_gc.name", "Solid Meteoric Iron"),
        "block.galacticraftcore.block_silicon_gc": legacy_or("tile.basic_block_core.block_silicon_gc.name", "Silicon Block"),
        "block.galacticraftcore.tin_stairs_1": legacy_or("tile.tin_stairs_1.name", "Tin Decoration Stairs"),
        "block.galacticraftcore.tin_stairs_2": legacy_or("tile.tin_stairs_2.name", "Tin Decoration Stairs"),
        "block.galacticraftcore.tin_slab_1": legacy_or("tile.slab_gc_half.tin_slab_1.name", "Tin Decoration Slab"),
        "block.galacticraftcore.tin_slab_2": legacy_or("tile.slab_gc_half.tin_slab_2.name", "Tin Decoration Slab"),
        "block.galacticraftcore.tin_wall_1": legacy_or("tile.wall_gc.tin.name", "Tin Decoration Wall"),
        "block.galacticraftcore.tin_wall_2": legacy_or("tile.wall_gc.tin.name", "Tin Decoration Wall"),
        "block.galacticraftcore.space_glass_clear": legacy_or("tile.space_glass_clear.name", "Vacuum Glass (Clear)"),
        "block.galacticraftcore.space_glass_vanilla": legacy_or("tile.space_glass_vanilla.name", "Vacuum Glass"),
        "block.galacticraftcore.space_glass_strong": legacy_or("tile.space_glass_strong.name", "Vacuum Glass (Strong)"),
        "block.galacticraftcore.space_glass_clear_tin": "Vacuum Glass (Clear, Tin)",
        "block.galacticraftcore.space_glass_vanilla_tin": "Vacuum Glass (Tin)",
        "block.galacticraftcore.space_glass_strong_tin": "Vacuum Glass (Strong, Tin)",
        "block.galacticraftcore.glowstone_torch": legacy_or("tile.glowstone_torch.name", "Glowstone Torch"),
        "block.galacticraftcore.glowstone_wall_torch": legacy_or("tile.glowstone_torch.name", "Glowstone Torch"),
        "block.galacticraftcore.cheese_block": legacy_or("tile.cheese.name", "Block of Cheese"),
        "block.galacticraftcore.fallen_meteor": legacy_or("tile.fallen_meteor.name", "Fallen Meteor"),
        "block.galacticraftcore.oil": legacy_or("tile.oil.name", "Crude Oil"),
        "block.galacticraftcore.fuel": legacy_or("tile.fuel.name", "Fuel"),

        # Phase 1 Items
        "item.galacticraftcore.bucket_oil": legacy_or("item.bucket_oil.name", "Oil Bucket"),
        "item.galacticraftcore.bucket_fuel": legacy_or("item.bucket_fuel.name", "Fuel Bucket"),
        "item.galacticraftcore.solar_module_0": legacy_or("item.basic_item.solar_module_0.name", "Single Solar Module"),
        "item.galacticraftcore.solar_module_1": legacy_or("item.basic_item.solar_module_1.name", "Full Solar Panel"),
        "item.galacticraftcore.raw_silicon": legacy_or("item.basic_item.raw_silicon.name", "Raw Silicon"),
        "item.galacticraftcore.ingot_copper": legacy_or("item.basic_item.ingot_copper.name", "Copper Ingot"),
        "item.galacticraftcore.ingot_tin": legacy_or("item.basic_item.ingot_tin.name", "Tin Ingot"),
        "item.galacticraftcore.ingot_aluminum": legacy_or("item.basic_item.ingot_aluminum.name", "Aluminum Ingot"),
        "item.galacticraftcore.compressed_copper": legacy_or("item.basic_item.compressed_copper.name", "Compressed Copper"),
        "item.galacticraftcore.compressed_tin": legacy_or("item.basic_item.compressed_tin.name", "Compressed Tin"),
        "item.galacticraftcore.compressed_aluminum": legacy_or("item.basic_item.compressed_aluminum.name", "Compressed Aluminum"),
        "item.galacticraftcore.compressed_steel": legacy_or("item.basic_item.compressed_steel.name", "Compressed Steel"),
        "item.galacticraftcore.compressed_bronze": legacy_or("item.basic_item.compressed_bronze.name", "Compressed Bronze"),
        "item.galacticraftcore.compressed_iron": legacy_or("item.basic_item.compressed_iron.name", "Compressed Iron"),
        "item.galacticraftcore.wafer_solar": legacy_or("item.basic_item.wafer_solar.name", "Blue Solar Wafer"),
        "item.galacticraftcore.wafer_basic": legacy_or("item.basic_item.wafer_basic.name", "Basic Wafer"),
        "item.galacticraftcore.wafer_advanced": legacy_or("item.basic_item.wafer_advanced.name", "Advanced Wafer"),
        "item.galacticraftcore.dehydrated_apple": legacy_or("item.basic_item.dehydrated_apple.name", "Dehydrated Apples"),
        "item.galacticraftcore.dehydrated_carrot": legacy_or("item.basic_item.dehydrated_carrot.name", "Dehydrated Carrots"),
        "item.galacticraftcore.dehydrated_melon": legacy_or("item.basic_item.dehydrated_melon.name", "Dehydrated Melons"),
        "item.galacticraftcore.dehydrated_potato": legacy_or("item.basic_item.dehydrated_potato.name", "Dehydrated Potatoes"),
        "item.galacticraftcore.frequency_module": legacy_or("item.basic_item.frequency_module.name", "Frequency Module"),
        "item.galacticraftcore.ambient_thermal_controller": legacy_or("item.basic_item.ambient_thermal_controller.name", "Ambient Thermal Controller"),
        "item.galacticraftcore.meteoric_iron_raw": legacy_or("item.meteoric_iron_raw.name", "Raw Meteoric Iron"),
        "item.galacticraftcore.meteoric_iron_ingot": legacy_or("item.meteoric_iron_ingot.name", "Meteoric Iron Ingot"),
        "item.galacticraftcore.compressed_meteoric_iron": legacy_or("item.compressed_meteoric_iron.name", "Compressed Meteoric Iron"),
        "item.galacticraftcore.meteor_chunk": legacy_or("item.meteor_chunk.name", "Throwable Meteor Chunk"),
        "item.galacticraftcore.meteor_chunk_hot": legacy_or("item.meteor_chunk_hot.name", "Hot Meteor Chunk"),
        "item.galacticraftcore.cheese_curd": legacy_or("item.cheese_curd.name", "Cheese Curd"),
        "item.galacticraftcore.cheese_slice": legacy_or("item.food.cheese_slice.name", "Cheese Slice"),
        "item.galacticraftcore.canister_tin": legacy_or("item.canister.tin.name", "Tin Canister"),
        "item.galacticraftcore.canister_copper": legacy_or("item.canister.copper.name", "Copper Canister"),
        "item.galacticraftcore.oil_canister": legacy_or("item.oil_canister.name", "Filled Oil Canister"),
        "item.galacticraftcore.fuel_canister": legacy_or("item.fuel_canister.name", "Filled Fuel Canister"),
        "item.galacticraftcore.canvas": legacy_or("item.canvas.name", "Canvas"),
        "item.galacticraftcore.flag_pole": legacy_or("item.steel_pole.name", "Steel Pole"),
        "item.galacticraftcore.wrench": legacy_or("item.standard_wrench.name", "Standard Wrench"),
        "item.galacticraftcore.air_vent": legacy_or("item.air_vent.name", "Air Vent"),
        "item.galacticraftcore.air_fan": legacy_or("item.air_fan.name", "Air Fan"),
        "item.galacticraftcore.prelaunch_checklist": legacy_or("item.prelaunch_checklist.name", "Pre-Launch Checklist"),
        "item.galacticraftcore.buggy_wheel": legacy_or("item.buggymat.wheel.name", "Buggy Wheel"),
        "item.galacticraftcore.buggy_seat": legacy_or("item.buggymat.seat.name", "Buggy Seat"),
        "item.galacticraftcore.buggy_storage": legacy_or("item.buggymat.storage.name", "Buggy Storage Box"),
        "item.galacticraftcore.steel_pickaxe": legacy_or("item.steel_pickaxe.name", "Heavy Duty Pickaxe"),
        "item.galacticraftcore.steel_axe": legacy_or("item.steel_axe.name", "Heavy Duty Axe"),
        "item.galacticraftcore.steel_shovel": legacy_or("item.steel_shovel.name", "Heavy Duty Shovel"),
        "item.galacticraftcore.steel_hoe": legacy_or("item.steel_hoe.name", "Heavy Duty Hoe"),
        "item.galacticraftcore.steel_sword": legacy_or("item.steel_sword.name", "Heavy Duty Sword"),
        "item.galacticraftcore.steel_helmet": legacy_or("item.steel_helmet.name", "Heavy Duty Helmet"),
        "item.galacticraftcore.steel_chestplate": legacy_or("item.steel_chestplate.name", "Heavy Duty Chestplate"),
        "item.galacticraftcore.steel_leggings": legacy_or("item.steel_leggings.name", "Heavy Duty Leggings"),
        "item.galacticraftcore.steel_boots": legacy_or("item.steel_boots.name", "Heavy Duty Boots"),

        # Phase 2 Blocks, Wires & Items
        "block.galacticraftcore.aluminum_wire": legacy_or("tile.aluminum_wire.0.name", "Aluminum Wire"),
        "block.galacticraftcore.aluminum_wire_heavy": legacy_or("tile.aluminum_wire.1.name", "Heavy Aluminum Wire"),
        "block.galacticraftcore.aluminum_wire_switch": legacy_or("tile.aluminum_wire.2.name", "Switchable Aluminum Wire"),
        "block.galacticraftcore.aluminum_wire_switch_heavy": legacy_or("tile.aluminum_wire.3.name", "Switchable Heavy Aluminum Wire"),
        "block.galacticraftcore.coal_generator": legacy_or("tile.coal_generator.name", "Coal Generator"),
        "block.galacticraftcore.compressor": legacy_or("tile.ingot_compressor.name", "Compressor"),
        "block.galacticraftcore.electric_compressor": legacy_or("tile.electric_ingot_compressor.name", "Electric Compressor"),
        "block.galacticraftcore.solar_basic": legacy_or("tile.solar.basic.name", "Basic Solar Panel"),
        "block.galacticraftcore.solar_advanced": legacy_or("tile.solar.advanced.name", "Advanced Solar Panel"),
        "block.galacticraftcore.energy_storage_module": legacy_or("tile.machine2.0.name", "Energy Storage Module"),
        "block.galacticraftcore.energy_storage_cluster": legacy_or("tile.machine2.8.name", "Energy Storage Cluster"),
        "block.galacticraftcore.electric_furnace": legacy_or("tile.electric_furnace_tier1.name", "Electric Furnace"),
        "block.galacticraftcore.electric_arc_furnace": legacy_or("tile.electric_furnace_tier2.name", "Electric Arc Furnace"),
        "block.galacticraftcore.circuit_fabricator": legacy_or("tile.circuit_fabricator.name", "Circuit Fabricator"),
        "block.galacticraftcore.refinery": legacy_or("tile.refinery.name", "Refinery"),
        "block.galacticraftcore.fuel_loader": legacy_or("tile.fuel_loader.name", "Fuel Loader"),
        "item.galacticraftcore.battery": legacy_or("item.battery.name", "Battery"),
        "item.galacticraftcore.infinite_battery": legacy_or("item.infinite_battery.name", "Infinite Battery"),
        "item.galacticraftcore.heavy_plating": legacy_or("item.heavy_plating.name", "Heavy Plating"),

        # Phase 3 Oxygen Pipes, Machines, Gear, Containers & Keybinds
        "block.galacticraftcore.oxygen_pipe": legacy_or("tile.oxygen_pipe.name", "Oxygen Pipe"),
        "block.galacticraftcore.oxygen_pipe_pull": legacy_or("tile.oxygen_pipe_pull.name", "Oxygen Pipe (Pull)"),
        "block.galacticraftcore.oxygen_collector": legacy_or("tile.collector.name", "Oxygen Collector"),
        "block.galacticraftcore.oxygen_storage_module": legacy_or("tile.machine2.4.name", "Oxygen Storage Module"),
        "block.galacticraftcore.oxygen_compressor": legacy_or("tile.oxygen_compressor.0.name", "Oxygen Compressor"),
        "block.galacticraftcore.oxygen_decompressor": legacy_or("tile.oxygen_compressor.4.name", "Oxygen Decompressor"),
        "block.galacticraftcore.oxygen_distributor": legacy_or("tile.distributor.name", "Oxygen Bubble Distributor"),
        "block.galacticraftcore.oxygen_sealer": legacy_or("tile.sealer.name", "Oxygen Sealer"),
        "block.galacticraftcore.oxygen_detector": legacy_or("tile.oxygen_detector.name", "Oxygen Detector"),
        "block.galacticraftcore.air_lock_frame": legacy_or("tile.air_lock_frame.name", "Air Lock Frame"),
        "block.galacticraftcore.air_lock_controller": legacy_or("tile.air_lock_controller.name", "Air Lock Controller"),
        "block.galacticraftcore.air_lock_seal": legacy_or("tile.air_lock_seal.name", "Air Lock Seal"),
        "item.galacticraftcore.oxygen_mask": legacy_or("item.oxygen_mask.name", "Oxygen Mask"),
        "item.galacticraftcore.oxygen_gear": legacy_or("item.oxygen_gear.name", "Oxygen Gear"),
        "item.galacticraftcore.oxygen_concentrator": legacy_or("item.oxygen_concentrator.name", "Oxygen Concentrator"),
        "item.galacticraftcore.oxygen_tank_light": legacy_or("item.oxygen_tank_light_full.name", "Light Oxygen Tank"),
        "item.galacticraftcore.oxygen_tank_medium": legacy_or("item.oxygen_tank_med_full.name", "Medium Oxygen Tank"),
        "item.galacticraftcore.oxygen_tank_heavy": legacy_or("item.oxygen_tank_heavy_full.name", "Heavy Oxygen Tank"),
        "item.galacticraftcore.infinite_oxygen_canister": legacy_or("item.infinite_oxygen.name", "Infinite Oxygen Supply"),
        "item.galacticraftcore.parachute_plain": legacy_or("item.parachute_plain.name", "Parachute"),
        "item.galacticraftcore.parachute_black": legacy_or("item.parachute_black.name", "Black Parachute"),
        "item.galacticraftcore.parachute_blue": legacy_or("item.parachute_blue.name", "Blue Parachute"),
        "item.galacticraftcore.parachute_brown": legacy_or("item.parachute_brown.name", "Brown Parachute"),
        "item.galacticraftcore.parachute_darkblue": legacy_or("item.parachute_darkblue.name", "Dark Blue Parachute"),
        "item.galacticraftcore.parachute_darkgray": legacy_or("item.parachute_darkgray.name", "Dark Gray Parachute"),
        "item.galacticraftcore.parachute_darkgreen": legacy_or("item.parachute_darkgreen.name", "Dark Green Parachute"),
        "item.galacticraftcore.parachute_gray": legacy_or("item.parachute_gray.name", "Gray Parachute"),
        "item.galacticraftcore.parachute_lime": legacy_or("item.parachute_lime.name", "Lime Parachute"),
        "item.galacticraftcore.parachute_magenta": legacy_or("item.parachute_magenta.name", "Magenta Parachute"),
        "item.galacticraftcore.parachute_orange": legacy_or("item.parachute_orange.name", "Orange Parachute"),
        "item.galacticraftcore.parachute_pink": legacy_or("item.parachute_pink.name", "Pink Parachute"),
        "item.galacticraftcore.parachute_purple": legacy_or("item.parachute_purple.name", "Purple Parachute"),
        "item.galacticraftcore.parachute_red": legacy_or("item.parachute_red.name", "Red Parachute"),
        "item.galacticraftcore.parachute_teal": legacy_or("item.parachute_teal.name", "Teal Parachute"),
        "item.galacticraftcore.parachute_yellow": legacy_or("item.parachute_yellow.name", "Yellow Parachute"),
        "container.galacticraftcore.extended_inventory": "Galacticraft Gear",
        "key.categories.galacticraftcore": "Galacticraft",
        "key.galacticraftcore.open_extended_inventory": "Open Galacticraft Gear Inventory",

        # Phase 4 Moon Blocks, Pads, Workbench, Rocket Parts, Vehicles & UI
        "block.galacticraftcore.moon_turf": legacy_or("tile.moonBlock.5.name", "Moon Turf"),
        "block.galacticraftcore.moon_dirt": legacy_or("tile.moonBlock.3.name", "Moon Dirt"),
        "block.galacticraftcore.moon_stone": legacy_or("tile.moonBlock.4.name", "Moon Rock"),
        "block.galacticraftcore.moon_dungeon_brick": legacy_or("tile.moonBlock.14.name", "Moon Dungeon Brick"),
        "block.galacticraftcore.ore_copper_moon": legacy_or("tile.moonBlock.0.name", "Lunar Copper Ore"),
        "block.galacticraftcore.ore_tin_moon": legacy_or("tile.moonBlock.1.name", "Lunar Tin Ore"),
        "block.galacticraftcore.ore_cheese_moon": legacy_or("tile.moonBlock.2.name", "Cheese Ore"),
        "block.galacticraftcore.ore_sapphire_moon": legacy_or("tile.moonBlock.6.name", "Lunar Sapphire Ore"),
        "block.galacticraftcore.parachest": legacy_or("tile.parachest.name", "Parachest"),
        "block.galacticraftcore.landing_pad": legacy_or("tile.landing_pad.landingPad.name", "Rocket Launch Pad"),
        "block.galacticraftcore.buggy_pad": legacy_or("tile.landing_pad.buggyFueler.name", "Buggy Fueling Pad"),
        "block.galacticraftcore.nasa_workbench": legacy_or("tile.rocket_workbench.name", "NASA Workbench"),
        "item.galacticraftcore.nose_cone": legacy_or("item.nose_cone.name", "Nose Cone"),
        "item.galacticraftcore.rocket_fins": legacy_or("item.rocket_fins.name", "Rocket Fins"),
        "item.galacticraftcore.rocket_engine_t1": legacy_or("item.engine.tier1engine.name", "Tier 1 Rocket Engine"),
        "item.galacticraftcore.rocket_booster_t1": legacy_or("item.engine.tier1booster.name", "Tier 1 Heavy Rocket Booster"),
        "item.galacticraftcore.schematic_buggy": legacy_or("item.schematic.schematic_buggy.name", "NASA Workbench Schematic (Moon Buggy)"),
        "item.galacticraftcore.schematic_rocket_t2": legacy_or("item.schematic.schematic_rocketT2.name", "NASA Workbench Schematic (Tier 2 Rocket)"),
        "item.galacticraftcore.dungeon_key_t1": legacy_or("item.key.T1.name", "Tier 1 Dungeon Key"),
        "item.galacticraftcore.dungeon_finder": legacy_or("item.dungeon_finder.name", "Dungeon Finder"),
        "item.galacticraftcore.cheeseburger": legacy_or("item.cheeseburger.name", "Cheeseburger"),
        "item.galacticraftcore.rocket_t1": legacy_or("item.rocketT1.name", "Tier 1 Rocket"),
        "item.galacticraftcore.buggy": legacy_or("item.buggy.0.name", "Moon Buggy"),
        "entity.galacticraftcore.rocket_t1": "Tier 1 Rocket",
        "entity.galacticraftcore.lander": "Lunar Lander",
        "entity.galacticraftcore.buggy": "Moon Buggy",
        "container.galacticraftcore.nasa_workbench": "NASA Workbench",
        "key.galacticraftcore.open_celestial_map": "Open Celestial Map",
        "gui.galacticraftcore.celestial_selection": "Celestial Selection",

        # Phase 5 Space Station Blocks
        "block.galacticraftcore.space_station_base": "Space Station Base",
        "block.galacticraftcore.spin_thruster": legacy_or("tile.spin_thruster.name", "Spin Thruster"),

        # Phase 6 Moon Dungeon Blocks, Entities & Spawn Eggs
        "block.galacticraftcore.treasure_chest_t1": legacy_or("tile.treasure_chest.name", "Tier 1 Treasure Chest"),
        "block.galacticraftcore.dungeon_spawner": "Moon Dungeon Boss Spawner",
        "entity.galacticraftcore.evolved_zombie": legacy_or("entity.evolved_zombie.name", "Evolved Zombie"),
        "entity.galacticraftcore.evolved_skeleton": legacy_or("entity.evolved_skeleton.name", "Evolved Skeleton"),
        "entity.galacticraftcore.evolved_spider": legacy_or("entity.evolved_spider.name", "Evolved Spider"),
        "entity.galacticraftcore.evolved_creeper": legacy_or("entity.evolved_creeper.name", "Evolved Creeper"),
        "entity.galacticraftcore.evolved_enderman": legacy_or("entity.evolved_enderman.name", "Evolved Enderman"),
        "entity.galacticraftcore.alien_villager": legacy_or("entity.alien_villager.name", "Alien Villager"),
        "entity.galacticraftcore.skeleton_boss": legacy_or("entity.evolved_skeleton_boss.name", "Evolved Skeleton Boss"),
        "entity.galacticraftcore.meteor": legacy_or("entity.meteor.name", "Meteor"),
        "item.galacticraftcore.evolved_zombie_spawn_egg": "Evolved Zombie Spawn Egg",
        "item.galacticraftcore.evolved_skeleton_spawn_egg": "Evolved Skeleton Spawn Egg",
        "item.galacticraftcore.evolved_spider_spawn_egg": "Evolved Spider Spawn Egg",
        "item.galacticraftcore.evolved_creeper_spawn_egg": "Evolved Creeper Spawn Egg",
        "item.galacticraftcore.evolved_enderman_spawn_egg": "Evolved Enderman Spawn Egg",
        "item.galacticraftcore.alien_villager_spawn_egg": "Alien Villager Spawn Egg",
        "item.galacticraftcore.skeleton_boss_spawn_egg": "Evolved Skeleton Boss Spawn Egg",
    })

    with open(en_us_path, "w", encoding="utf-8") as out:
        json.dump(en_us_121, out, ensure_ascii=False, indent=2)

    print(
        f"Migrated: {block_tex_count} block textures/meta, "
        f"{item_tex_count} item textures/meta, {obj_count} obj/mtl models, {lang_count} lang files"
    )


if __name__ == "__main__":
    main()
