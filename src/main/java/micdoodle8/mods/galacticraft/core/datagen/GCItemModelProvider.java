/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.datagen;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.GCItems;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.client.model.generators.loaders.ObjModelBuilder;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredItem;

public class GCItemModelProvider extends ItemModelProvider {
    public GCItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Constants.MOD_ID_CORE, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        // ItemBasic flattened variants
        generatedItem(GCItems.SOLAR_MODULE_0, "basic_item.solar_module_0");
        generatedItem(GCItems.SOLAR_MODULE_1, "basic_item.solar_module_1");
        generatedItem(GCItems.RAW_SILICON, "basic_item.raw_silicon");
        generatedItem(GCItems.INGOT_TIN, "basic_item.ingot_tin");
        generatedItem(GCItems.INGOT_ALUMINUM, "basic_item.ingot_aluminum");
        generatedItem(GCItems.COMPRESSED_COPPER, "basic_item.compressed_copper");
        generatedItem(GCItems.COMPRESSED_TIN, "basic_item.compressed_tin");
        generatedItem(GCItems.COMPRESSED_ALUMINUM, "basic_item.compressed_aluminum");
        generatedItem(GCItems.COMPRESSED_STEEL, "basic_item.compressed_steel");
        generatedItem(GCItems.COMPRESSED_BRONZE, "basic_item.compressed_bronze");
        generatedItem(GCItems.COMPRESSED_IRON, "basic_item.compressed_iron");
        generatedItem(GCItems.WAFER_SOLAR, "basic_item.wafer_solar");
        generatedItem(GCItems.WAFER_BASIC, "basic_item.wafer_basic");
        generatedItem(GCItems.WAFER_ADVANCED, "basic_item.wafer_advanced");
        generatedItem(GCItems.DEHYDRATED_APPLE, "basic_item.dehydrated_apple");
        generatedItem(GCItems.DEHYDRATED_CARROT, "basic_item.dehydrated_carrot");
        generatedItem(GCItems.DEHYDRATED_MELON, "basic_item.dehydrated_melon");
        generatedItem(GCItems.DEHYDRATED_POTATO, "basic_item.dehydrated_potato");
        generatedItem(GCItems.FREQUENCY_MODULE, "basic_item.frequency_module");
        generatedItem(GCItems.AMBIENT_THERMAL_CONTROLLER, "basic_item.ambient_thermal_controller");

        // Core materials, meteorites, cheese, canisters & components
        generatedItem(GCItems.METEORIC_IRON_RAW, "meteoric_iron_raw");
        generatedItem(GCItems.METEORIC_IRON_INGOT, "meteoric_iron_ingot");
        generatedItem(GCItems.COMPRESSED_METEORIC_IRON, "compressed_meteoric_iron");
        // meteor_chunk and meteor_chunk_hot use their migrated 3D JSON models in src/main/resources
        generatedItem(GCItems.CHEESE_CURD, "cheese_curd");
        generatedItem(GCItems.CHEESE_SLICE, "cheese_slice");
        generatedItem(GCItems.CANISTER_TIN, "canister.tin");
        generatedItem(GCItems.CANISTER_COPPER, "canister.copper");
        generatedItem(GCItems.EMPTY_LIQUID_CANISTER, "empty_liquid_canister");
        generatedItem(GCItems.OIL_CANISTER, "oil_canister_partial_6");
        generatedItem(GCItems.FUEL_CANISTER, "fuel_canister_partial_6");
        generatedItem(GCItems.CANVAS, "canvas");
        generatedItem(GCItems.FLAG_POLE, "steel_pole");
        handheldItem(GCItems.WRENCH, "standard_wrench");
        generatedItem(GCItems.AIR_VENT, "air_vent");
        generatedItem(GCItems.AIR_FAN, "air_fan");
        generatedItem(GCItems.PRELAUNCH_CHECKLIST, "prelaunch_checklist");
        generatedItem(GCItems.BUGGY_WHEEL, "buggymat.wheel");
        generatedItem(GCItems.BUGGY_SEAT, "buggymat.seat");
        generatedItem(GCItems.BUGGY_STORAGE, "buggymat.storage");
        generatedItem(GCItems.HEAVY_PLATING_T1, "heavy_plating");
        generatedItem(GCItems.BATTERY, "battery");
        generatedItem(GCItems.INFINITE_BATTERY, "battery");

        // Fluid buckets
        generatedItem(GCItems.BUCKET_OIL, "bucket_oil");
        generatedItem(GCItems.BUCKET_FUEL, "bucket_fuel");

        // Heavy-Duty Steel tools
        handheldItem(GCItems.STEEL_PICKAXE, "steel_pickaxe");
        handheldItem(GCItems.STEEL_AXE, "steel_axe");
        handheldItem(GCItems.STEEL_SHOVEL, "steel_shovel");
        handheldItem(GCItems.STEEL_HOE, "steel_hoe");
        handheldItem(GCItems.STEEL_SWORD, "steel_sword");

        // Heavy-Duty Steel armor
        generatedItem(GCItems.STEEL_HELMET, "steel_helmet");
        generatedItem(GCItems.STEEL_CHESTPLATE, "steel_chestplate");
        generatedItem(GCItems.STEEL_LEGGINGS, "steel_leggings");
        generatedItem(GCItems.STEEL_BOOTS, "steel_boots");

