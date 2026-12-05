/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars.datagen;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.planets.asteroids.AsteroidsItems;
import micdoodle8.mods.galacticraft.planets.mars.MarsItems;
import micdoodle8.mods.galacticraft.planets.venus.VenusItems;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.client.model.generators.loaders.ObjModelBuilder;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredItem;

public class PlanetsItemModelProvider extends ItemModelProvider {
    public PlanetsItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Constants.MOD_ID_PLANETS, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        generatedItem(MarsItems.DESH_RAW, "raw_desh");
        generatedItem(MarsItems.DESH_INGOT, "ingot_desh");
        generatedItem(MarsItems.DESH_STICK, "desh_stick");
        generatedItem(MarsItems.COMPRESSED_DESH, "compressed_desh");
        generatedItem(MarsItems.HEAVY_PLATING_T2, "reinforced_plate_t2");
        generatedItem(MarsItems.CARBON_FRAGMENTS, "carbon_fragments");
        generatedItem(MarsItems.ROCKET_FINS_T2, "rocket_fins_t2");
        generatedItem(MarsItems.DUNGEON_KEY_T2, "key_t2");
        generatedItem(MarsItems.SCHEMATIC_ROCKET_T3, "schematic_rocket_t3");
        generatedItem(MarsItems.SCHEMATIC_CARGO_ROCKET, "schematic_rocket_cargo");
        generatedItem(MarsItems.SCHEMATIC_ASTRO_MINER, "schematic_astro_miner");
        generatedItem(MarsItems.SLIMELING_CARGO_BAG, "slimeling_cargo");

        generatedItem(MarsItems.BUCKET_SLUDGE, "bucket_sludge");
        generatedItem(MarsItems.BUCKET_METHANE, "methane_canister_partial_6");

        handheldItem(MarsItems.DESH_PICKAXE, "desh_pick");
        handheldItem(MarsItems.DESH_AXE, "desh_axe");
        handheldItem(MarsItems.DESH_SHOVEL, "desh_spade");
        handheldItem(MarsItems.DESH_HOE, "desh_hoe");
        handheldItem(MarsItems.DESH_SWORD, "desh_sword");

        generatedItem(MarsItems.DESH_HELMET, "desh_helmet");
        generatedItem(MarsItems.DESH_CHESTPLATE, "desh_chestplate");
        generatedItem(MarsItems.DESH_LEGGINGS, "desh_leggings");
        generatedItem(MarsItems.DESH_BOOTS, "desh_boots");

        objItem(MarsItems.ROCKET_T2, "models/rocket_t2.obj", 0.22F, 0.0F, -6.0F);
        objItem(MarsItems.CARGO_ROCKET, "models/cargo_rocket.obj", 0.22F, 0.0F, -6.0F);

        spawnEggItem(MarsItems.SPAWN_EGG_SLUDGELING);
        spawnEggItem(MarsItems.SPAWN_EGG_SLIMELING);
        spawnEggItem(MarsItems.SPAWN_EGG_CREEPER_BOSS);

        // Asteroids Items, Tools, Armor & Vehicles
        generatedItem(AsteroidsItems.TITANIUM_INGOT, "ingot_titanium");
        generatedItem(AsteroidsItems.SHARD_IRON, "shard_iron");
        generatedItem(AsteroidsItems.SHARD_TITANIUM, "shard_titanium");
        generatedItem(AsteroidsItems.DUST_TITANIUM, "dust_titanium");
        generatedItem(AsteroidsItems.COMPRESSED_TITANIUM, "compressed_titanium");
        generatedItem(AsteroidsItems.HEAVY_PLATING_T3, "reinforced_plate_t3");
        generatedItem(AsteroidsItems.HEAVY_NOSE_CONE, "heavy_nose_cone");
        generatedItem(AsteroidsItems.ORION_DRIVE, "orion_drive");
        generatedItem(AsteroidsItems.BEAM_CORE, "beam_core");
        generatedItem(AsteroidsItems.ATMOSPHERIC_VALVE, "atmospheric_valve");
        generatedItem(AsteroidsItems.THERMAL_CLOTH, "thermal_cloth");
        generatedItem(AsteroidsItems.CANISTER_LOX, "canister_partial_lox_6");
        generatedItem(AsteroidsItems.CANISTER_LN2, "canister_partial_ln2_6");
        generatedItem(AsteroidsItems.METHANE_CANISTER, "methane_canister_partial_6");
        generatedItem(AsteroidsItems.STRANGE_SEED, "strange_seed0");

