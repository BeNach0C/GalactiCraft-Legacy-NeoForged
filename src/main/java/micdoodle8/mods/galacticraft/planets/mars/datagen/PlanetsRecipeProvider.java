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
import micdoodle8.mods.galacticraft.core.recipe.CircuitFabricatorRecipe;
import micdoodle8.mods.galacticraft.core.recipe.CompressorRecipe;
import micdoodle8.mods.galacticraft.planets.asteroids.AsteroidsBlocks;
import micdoodle8.mods.galacticraft.planets.asteroids.AsteroidsItems;
import micdoodle8.mods.galacticraft.planets.mars.MarsBlocks;
import micdoodle8.mods.galacticraft.planets.mars.MarsItems;
import micdoodle8.mods.galacticraft.planets.venus.VenusBlocks;
import micdoodle8.mods.galacticraft.planets.venus.VenusItems;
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

        asteroidsRecipes(output);
    }

    private void asteroidsRecipes(RecipeOutput output) {
        // Smelting + Blasting (Legacy RecipeManagerAsteroids)
        oreSmeltingAndBlasting(output, List.of(
                        AsteroidsBlocks.ORE_ILMENITE.get(),
                        AsteroidsItems.SHARD_TITANIUM.get(),
                        AsteroidsItems.DUST_TITANIUM.get()),
                AsteroidsItems.TITANIUM_INGOT.get(), 1.0F, "titanium_ingot");
        oreSmeltingAndBlasting(output, List.of(AsteroidsBlocks.ORE_ALUMINUM_ASTEROIDS.get()),
                GCItems.INGOT_ALUMINUM.get(), 0.7F, "ingot_aluminum_asteroids");
        oreSmeltingAndBlasting(output, List.of(AsteroidsBlocks.ORE_IRON_ASTEROIDS.get(), AsteroidsItems.SHARD_IRON.get()),
                Items.IRON_INGOT, 0.7F, "iron_ingot_asteroids");

        // 9 <-> 1 Titanium Storage Block
        nineBlockStorageRecipes(
                output,
                RecipeCategory.MISC,
                AsteroidsItems.TITANIUM_INGOT.get(),
                RecipeCategory.BUILDING_BLOCKS,
                AsteroidsBlocks.BLOCK_TITANIUM.get(),
                Constants.MOD_ID_PLANETS + ":block_titanium",
                null,
                Constants.MOD_ID_PLANETS + ":titanium_ingot_from_block",
                null);

        // Compressor Recipes
        addCompressor(output, "compressed_titanium",
                new ItemStack(AsteroidsItems.COMPRESSED_TITANIUM.get()),
                Ingredient.of(AsteroidsItems.TITANIUM_INGOT.get()),
                Ingredient.of(AsteroidsItems.TITANIUM_INGOT.get()));
        addCompressor(output, "heavy_plating_t3",
                new ItemStack(AsteroidsItems.HEAVY_PLATING_T3.get()),
                Ingredient.of(MarsItems.HEAVY_PLATING_T2.get()),
                Ingredient.of(MarsItems.COMPRESSED_DESH.get()));
        addCompressor(output, "ice_from_dense_ice",
                new ItemStack(Items.ICE),
                Ingredient.of(AsteroidsBlocks.DENSE_ICE.get()),
                Ingredient.of(AsteroidsBlocks.DENSE_ICE.get()));

        // Thermal Cloth + Thermal Padding Armor
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AsteroidsItems.THERMAL_CLOTH.get(), 2)
                .pattern("WRW")
                .pattern("RWR")
                .pattern("WRW")
                .define('W', ItemTags.WOOL)
                .define('R', Items.REDSTONE)
                .unlockedBy("has_redstone", has(Items.REDSTONE))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "thermal_cloth"));

        Item cloth = AsteroidsItems.THERMAL_CLOTH.get();
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, AsteroidsItems.THERMAL_HELMET.get())
                .pattern("XXX").pattern("X X")
                .define('X', cloth).unlockedBy("has_thermal_cloth", has(cloth))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "thermal_helmet"));
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, AsteroidsItems.THERMAL_CHESTPLATE.get())
                .pattern("X X").pattern("XXX").pattern("XXX")
                .define('X', cloth).unlockedBy("has_thermal_cloth", has(cloth))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "thermal_chestplate"));
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, AsteroidsItems.THERMAL_LEGGINGS.get())
                .pattern("XXX").pattern("X X").pattern("X X")
                .define('X', cloth).unlockedBy("has_thermal_cloth", has(cloth))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "thermal_leggings"));
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, AsteroidsItems.THERMAL_BOOTS.get())
                .pattern("X X").pattern("X X")
                .define('X', cloth).unlockedBy("has_thermal_cloth", has(cloth))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "thermal_boots"));

        // Titanium Tools & Armor
        Item titanium = AsteroidsItems.TITANIUM_INGOT.get();
        Item stick = Items.STICK;
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, AsteroidsItems.TITANIUM_PICKAXE.get())
                .pattern("XXX").pattern(" Y ").pattern(" Y ")
                .define('X', titanium).define('Y', stick)
                .unlockedBy("has_titanium_ingot", has(titanium))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "titanium_pickaxe"));
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, AsteroidsItems.TITANIUM_AXE.get())
                .pattern("XX").pattern("XY").pattern(" Y")
                .define('X', titanium).define('Y', stick)
                .unlockedBy("has_titanium_ingot", has(titanium))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "titanium_axe"));
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, AsteroidsItems.TITANIUM_SHOVEL.get())
                .pattern("X").pattern("Y").pattern("Y")
                .define('X', titanium).define('Y', stick)
                .unlockedBy("has_titanium_ingot", has(titanium))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "titanium_shovel"));
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, AsteroidsItems.TITANIUM_HOE.get())
                .pattern("XX").pattern(" Y").pattern(" Y")
                .define('X', titanium).define('Y', stick)
                .unlockedBy("has_titanium_ingot", has(titanium))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "titanium_hoe"));
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, AsteroidsItems.TITANIUM_SWORD.get())
                .pattern("X").pattern("X").pattern("Y")
                .define('X', titanium).define('Y', stick)
                .unlockedBy("has_titanium_ingot", has(titanium))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "titanium_sword"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, AsteroidsItems.TITANIUM_HELMET.get())
                .pattern("XXX").pattern("X X")
                .define('X', titanium).unlockedBy("has_titanium_ingot", has(titanium))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "titanium_helmet"));
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, AsteroidsItems.TITANIUM_CHESTPLATE.get())
                .pattern("X X").pattern("XXX").pattern("XXX")
                .define('X', titanium).unlockedBy("has_titanium_ingot", has(titanium))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "titanium_chestplate"));
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, AsteroidsItems.TITANIUM_LEGGINGS.get())
                .pattern("XXX").pattern("X X").pattern("X X")
                .define('X', titanium).unlockedBy("has_titanium_ingot", has(titanium))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "titanium_leggings"));
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, AsteroidsItems.TITANIUM_BOOTS.get())
                .pattern("X X").pattern("X X")
                .define('X', titanium).unlockedBy("has_titanium_ingot", has(titanium))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "titanium_boots"));

        // Tier 3 Progression Parts, Devices & Gadgets
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AsteroidsItems.HEAVY_NOSE_CONE.get())
                .pattern(" R ")
                .pattern("P P")
                .pattern("PPP")
                .define('R', Items.REDSTONE_TORCH)
                .define('P', AsteroidsItems.HEAVY_PLATING_T3.get())
                .unlockedBy("has_heavy_plating_t3", has(AsteroidsItems.HEAVY_PLATING_T3.get()))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "heavy_nose_cone"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AsteroidsItems.ORION_DRIVE.get())
                .pattern("DBD")
                .pattern("TWT")
                .pattern("DBD")
                .define('D', Items.DIAMOND)
                .define('B', AsteroidsItems.BEAM_CORE.get())
                .define('T', AsteroidsItems.COMPRESSED_TITANIUM.get())
                .define('W', GCItems.WAFER_ADVANCED.get())
                .unlockedBy("has_compressed_titanium", has(AsteroidsItems.COMPRESSED_TITANIUM.get()))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "orion_drive"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AsteroidsItems.BEAM_CORE.get())
                .pattern("RIR")
                .pattern("GDG")
                .pattern("RIR")
                .define('R', Items.REDSTONE)
                .define('I', GCTags.Items.PLATES_IRON)
                .define('G', Tags.Items.GLASS_BLOCKS)
                .define('D', MarsItems.DESH_INGOT.get())
                .unlockedBy("has_desh_ingot", has(MarsItems.DESH_INGOT.get()))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "beam_core"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AsteroidsBlocks.BEAM_REFLECTOR.get())
                .pattern(" B ")
                .pattern("TWT")
                .pattern("TTT")
                .define('B', AsteroidsItems.BEAM_CORE.get())
                .define('T', AsteroidsItems.COMPRESSED_TITANIUM.get())
                .define('W', GCItems.WAFER_BASIC.get())
                .unlockedBy("has_beam_core", has(AsteroidsItems.BEAM_CORE.get()))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "beam_reflector"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AsteroidsBlocks.BEAM_RECEIVER.get())
                .pattern("TBT")
                .pattern("TWT")
                .pattern("TTT")
                .define('B', AsteroidsItems.BEAM_CORE.get())
                .define('T', AsteroidsItems.COMPRESSED_TITANIUM.get())
                .define('W', GCItems.WAFER_ADVANCED.get())
                .unlockedBy("has_beam_core", has(AsteroidsItems.BEAM_CORE.get()))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "beam_receiver"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AsteroidsBlocks.SHORT_RANGE_TELEPAD.get())
                .pattern("TBT")
                .pattern("EWE")
                .pattern("TTT")
                .define('T', AsteroidsItems.COMPRESSED_TITANIUM.get())
                .define('B', AsteroidsItems.BEAM_CORE.get())
                .define('E', Items.ENDER_PEARL)
                .define('W', GCItems.WAFER_ADVANCED.get())
                .unlockedBy("has_compressed_titanium", has(AsteroidsItems.COMPRESSED_TITANIUM.get()))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "short_range_telepad"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, AsteroidsBlocks.MINER_BASE.get())
                .pattern("TPT")
                .pattern("WCW")
                .pattern("TPT")
                .define('T', AsteroidsItems.COMPRESSED_TITANIUM.get())
                .define('P', MarsItems.HEAVY_PLATING_T2.get())
                .define('W', GCItems.WAFER_ADVANCED.get())
                .define('C', Tags.Items.CHESTS_WOODEN)
                .unlockedBy("has_compressed_titanium", has(AsteroidsItems.COMPRESSED_TITANIUM.get()))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "miner_base"));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, AsteroidsBlocks.WALKWAY.get(), 4)
                .pattern("TTT")
                .pattern(" T ")
                .define('T', AsteroidsItems.COMPRESSED_TITANIUM.get())
                .unlockedBy("has_compressed_titanium", has(AsteroidsItems.COMPRESSED_TITANIUM.get()))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "walkway"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, AsteroidsItems.GRAPPLE_HOOK.get())
                .pattern("TTT")
                .pattern(" S ")
                .pattern(" S ")
                .define('T', AsteroidsItems.COMPRESSED_TITANIUM.get())
                .define('S', Tags.Items.STRINGS)
                .unlockedBy("has_compressed_titanium", has(AsteroidsItems.COMPRESSED_TITANIUM.get()))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "grapple_hook"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, AsteroidsItems.ASTRO_MINER.get())
                .pattern("PTP")
                .pattern("OCO")
                .pattern("OWO")
                .define('P', GCItems.HEAVY_PLATING_T1.get())
                .define('T', AsteroidsItems.BEAM_CORE.get())
                .define('O', AsteroidsItems.ORION_DRIVE.get())
                .define('C', Tags.Items.CHESTS_WOODEN)
                .define('W', GCItems.WAFER_ADVANCED.get())
                .unlockedBy("has_orion_drive", has(AsteroidsItems.ORION_DRIVE.get()))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "astro_miner"));

        venusRecipes(output);
    }

    private void venusRecipes(RecipeOutput output) {
        // Smelting + Blasting (Legacy RecipeManagerVenus)
        oreSmeltingAndBlasting(output, List.of(VenusBlocks.ORE_ALUMINUM_VENUS.get()),
                GCItems.INGOT_ALUMINUM.get(), 0.5F, "ingot_aluminum_venus");
        oreSmeltingAndBlasting(output, List.of(VenusBlocks.ORE_COPPER_VENUS.get()),
                GCItems.INGOT_COPPER.get(), 0.5F, "ingot_copper_venus");
        oreSmeltingAndBlasting(output, List.of(VenusBlocks.ORE_GALENA.get()),
                VenusItems.INGOT_LEAD.get(), 1.0F, "ingot_lead_venus");
        oreSmeltingAndBlasting(output, List.of(VenusBlocks.ORE_QUARTZ_VENUS.get()),
                Items.QUARTZ, 0.2F, "quartz_venus");
        oreSmeltingAndBlasting(output, List.of(VenusBlocks.ORE_TIN_VENUS.get()),
                GCItems.INGOT_TIN.get(), 0.5F, "ingot_tin_venus");

        // 9 <-> 1 Lead Storage Block
        nineBlockStorageRecipes(
                output,
                RecipeCategory.MISC,
                VenusItems.INGOT_LEAD.get(),
                RecipeCategory.BUILDING_BLOCKS,
                VenusBlocks.BLOCK_LEAD.get(),
                Constants.MOD_ID_PLANETS + ":block_lead",
                null,
                Constants.MOD_ID_PLANETS + ":ingot_lead_from_block",
                null);

        // Circuit Fabricator Recipe: Thin Solar Wafer -> 3x Solar Array Panel
        output.accept(
                Constants.rl(Constants.MOD_ID_PLANETS, "circuit_fabricator/solar_module_2"),
                new CircuitFabricatorRecipe(
                        "circuit_fabricator",
                        Ingredient.of(VenusItems.SOLAR_DUST.get()),
                        new ItemStack(VenusItems.SOLAR_MODULE_2.get(), 3),
                        300),
                null);

        // Thermal Cloth T2 + Armor
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, VenusItems.THERMAL_CLOTH_T2.get(), 2)
                .pattern("CWC")
                .pattern("BWB")
                .pattern("CWC")
                .define('C', AsteroidsItems.THERMAL_CLOTH.get())
                .define('W', VenusItems.THERMAL_FABRIC.get())
                .define('B', Items.BLAZE_POWDER)
                .unlockedBy("has_thermal_cloth", has(AsteroidsItems.THERMAL_CLOTH.get()))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "thermal_cloth_t2"));

        Item t2Cloth = VenusItems.THERMAL_CLOTH_T2.get();
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, VenusItems.THERMAL_HELMET_T2.get())
                .pattern("XXX").pattern("X X")
                .define('X', t2Cloth).unlockedBy("has_thermal_cloth_t2", has(t2Cloth))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "thermal_helmet_t2"));
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, VenusItems.THERMAL_CHESTPLATE_T2.get())
                .pattern("X X").pattern("XXX").pattern("XXX")
                .define('X', t2Cloth).unlockedBy("has_thermal_cloth_t2", has(t2Cloth))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "thermal_chestplate_t2"));
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, VenusItems.THERMAL_LEGGINGS_T2.get())
                .pattern("XXX").pattern("X X").pattern("X X")
                .define('X', t2Cloth).unlockedBy("has_thermal_cloth_t2", has(t2Cloth))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "thermal_leggings_t2"));
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, VenusItems.THERMAL_BOOTS_T2.get())
                .pattern("X X").pattern("X X")
                .define('X', t2Cloth).unlockedBy("has_thermal_cloth_t2", has(t2Cloth))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "thermal_boots_t2"));

        // Venus Endgame Machines & Gear
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, VenusItems.ATOMIC_BATTERY.get())
                .pattern("LRL")
                .pattern("TBT")
                .pattern("LRL")
                .define('L', VenusItems.INGOT_LEAD.get())
                .define('R', VenusItems.RADIOISOTOPE_CORE.get())
                .define('T', AsteroidsItems.COMPRESSED_TITANIUM.get())
                .define('B', GCItems.BATTERY.get())
                .unlockedBy("has_radioisotope_core", has(VenusItems.RADIOISOTOPE_CORE.get()))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "atomic_battery"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, VenusItems.VOLCANIC_PICKAXE.get())
                .pattern("TTT")
                .pattern(" D ")
                .pattern(" S ")
                .define('T', AsteroidsItems.COMPRESSED_TITANIUM.get())
                .define('D', MarsItems.DESH_STICK.get())
                .define('S', VenusItems.SOLAR_DUST.get())
                .unlockedBy("has_solar_dust", has(VenusItems.SOLAR_DUST.get()))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "volcanic_pickaxe"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, VenusBlocks.GEOTHERMAL_GENERATOR.get())
                .pattern("LWL")
                .pattern("ACA")
                .pattern("LPL")
                .define('L', VenusItems.INGOT_LEAD.get())
                .define('W', GCItems.WAFER_ADVANCED.get())
                .define('A', GCTags.Items.PLATES_ALUMINUM)
                .define('C', GCItems.COMPRESSED_BRONZE.get())
                .define('P', MarsItems.HEAVY_PLATING_T2.get())
                .unlockedBy("has_ingot_lead", has(VenusItems.INGOT_LEAD.get()))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "geothermal_generator"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, VenusBlocks.SOLAR_ARRAY_MODULE.get(), 2)
                .pattern("MMM")
                .pattern("LWL")
                .pattern("AAA")
                .define('M', VenusItems.SOLAR_MODULE_2.get())
                .define('L', VenusItems.INGOT_LEAD.get())
                .define('W', GCBlocks.ALUMINUM_WIRE.get())
                .define('A', GCTags.Items.PLATES_ALUMINUM)
                .unlockedBy("has_solar_module_2", has(VenusItems.SOLAR_MODULE_2.get()))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "solar_array_module"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, VenusBlocks.SOLAR_ARRAY_CONTROLLER.get())
                .pattern("LML")
                .pattern("TWT")
                .pattern("LPL")
                .define('L', VenusItems.INGOT_LEAD.get())
                .define('M', VenusItems.SOLAR_MODULE_2.get())
                .define('T', AsteroidsItems.COMPRESSED_TITANIUM.get())
                .define('W', GCItems.WAFER_ADVANCED.get())
                .define('P', AsteroidsItems.HEAVY_PLATING_T3.get())
                .unlockedBy("has_solar_module_2", has(VenusItems.SOLAR_MODULE_2.get()))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "solar_array_controller"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, VenusBlocks.LASER_TURRET.get())
                .pattern(" B ")
                .pattern("LWL")
                .pattern("TPT")
                .define('B', AsteroidsItems.BEAM_CORE.get())
                .define('L', VenusItems.INGOT_LEAD.get())
                .define('W', GCItems.WAFER_ADVANCED.get())
                .define('T', AsteroidsItems.COMPRESSED_TITANIUM.get())
                .define('P', AsteroidsItems.HEAVY_PLATING_T3.get())
                .unlockedBy("has_beam_core", has(AsteroidsItems.BEAM_CORE.get()))
                .save(output, Constants.rl(Constants.MOD_ID_PLANETS, "laser_turret"));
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