        // Phase 3 Oxygen & Life Support Gear
        generatedItem(GCItems.OXYGEN_MASK, "oxygen_mask");
        generatedItem(GCItems.OXYGEN_GEAR, "oxygen_gear");
        generatedItem(GCItems.OXYGEN_CONCENTRATOR, "oxygen_concentrator");
        generatedItem(GCItems.OXYGEN_TANK_LIGHT, "oxygen_tank_light_full");
        generatedItem(GCItems.OXYGEN_TANK_MEDIUM, "oxygen_tank_med_full");
        generatedItem(GCItems.OXYGEN_TANK_HEAVY, "oxygen_tank_heavy_full");
        generatedItem(GCItems.INFINITE_OXYGEN_CANISTER, "oxygen_canister_infinite");

        generatedItem(GCItems.PARACHUTE_PLAIN, "parachute_plain");
        generatedItem(GCItems.PARACHUTE_BLACK, "parachute_black");
        generatedItem(GCItems.PARACHUTE_BLUE, "parachute_blue");
        generatedItem(GCItems.PARACHUTE_BROWN, "parachute_brown");
        generatedItem(GCItems.PARACHUTE_DARKBLUE, "parachute_darkblue");
        generatedItem(GCItems.PARACHUTE_DARKGRAY, "parachute_darkgray");
        generatedItem(GCItems.PARACHUTE_DARKGREEN, "parachute_darkgreen");
        generatedItem(GCItems.PARACHUTE_GRAY, "parachute_gray");
        generatedItem(GCItems.PARACHUTE_LIME, "parachute_lime");
        generatedItem(GCItems.PARACHUTE_MAGENTA, "parachute_magenta");
        generatedItem(GCItems.PARACHUTE_ORANGE, "parachute_orange");
        generatedItem(GCItems.PARACHUTE_PINK, "parachute_pink");
        generatedItem(GCItems.PARACHUTE_PURPLE, "parachute_purple");
        generatedItem(GCItems.PARACHUTE_RED, "parachute_red");
        generatedItem(GCItems.PARACHUTE_TEAL, "parachute_teal");
        generatedItem(GCItems.PARACHUTE_YELLOW, "parachute_yellow");

        // Phase 4 Rocket Parts, Schematics, Moon Items & Vehicles
        generatedItem(GCItems.NOSE_CONE, "nose_cone");
        generatedItem(GCItems.ROCKET_FINS, "rocket_fins");
        generatedItem(GCItems.ROCKET_ENGINE_T1, "engine.tier1engine");
        generatedItem(GCItems.ROCKET_BOOSTER_T1, "engine.tier1booster");
        generatedItem(GCItems.SCHEMATIC_BUGGY, "schematic_buggy");
        generatedItem(GCItems.SCHEMATIC_ROCKET_T2, "schematic_rocket_t2");
        generatedItem(GCItems.DUNGEON_KEY_T1, "dungeon_key_t1");
        generatedItem(GCItems.DUNGEON_FINDER, "dungeonfinder");
        generatedItem(GCItems.CHEESEBURGER, "cheeseburger");
        objItem(GCItems.ROCKET_T1, "models/rocket_t1.obj", 0.18F, 0.0F, -4.5F);
        objItem(GCItems.BUGGY, "models/buggy_inv.obj", 0.15F, 0.0F, -1.0F);

        // Phase 6 Spawn Eggs
        spawnEggItem(GCItems.SPAWN_EGG_EVOLVED_ZOMBIE);
        spawnEggItem(GCItems.SPAWN_EGG_EVOLVED_SKELETON);
        spawnEggItem(GCItems.SPAWN_EGG_EVOLVED_SPIDER);
        spawnEggItem(GCItems.SPAWN_EGG_EVOLVED_CREEPER);
        spawnEggItem(GCItems.SPAWN_EGG_EVOLVED_ENDERMAN);
        spawnEggItem(GCItems.SPAWN_EGG_ALIEN_VILLAGER);
        spawnEggItem(GCItems.SPAWN_EGG_SKELETON_BOSS);
    }

    protected void spawnEggItem(DeferredItem<? extends Item> item) {
        withExistingParent(item.getId().getPath(), mcLoc("item/template_spawn_egg"));
    }

    protected void objItem(DeferredItem<? extends Item> item, String modelPath, float guiScale, float transX, float transY) {
        getBuilder(item.getId().getPath())
                .customLoader(ObjModelBuilder::begin)
                .modelLocation(Constants.rl(modelPath))
                .flipV(true)
                .end()
                .transforms()
                .transform(ItemDisplayContext.GUI)
                .rotation(30, 225, 0)
                .translation(transX, transY, 0)
                .scale(guiScale, guiScale, guiScale)
                .end()
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND)
                .rotation(75, 45, 0)
                .translation(0, 2.5F, 0)
                .scale(0.2F, 0.2F, 0.2F)
                .end()
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND)
                .rotation(0, 45, 0)
                .scale(0.25F, 0.25F, 0.25F)
                .end()
                .end();
    }

    protected void generatedItem(DeferredItem<? extends Item> item, String textureName) {
        singleTexture(
                item.getId().getPath(),
                mcLoc("item/generated"),
                "layer0",
                Constants.rl("item/" + textureName));
    }

    protected void handheldItem(DeferredItem<? extends Item> item, String textureName) {
        singleTexture(
                item.getId().getPath(),
                mcLoc("item/handheld"),
                "layer0",
                Constants.rl("item/" + textureName));
    }
}
