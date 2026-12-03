/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars.datagen;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.GCBlocks;
import micdoodle8.mods.galacticraft.core.GCItems;
import micdoodle8.mods.galacticraft.core.GCTags;
import micdoodle8.mods.galacticraft.core.recipe.CompressorRecipe;
import micdoodle8.mods.galacticraft.planets.mars.MarsBlocks;
import micdoodle8.mods.galacticraft.planets.mars.MarsItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;

public class PlanetsRecipeProvider extends RecipeProvider {
    public PlanetsRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {
        // Smelting + Blasting (Legacy RecipeManagerMars)
        oreSmeltingAndBlasting(output, List.of(MarsItems.DESH_RAW.get(), MarsBlocks.ORE_DESH_MARS.get()),
                MarsItems.DESH_INGOT.get(), 0.2F, "desh_ingot");
        oreSmeltingAndBlasting(output, List.of(MarsBlocks.ORE_COPPER_MARS.get()),
                GCItems.INGOT_COPPER.get(), 1.0F, "ingot_copper_mars");
        oreSmeltingAndBlasting(output, List.of(MarsBlocks.ORE_TIN_MARS.get()),
                GCItems.INGOT_TIN.get(), 1.0F, "ingot_tin_mars");
        oreSmeltingAndBlasting(output, List.of(MarsBlocks.ORE_IRON_MARS.get()),
                Items.IRON_INGOT, 0.2F, "iron_ingot_mars");

        SimpleCookingRecipeBuilder.smelting(
                        Ingredient.of(MarsBlocks.MARS_COBBLESTONE.get()),
                        RecipeCategory.BUILDING_BLOCKS,
                        MarsBlocks.MARS_STONE.get(),
                        0.1F,
                        200)
                .unlockedBy("has_mars_cobblestone", has(MarsBlocks.MARS_COBBLESTONE.get()))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "mars_stone_from_smelting"));

        SimpleCookingRecipeBuilder.smelting(
                        Ingredient.of(ItemTags.PLANKS),
                        RecipeCategory.MISC,
                        MarsItems.CARBON_FRAGMENTS.get(),
                        0.0F,
                        200)
                .unlockedBy("has_planks", has(ItemTags.PLANKS))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "carbon_fragments_from_smelting"));

        // 9 <-> 1 Desh Storage Block
        nineBlockStorageRecipes(
                output,
                RecipeCategory.MISC,
                MarsItems.DESH_INGOT.get(),
                RecipeCategory.BUILDING_BLOCKS,
                MarsBlocks.BLOCK_DESH.get(),
                Constants.MOD_ID_PLANETS + ":block_desh",
                null,
                Constants.MOD_ID_PLANETS + ":desh_ingot_from_block",
                null);

        // Mars Stairs
        stairBuilder(MarsBlocks.MARS_COBBLESTONE_STAIRS.get(), Ingredient.of(MarsBlocks.MARS_COBBLESTONE.get()))
                .unlockedBy("has_mars_cobblestone", has(MarsBlocks.MARS_COBBLESTONE.get()))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "mars_cobblestone_stairs"));
        stairBuilder(MarsBlocks.MARS_BRICK_STAIRS.get(), Ingredient.of(MarsBlocks.MARS_DUNGEON_BRICK.get()))
                .unlockedBy("has_mars_dungeon_brick", has(MarsBlocks.MARS_DUNGEON_BRICK.get()))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "mars_brick_stairs"));

        // Desh Stick (Legacy RecipeManagerMars: 2x Desh Ingot)
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, MarsItems.DESH_STICK.get())
                .pattern("D")
                .pattern("D")
                .define('D', MarsItems.DESH_INGOT.get())
                .unlockedBy("has_desh_ingot", has(MarsItems.DESH_INGOT.get()))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "desh_stick"));

        // Compressor Recipes (Legacy RecipeManagerMars)
        addCompressor(output, "compressed_desh",
                new ItemStack(MarsItems.COMPRESSED_DESH.get()),
                Ingredient.of(MarsItems.DESH_INGOT.get()));
        addCompressor(output, "heavy_plating_t2",
                new ItemStack(MarsItems.HEAVY_PLATING_T2.get()),
                Ingredient.of(GCItems.HEAVY_PLATING_T1.get()),
                Ingredient.of(GCItems.COMPRESSED_METEORIC_IRON.get()));

        // Desh Tools & Armor
        deshTools(output);
        deshArmor(output);

        // Tier 2 Components
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, MarsItems.ROCKET_FINS_T2.get(), 2)
                .pattern(" D ")
                .pattern("PDP")
                .pattern("P P")
                .define('D', MarsItems.COMPRESSED_DESH.get())
                .define('P', MarsItems.HEAVY_PLATING_T2.get())
                .unlockedBy("has_compressed_desh", has(MarsItems.COMPRESSED_DESH.get()))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "rocket_fins_t2"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, MarsItems.SLIMELING_CARGO_BAG.get())
                .pattern("LSL")
                .pattern("DCD")
                .pattern("LSL")
                .define('L', Items.LEATHER)
                .define('S', Tags.Items.STRINGS)
                .define('D', MarsItems.DESH_INGOT.get())
                .define('C', Tags.Items.CHESTS_WOODEN)
                .unlockedBy("has_desh_ingot", has(MarsItems.DESH_INGOT.get()))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "slimeling_cargo_bag"));

        // Mars Machines
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, MarsBlocks.TERRAFORMER.get())
                .pattern("DWD")
                .pattern("OCO")
                .pattern("DPD")
                .define('D', MarsItems.COMPRESSED_DESH.get())
                .define('W', GCItems.WAFER_ADVANCED.get())
                .define('O', GCItems.OXYGEN_CONCENTRATOR.get())
                .define('C', Tags.Items.CHESTS_WOODEN)
                .define('P', GCBlocks.OXYGEN_PIPE.get())
                .unlockedBy("has_compressed_desh", has(MarsItems.COMPRESSED_DESH.get()))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "terraformer"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, MarsBlocks.CRYOGENIC_CHAMBER.get())
                .pattern("DDD")
                .pattern("PBP")
                .pattern("DWD")
                .define('D', MarsItems.COMPRESSED_DESH.get())
                .define('P', MarsItems.HEAVY_PLATING_T2.get())
                .define('B', Items.RED_BED)
                .define('W', GCItems.WAFER_ADVANCED.get())
                .unlockedBy("has_heavy_plating_t2", has(MarsItems.HEAVY_PLATING_T2.get()))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "cryogenic_chamber"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, MarsBlocks.LAUNCH_CONTROLLER.get())
                .pattern("WDW")
                .pattern("DRD")
                .pattern("PFP")
                .define('W', GCItems.WAFER_ADVANCED.get())
                .define('D', MarsItems.COMPRESSED_DESH.get())
                .define('R', GCTags.Items.PLATES_ALUMINUM)
                .define('P', MarsItems.HEAVY_PLATING_T2.get())
                .define('F', GCItems.FREQUENCY_MODULE.get())
                .unlockedBy("has_compressed_desh", has(MarsItems.COMPRESSED_DESH.get()))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "launch_controller"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, MarsBlocks.GAS_LIQUEFIER.get())
                .pattern("OCO")
                .pattern("DWD")
                .pattern("DPD")
                .define('O', GCItems.OXYGEN_CONCENTRATOR.get())
                .define('C', GCItems.CANISTER_TIN.get())
                .define('D', MarsItems.COMPRESSED_DESH.get())
                .define('W', GCItems.WAFER_ADVANCED.get())
                .define('P', GCItems.AIR_VENT.get())
                .unlockedBy("has_compressed_desh", has(MarsItems.COMPRESSED_DESH.get()))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "gas_liquefier"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, MarsBlocks.METHANE_SYNTHESIZER.get())
                .pattern("DBD")
                .pattern("OWO")
                .pattern("DCD")
                .define('D', MarsItems.COMPRESSED_DESH.get())
                .define('B', MarsItems.CARBON_FRAGMENTS.get())
                .define('O', GCItems.OXYGEN_CONCENTRATOR.get())
                .define('W', GCItems.WAFER_ADVANCED.get())
                .define('C', GCItems.CANISTER_TIN.get())
                .unlockedBy("has_compressed_desh", has(MarsItems.COMPRESSED_DESH.get()))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "methane_synthesizer"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, MarsBlocks.WATER_ELECTROLYZER.get())
                .pattern("DCD")
                .pattern("OWO")
                .pattern("DAD")
                .define('D', MarsItems.COMPRESSED_DESH.get())
                .define('C', GCItems.CANISTER_TIN.get())
                .define('O', GCBlocks.OXYGEN_PIPE.get())
                .define('W', GCItems.WAFER_ADVANCED.get())
                .define('A', GCItems.AIR_VENT.get())
                .unlockedBy("has_compressed_desh", has(MarsItems.COMPRESSED_DESH.get()))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "water_electrolyzer"));
    }

    private void addCompressor(RecipeOutput output, String name, ItemStack result, Ingredient... ingredients) {
        NonNullList<Ingredient> list = NonNullList.of(Ingredient.EMPTY, ingredients);
        output.accept(
                Constants.rl(Constants.MOD_ID_PLANETS, "compressor/" + name),
                new CompressorRecipe("compressor", result, list, 200),
                null);
    }

    private void deshTools(RecipeOutput output) {
        Item desh = MarsItems.DESH_INGOT.get();
        Item stick = MarsItems.DESH_STICK.get();
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MarsItems.DESH_PICKAXE.get())
                .pattern("XXX").pattern(" Y ").pattern(" Y ")
                .define('X', desh).define('Y', stick)
                .unlockedBy("has_desh_ingot", has(desh))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "desh_pickaxe"));
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MarsItems.DESH_AXE.get())
                .pattern("XX").pattern("XY").pattern(" Y")
                .define('X', desh).define('Y', stick)
                .unlockedBy("has_desh_ingot", has(desh))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "desh_axe"));
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MarsItems.DESH_SHOVEL.get())
                .pattern("X").pattern("Y").pattern("Y")
                .define('X', desh).define('Y', stick)
                .unlockedBy("has_desh_ingot", has(desh))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "desh_shovel"));
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, MarsItems.DESH_HOE.get())
                .pattern("XX").pattern(" Y").pattern(" Y")
                .define('X', desh).define('Y', stick)
                .unlockedBy("has_desh_ingot", has(desh))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "desh_hoe"));
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, MarsItems.DESH_SWORD.get())
                .pattern("X").pattern("X").pattern("Y")
                .define('X', desh).define('Y', stick)
                .unlockedBy("has_desh_ingot", has(desh))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "desh_sword"));
    }

    private void deshArmor(RecipeOutput output) {
        Item desh = MarsItems.DESH_INGOT.get();
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, MarsItems.DESH_HELMET.get())
                .pattern("XXX").pattern("X X")
                .define('X', desh)
                .unlockedBy("has_desh_ingot", has(desh))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "desh_helmet"));
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, MarsItems.DESH_CHESTPLATE.get())
                .pattern("X X").pattern("XXX").pattern("XXX")
                .define('X', desh)
                .unlockedBy("has_desh_ingot", has(desh))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "desh_chestplate"));
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, MarsItems.DESH_LEGGINGS.get())
                .pattern("XXX").pattern("X X").pattern("X X")
                .define('X', desh)
                .unlockedBy("has_desh_ingot", has(desh))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "desh_leggings"));
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, MarsItems.DESH_BOOTS.get())
                .pattern("X X").pattern("X X")
                .define('X', desh)
                .unlockedBy("has_desh_ingot", has(desh))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "desh_boots"));
    }

    private void oreSmeltingAndBlasting(
            RecipeOutput output,
            List<ItemLike> inputs,
            ItemLike result,
            float xp,
            String group) {
        for (ItemLike input : inputs) {
            SimpleCookingRecipeBuilder.smelting(Ingredient.of(input), RecipeCategory.MISC, result, xp, 200)
                    .group(group)
                    .unlockedBy(getHasName(input), has(input))
                    .save(output, Constants.rl(Constants.MOD_ID_PLANETS, getItemName(result) + "_from_smelting_" + getItemName(input)));
            SimpleCookingRecipeBuilder.blasting(Ingredient.of(input), RecipeCategory.MISC, result, xp, 100)
                    .group(group)
                    .unlockedBy(getHasName(input), has(input))
                    .save(output, Constants.rl(Constants.MOD_ID_PLANETS, getItemName(result) + "_from_blasting_" + getItemName(input)));
        }
    }
}