        generatedItem(AsteroidsItems.THERMAL_HELMET, "thermal_helm");
        generatedItem(AsteroidsItems.THERMAL_CHESTPLATE, "thermal_chestplate");
        generatedItem(AsteroidsItems.THERMAL_LEGGINGS, "thermal_leggings");
        generatedItem(AsteroidsItems.THERMAL_BOOTS, "thermal_boots");

        handheldItem(AsteroidsItems.TITANIUM_PICKAXE, "titanium_pickaxe");
        handheldItem(AsteroidsItems.TITANIUM_AXE, "titanium_axe");
        handheldItem(AsteroidsItems.TITANIUM_SHOVEL, "titanium_shovel");
        handheldItem(AsteroidsItems.TITANIUM_HOE, "titanium_hoe");
        handheldItem(AsteroidsItems.TITANIUM_SWORD, "titanium_sword");

        generatedItem(AsteroidsItems.TITANIUM_HELMET, "titanium_helmet");
        generatedItem(AsteroidsItems.TITANIUM_CHESTPLATE, "titanium_chestplate");
        generatedItem(AsteroidsItems.TITANIUM_LEGGINGS, "titanium_leggings");
        generatedItem(AsteroidsItems.TITANIUM_BOOTS, "titanium_boots");

        objItem(AsteroidsItems.ROCKET_T3, "models/tier3rocket.obj", 0.16F, 0.0F, -4.5F);
        objItem(AsteroidsItems.ASTRO_MINER, "models/astro_miner_inv.obj", 0.18F, 0.0F, -1.0F);
        objItem(AsteroidsItems.GRAPPLE_HOOK, "models/grapple.obj", 0.45F, 0.0F, 0.0F);

        // Venus Items, Endgame Tools, Thermal T2 Armor & Spawn Eggs
        generatedItem(VenusItems.SHIELD_CONTROLLER, "shield_controller");
        generatedItem(VenusItems.INGOT_LEAD, "ingot_lead");
        generatedItem(VenusItems.RADIOISOTOPE_CORE, "radioisotope_core");
        generatedItem(VenusItems.THERMAL_FABRIC, "thermal_fabric");
        generatedItem(VenusItems.SOLAR_DUST, "solar_dust");
        generatedItem(VenusItems.SOLAR_ARRAY_WAFER, "thin_solar_wafer");
        generatedItem(VenusItems.SOLAR_MODULE_2, "solar_module_2");
        generatedItem(VenusItems.THERMAL_CLOTH_T2, "thermal_cloth_t2");
        generatedItem(VenusItems.ATOMIC_BATTERY, "atomic_battery");
        handheldItem(VenusItems.VOLCANIC_PICKAXE, "volcanic_pickaxe");
        generatedItem(VenusItems.DUNGEON_KEY_T3, "key_t3");
        generatedItem(VenusItems.BUCKET_SULPHURIC_ACID, "bucket_sulphuric_acid");

        generatedItem(VenusItems.THERMAL_HELMET_T2, "thermal_helm_t2");
        generatedItem(VenusItems.THERMAL_CHESTPLATE_T2, "thermal_chestplate_t2");
        generatedItem(VenusItems.THERMAL_LEGGINGS_T2, "thermal_leggings_t2");
        generatedItem(VenusItems.THERMAL_BOOTS_T2, "thermal_boots_t2");

        spawnEggItem(VenusItems.SPAWN_EGG_JUICER);
        spawnEggItem(VenusItems.SPAWN_EGG_SPIDER_QUEEN);
    }

    protected void generatedBlockIcon(DeferredItem<? extends Item> item, String blockTex) {
        singleTexture(
                item.getId().getPath(),
                mcLoc("item/generated"),
                "layer0",
                Constants.rl(Constants.MOD_ID_PLANETS, "block/" + blockTex));
    }

    protected void spawnEggItem(DeferredItem<? extends Item> item) {
        withExistingParent(item.getId().getPath(), mcLoc("item/template_spawn_egg"));
    }

    protected void objItem(DeferredItem<? extends Item> item, String modelPath, float guiScale, float transX, float transY) {
        getBuilder(item.getId().getPath())
                .customLoader(ObjModelBuilder::begin)
                .modelLocation(Constants.rl(Constants.MOD_ID_PLANETS, modelPath))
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
                Constants.rl(Constants.MOD_ID_PLANETS, "item/" + textureName));
    }

    protected void handheldItem(DeferredItem<? extends Item> item, String textureName) {
        singleTexture(
                item.getId().getPath(),
                mcLoc("item/handheld"),
                "layer0",
                Constants.rl(Constants.MOD_ID_PLANETS, "item/" + textureName));
    }
}
