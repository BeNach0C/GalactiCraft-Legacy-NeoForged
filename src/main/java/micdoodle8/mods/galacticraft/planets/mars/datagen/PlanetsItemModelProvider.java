/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars.datagen;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.planets.mars.MarsItems;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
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

        generatedItem(MarsItems.ROCKET_T2, "heavy_nose_cone");
        generatedItem(MarsItems.CARGO_ROCKET, "heavy_nose_cone");

        spawnEggItem(MarsItems.SPAWN_EGG_SLUDGELING);
        spawnEggItem(MarsItems.SPAWN_EGG_SLIMELING);
        spawnEggItem(MarsItems.SPAWN_EGG_CREEPER_BOSS);
    }

    protected void spawnEggItem(DeferredItem<? extends Item> item) {
        withExistingParent(item.getId().getPath(), mcLoc("item/template_spawn_egg"));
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
