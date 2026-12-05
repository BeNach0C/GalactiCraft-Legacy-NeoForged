/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.datagen;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.GCBlocks;
import micdoodle8.mods.galacticraft.core.GCItems;
import micdoodle8.mods.galacticraft.core.GCTags;
import micdoodle8.mods.galacticraft.core.recipe.CircuitFabricatorRecipe;
import micdoodle8.mods.galacticraft.core.recipe.CompressorRecipe;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;

public class GCRecipeProvider extends RecipeProvider {
    public GCRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {
        // Smelting + Blasting
        oreSmeltingAndBlasting(output, List.of(GCBlocks.ORE_COPPER_MOON.get()), Items.COPPER_INGOT, 0.7F, "ingot_copper");
        oreSmeltingAndBlasting(output, List.of(GCBlocks.ORE_TIN.get(), GCBlocks.ORE_TIN_MOON.get()), GCItems.INGOT_TIN.get(), 0.7F, "ingot_tin");
        oreSmeltingAndBlasting(output, List.of(GCBlocks.ORE_ALUMINUM.get()), GCItems.INGOT_ALUMINUM.get(), 0.7F, "ingot_aluminum");
        oreSmeltingAndBlasting(output, List.of(GCItems.METEORIC_IRON_RAW.get()), GCItems.METEORIC_IRON_INGOT.get(), 1.0F, "meteoric_iron_ingot");

        // 9 <-> 1 Storage Blocks
        nineBlockStorageRecipes(output, RecipeCategory.MISC, GCItems.INGOT_TIN.get(), RecipeCategory.BUILDING_BLOCKS, GCBlocks.BLOCK_TIN.get(),
                Constants.MOD_ID_CORE + ":block_tin_gc", null, Constants.MOD_ID_CORE + ":ingot_tin_from_block", null);
        nineBlockStorageRecipes(output, RecipeCategory.MISC, GCItems.INGOT_ALUMINUM.get(), RecipeCategory.BUILDING_BLOCKS, GCBlocks.BLOCK_ALUMINUM.get(),
                Constants.MOD_ID_CORE + ":block_aluminum_gc", null, Constants.MOD_ID_CORE + ":ingot_aluminum_from_block", null);
        nineBlockStorageRecipes(output, RecipeCategory.MISC, GCItems.METEORIC_IRON_INGOT.get(), RecipeCategory.BUILDING_BLOCKS, GCBlocks.BLOCK_METEORIC_IRON.get(),
                Constants.MOD_ID_CORE + ":block_meteoric_iron_gc", null, Constants.MOD_ID_CORE + ":meteoric_iron_ingot_from_block", null);
        nineBlockStorageRecipes(output, RecipeCategory.MISC, GCItems.RAW_SILICON.get(), RecipeCategory.BUILDING_BLOCKS, GCBlocks.BLOCK_SILICON.get(),
                Constants.MOD_ID_CORE + ":block_silicon_gc", null, Constants.MOD_ID_CORE + ":raw_silicon_from_block", null);

        // Tin Decoration Blocks
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, GCBlocks.DECO_BLOCK_0.get(), 4)
                .pattern("XX ")
                .pattern("XXY")
                .define('X', Tags.Items.STONES)
                .define('Y', GCTags.Items.PLATES_TIN)
                .unlockedBy("has_compressed_tin", has(GCTags.Items.PLATES_TIN))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, GCBlocks.DECO_BLOCK_1.get(), 4)
                .pattern("XX ")
                .pattern("XX ")
                .pattern(" Y ")
                .define('X', Tags.Items.STONES)
                .define('Y', GCTags.Items.PLATES_TIN)
                .unlockedBy("has_compressed_tin", has(GCTags.Items.PLATES_TIN))
                .save(output);

        // Stairs, Slabs, Walls
        stairBuilder(GCBlocks.TIN_STAIRS_1.get(), Ingredient.of(GCBlocks.DECO_BLOCK_0.get()))
                .unlockedBy("has_deco_block_0", has(GCBlocks.DECO_BLOCK_0.get())).save(output);
        stairBuilder(GCBlocks.TIN_STAIRS_2.get(), Ingredient.of(GCBlocks.DECO_BLOCK_1.get()))
                .unlockedBy("has_deco_block_1", has(GCBlocks.DECO_BLOCK_1.get())).save(output);

        slab(output, RecipeCategory.BUILDING_BLOCKS, GCBlocks.TIN_SLAB_1.get(), GCBlocks.DECO_BLOCK_0.get());
        slab(output, RecipeCategory.BUILDING_BLOCKS, GCBlocks.TIN_SLAB_2.get(), GCBlocks.DECO_BLOCK_1.get());

        wall(output, RecipeCategory.BUILDING_BLOCKS, GCBlocks.TIN_WALL_1.get(), GCBlocks.DECO_BLOCK_0.get());
        wall(output, RecipeCategory.BUILDING_BLOCKS, GCBlocks.TIN_WALL_2.get(), GCBlocks.DECO_BLOCK_1.get());

        // Glowstone Torch
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, GCBlocks.GLOWSTONE_TORCH_ITEM.get(), 4)
                .pattern("Y")
                .pattern("X")
                .define('X', Tags.Items.RODS_WOODEN)
                .define('Y', Tags.Items.DUSTS_GLOWSTONE)
                .unlockedBy("has_glowstone", has(Tags.Items.DUSTS_GLOWSTONE))
                .save(output);

        // Canisters, Canvas, Flag Pole, Wrench
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCItems.CANISTER_TIN.get(), 2)
                .pattern("X X")
                .pattern("X X")
                .pattern("XXX")
                .define('X', GCTags.Items.INGOTS_TIN)
                .unlockedBy("has_tin_ingot", has(GCTags.Items.INGOTS_TIN))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCItems.CANISTER_COPPER.get(), 2)
                .pattern("X X")
                .pattern("X X")
                .pattern("XXX")
                .define('X', GCTags.Items.INGOTS_COPPER)
                .unlockedBy("has_copper_ingot", has(GCTags.Items.INGOTS_COPPER))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCItems.EMPTY_LIQUID_CANISTER.get())
                .pattern("W")
                .pattern("D")
                .pattern("C")
                .define('W', Blocks.BLACK_WOOL)
                .define('D', GCBlocks.DECO_BLOCK_0.get())
                .define('C', GCItems.CANISTER_TIN.get())
                .unlockedBy("has_canister_tin", has(GCItems.CANISTER_TIN.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCItems.CANVAS.get())
                .pattern(" XY")
                .pattern("XXX")
                .pattern("YX ")
                .define('X', Tags.Items.STRINGS)
                .define('Y', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_string", has(Tags.Items.STRINGS))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCItems.FLAG_POLE.get(), 2)
                .pattern("X")
                .pattern("X")
                .pattern("X")
                .define('X', GCTags.Items.PLATES_STEEL)
                .unlockedBy("has_compressed_steel", has(GCTags.Items.PLATES_STEEL))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, GCItems.WRENCH.get())
                .pattern("  Y")
                .pattern(" X ")
                .pattern("X  ")
                .define('X', GCTags.Items.PLATES_BRONZE)
                .define('Y', GCTags.Items.PLATES_STEEL)
                .unlockedBy("has_compressed_steel", has(GCTags.Items.PLATES_STEEL))
                .save(output);

        // Heavy-Duty Steel Tools
        steelTools(output);

        // Heavy-Duty Steel Armor
        steelArmor(output);

        // Space Glass (clear & vanilla & strong basic crafting)
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, GCBlocks.SPACE_GLASS_VANILLA.get(), 1)
                .requires(Tags.Items.GLASS_BLOCKS)
                .requires(GCTags.Items.PLATES_TIN)
                .unlockedBy("has_compressed_tin", has(GCTags.Items.PLATES_TIN))
                .save(output);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, GCBlocks.SPACE_GLASS_CLEAR.get(), 1)
                .requires(GCBlocks.SPACE_GLASS_VANILLA.get())
                .requires(GCTags.Items.SILICON)
                .unlockedBy("has_silicon", has(GCTags.Items.SILICON))
                .save(output);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, GCBlocks.SPACE_GLASS_STRONG.get(), 1)
                .requires(GCBlocks.SPACE_GLASS_CLEAR.get())
                .requires(GCTags.Items.PLATES_ALUMINUM)
                .unlockedBy("has_compressed_aluminum", has(GCTags.Items.PLATES_ALUMINUM))
                .save(output);

        // Phase 2 Components, Wires & Machines
        phase2CraftingRecipes(output);

        // Phase 2 Compressor & Circuit Fabricator Recipes
        compressorRecipes(output);
        circuitFabricatorRecipes(output);
    }

    private void phase2CraftingRecipes(RecipeOutput output) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCItems.SOLAR_MODULE_0.get(), 2)
                .pattern("GGG")
                .pattern("WWW")
                .pattern("AAA")
                .define('G', Tags.Items.GLASS_BLOCKS)
                .define('W', GCItems.WAFER_SOLAR.get())
                .define('A', GCBlocks.ALUMINUM_WIRE.get())
                .unlockedBy("has_wafer_solar", has(GCItems.WAFER_SOLAR.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCItems.SOLAR_MODULE_1.get())
                .pattern("MMM")
                .pattern("WMW")
                .pattern("MMM")
                .define('M', GCItems.SOLAR_MODULE_0.get())
                .define('W', GCItems.WAFER_BASIC.get())
                .unlockedBy("has_solar_module_0", has(GCItems.SOLAR_MODULE_0.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, GCItems.BATTERY.get())
                .pattern(" C ")
                .pattern("CRC")
                .pattern("CCC")
                .define('C', GCTags.Items.PLATES_TIN)
                .define('R', Tags.Items.DUSTS_REDSTONE)
                .unlockedBy("has_compressed_tin", has(GCTags.Items.PLATES_TIN))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, GCBlocks.ALUMINUM_WIRE.get(), 6)
                .pattern("WWW")
                .pattern("AAA")
                .pattern("WWW")
                .define('W', Blocks.WHITE_WOOL)
                .define('A', GCTags.Items.INGOTS_ALUMINUM)
                .unlockedBy("has_aluminum_ingot", has(GCTags.Items.INGOTS_ALUMINUM))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, GCBlocks.ALUMINUM_WIRE_HEAVY.get(), 2)
                .pattern(" W ")
                .pattern("AAA")
                .pattern(" W ")
                .define('W', GCBlocks.ALUMINUM_WIRE.get())
                .define('A', GCTags.Items.PLATES_ALUMINUM)
                .unlockedBy("has_aluminum_wire", has(GCBlocks.ALUMINUM_WIRE.get()))
                .save(output);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.REDSTONE, GCBlocks.ALUMINUM_WIRE_SWITCH.get())
                .requires(GCBlocks.ALUMINUM_WIRE.get())
                .requires(Items.LEVER)
                .unlockedBy("has_aluminum_wire", has(GCBlocks.ALUMINUM_WIRE.get()))
                .save(output);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.REDSTONE, GCBlocks.ALUMINUM_WIRE_SWITCH_HEAVY.get())
                .requires(GCBlocks.ALUMINUM_WIRE_HEAVY.get())
                .requires(Items.LEVER)
                .unlockedBy("has_aluminum_wire_heavy", has(GCBlocks.ALUMINUM_WIRE_HEAVY.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCBlocks.COAL_GENERATOR.get())
                .pattern("CCC")
                .pattern("AFA")
                .pattern("CWC")
                .define('C', GCTags.Items.INGOTS_COPPER)
                .define('A', GCTags.Items.INGOTS_ALUMINUM)
                .define('F', Blocks.FURNACE)
                .define('W', GCBlocks.ALUMINUM_WIRE.get())
                .unlockedBy("has_aluminum_ingot", has(GCTags.Items.INGOTS_ALUMINUM))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCBlocks.COMPRESSOR.get())
                .pattern("IAI")
                .pattern("ICI")
                .pattern("IWI")
                .define('I', GCTags.Items.INGOTS_ALUMINUM)
                .define('A', Blocks.ANVIL)
                .define('C', GCTags.Items.INGOTS_COPPER)
                .define('W', GCItems.WAFER_BASIC.get())
                .unlockedBy("has_wafer_basic", has(GCItems.WAFER_BASIC.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCBlocks.ELECTRIC_COMPRESSOR.get())
                .pattern("STS")
                .pattern("TAT")
                .pattern("SWS")
                .define('S', GCTags.Items.PLATES_STEEL)
                .define('T', GCTags.Items.PLATES_TIN)
                .define('A', GCBlocks.COMPRESSOR.get())
                .define('W', GCItems.WAFER_ADVANCED.get())
                .unlockedBy("has_wafer_advanced", has(GCItems.WAFER_ADVANCED.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCBlocks.SOLAR_BASIC.get())
                .pattern("SSS")
                .pattern("APA")
                .pattern("TWT")
                .define('S', GCTags.Items.PLATES_STEEL)
                .define('A', GCBlocks.ALUMINUM_WIRE.get())
                .define('P', GCItems.SOLAR_MODULE_1.get())
                .define('T', GCItems.FLAG_POLE.get())
                .define('W', GCItems.WAFER_BASIC.get())
                .unlockedBy("has_solar_module_1", has(GCItems.SOLAR_MODULE_1.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCBlocks.SOLAR_ADVANCED.get())
                .pattern("SSS")
                .pattern("APA")
                .pattern("TWT")
                .define('S', GCTags.Items.PLATES_STEEL)
                .define('A', GCBlocks.ALUMINUM_WIRE_HEAVY.get())
                .define('P', GCBlocks.SOLAR_BASIC.get())
                .define('T', GCItems.FLAG_POLE.get())
                .define('W', GCItems.WAFER_ADVANCED.get())
                .unlockedBy("has_solar_basic", has(GCBlocks.SOLAR_BASIC.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCBlocks.ENERGY_STORAGE_MODULE.get())
                .pattern("SSS")
                .pattern("BBB")
                .pattern("SSS")
                .define('S', GCTags.Items.PLATES_STEEL)
                .define('B', GCItems.BATTERY.get())
                .unlockedBy("has_battery", has(GCItems.BATTERY.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCBlocks.ENERGY_STORAGE_CLUSTER.get())
                .pattern("MFM")
                .pattern("MWM")
                .pattern("MHM")
                .define('M', GCBlocks.ENERGY_STORAGE_MODULE.get())
                .define('F', Tags.Items.GEMS_DIAMOND)
                .define('W', GCItems.WAFER_ADVANCED.get())
                .define('H', GCBlocks.ALUMINUM_WIRE_HEAVY.get())
                .unlockedBy("has_energy_storage_module", has(GCBlocks.ENERGY_STORAGE_MODULE.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCBlocks.ELECTRIC_FURNACE.get())
                .pattern("SSS")
                .pattern("SFS")
                .pattern("CWC")
                .define('S', GCTags.Items.PLATES_STEEL)
                .define('F', Blocks.FURNACE)
                .define('C', GCBlocks.ALUMINUM_WIRE.get())
                .define('W', GCItems.WAFER_BASIC.get())
                .unlockedBy("has_wafer_basic", has(GCItems.WAFER_BASIC.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCBlocks.ELECTRIC_ARC_FURNACE.get())
                .pattern("MFM")
                .pattern("MWM")
                .pattern("SSS")
                .define('M', GCTags.Items.PLATES_METEORIC_IRON)
                .define('F', GCBlocks.ELECTRIC_FURNACE.get())
                .define('W', GCItems.WAFER_ADVANCED.get())
                .define('S', GCTags.Items.PLATES_STEEL)
                .unlockedBy("has_electric_furnace", has(GCBlocks.ELECTRIC_FURNACE.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCBlocks.CIRCUIT_FABRICATOR.get())
                .pattern("ABA")
                .pattern("SLS")
                .pattern("TWT")
                .define('A', GCTags.Items.PLATES_ALUMINUM)
                .define('B', Items.STONE_BUTTON)
                .define('S', Blocks.FURNACE)
                .define('L', Items.LEVER)
                .define('T', Items.REDSTONE_TORCH)
                .define('W', GCBlocks.ALUMINUM_WIRE.get())
                .unlockedBy("has_aluminum_plate", has(GCTags.Items.PLATES_ALUMINUM))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCBlocks.REFINERY.get())
                .pattern(" S ")
                .pattern("SCS")
                .pattern("SFS")
                .define('S', GCTags.Items.PLATES_STEEL)
                .define('C', GCItems.CANISTER_COPPER.get())
                .define('F', Blocks.FURNACE)
                .unlockedBy("has_compressed_steel", has(GCTags.Items.PLATES_STEEL))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCBlocks.FUEL_LOADER.get())
                .pattern("UUU")
                .pattern("UCU")
                .pattern("TWT")
                .define('U', GCTags.Items.PLATES_COPPER)
                .define('C', GCItems.CANISTER_TIN.get())
                .define('T', GCTags.Items.PLATES_TIN)
                .define('W', GCItems.WAFER_BASIC.get())
                .unlockedBy("has_wafer_basic", has(GCItems.WAFER_BASIC.get()))
                .save(output);

        phase3OxygenRecipes(output);
    }

    private void phase3OxygenRecipes(RecipeOutput output) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCBlocks.OXYGEN_PIPE.get(), 6)
                .pattern("GGG")
                .pattern("   ")
                .pattern("GGG")
                .define('G', Tags.Items.GLASS_PANES)
                .unlockedBy("has_glass_pane", has(Tags.Items.GLASS_PANES))
                .save(output);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, GCBlocks.OXYGEN_PIPE_PULL.get())
                .requires(GCBlocks.OXYGEN_PIPE.get())
                .requires(GCItems.AIR_FAN.get())
                .unlockedBy("has_oxygen_pipe", has(GCBlocks.OXYGEN_PIPE.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, GCItems.OXYGEN_MASK.get())
                .pattern("GGG")
                .pattern("GHG")
                .pattern("GGG")
                .define('G', Tags.Items.GLASS_BLOCKS)
                .define('H', Items.IRON_HELMET)
                .unlockedBy("has_iron_helmet", has(Items.IRON_HELMET))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCItems.OXYGEN_CONCENTRATOR.get())
                .pattern("STS")
                .pattern("TVT")
                .pattern("SCS")
                .define('S', GCTags.Items.PLATES_STEEL)
                .define('T', GCTags.Items.PLATES_TIN)
                .define('V', GCItems.AIR_VENT.get())
                .define('C', GCItems.CANISTER_TIN.get())
                .unlockedBy("has_air_vent", has(GCItems.AIR_VENT.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, GCItems.OXYGEN_GEAR.get())
                .pattern(" P ")
                .pattern("PPP")
                .pattern("PCP")
                .define('P', GCBlocks.OXYGEN_PIPE.get())
                .define('C', GCItems.OXYGEN_CONCENTRATOR.get())
                .unlockedBy("has_oxygen_concentrator", has(GCItems.OXYGEN_CONCENTRATOR.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, GCItems.OXYGEN_TANK_LIGHT.get())
                .pattern("C  ")
                .pattern("T  ")
                .define('C', GCTags.Items.PLATES_COPPER)
                .define('T', GCItems.CANISTER_TIN.get())
                .unlockedBy("has_canister_tin", has(GCItems.CANISTER_TIN.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, GCItems.OXYGEN_TANK_MEDIUM.get())
                .pattern("TT ")
                .pattern("SS ")
                .pattern("TT ")
                .define('T', GCItems.OXYGEN_TANK_LIGHT.get())
                .define('S', GCTags.Items.PLATES_STEEL)
                .unlockedBy("has_oxygen_tank_light", has(GCItems.OXYGEN_TANK_LIGHT.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, GCItems.OXYGEN_TANK_HEAVY.get())
                .pattern("TT ")
                .pattern("SS ")
                .pattern("TT ")
                .define('T', GCItems.OXYGEN_TANK_MEDIUM.get())
                .define('S', GCTags.Items.PLATES_STEEL)
                .unlockedBy("has_oxygen_tank_medium", has(GCItems.OXYGEN_TANK_MEDIUM.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, GCItems.PARACHUTE_PLAIN.get())
                .pattern("CCC")
                .pattern("S S")
                .pattern(" S ")
                .define('C', GCItems.CANVAS.get())
                .define('S', Tags.Items.STRINGS)
                .unlockedBy("has_canvas", has(GCItems.CANVAS.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCBlocks.OXYGEN_COLLECTOR.get())
                .pattern("SSS")
                .pattern("FVC")
                .pattern("ATA")
                .define('S', GCTags.Items.PLATES_STEEL)
                .define('F', GCItems.AIR_FAN.get())
                .define('V', GCItems.AIR_VENT.get())
                .define('C', GCItems.OXYGEN_CONCENTRATOR.get())
                .define('A', GCTags.Items.PLATES_ALUMINUM)
                .define('T', GCTags.Items.PLATES_TIN)
                .unlockedBy("has_oxygen_concentrator", has(GCItems.OXYGEN_CONCENTRATOR.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCBlocks.OXYGEN_COMPRESSOR.get())
                .pattern("SAS")
                .pattern("ACA")
                .pattern("SBS")
                .define('S', GCTags.Items.PLATES_STEEL)
                .define('A', GCTags.Items.PLATES_ALUMINUM)
                .define('C', GCItems.OXYGEN_CONCENTRATOR.get())
                .define('B', GCItems.OXYGEN_TANK_LIGHT.get())
                .unlockedBy("has_oxygen_concentrator", has(GCItems.OXYGEN_CONCENTRATOR.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCBlocks.OXYGEN_DECOMPRESSOR.get())
                .pattern("SFS")
                .pattern("ACA")
                .pattern("SBS")
                .define('S', GCTags.Items.PLATES_STEEL)
                .define('F', GCItems.AIR_FAN.get())
                .define('A', GCTags.Items.PLATES_ALUMINUM)
                .define('C', GCItems.OXYGEN_CONCENTRATOR.get())
                .define('B', Items.REDSTONE_TORCH)
                .unlockedBy("has_oxygen_concentrator", has(GCItems.OXYGEN_CONCENTRATOR.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCBlocks.OXYGEN_STORAGE_MODULE.get())
                .pattern("SSS")
                .pattern("TTT")
                .pattern("SSS")
                .define('S', GCTags.Items.PLATES_STEEL)
                .define('T', GCItems.OXYGEN_TANK_HEAVY.get())
                .unlockedBy("has_oxygen_tank_heavy", has(GCItems.OXYGEN_TANK_HEAVY.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCBlocks.OXYGEN_DISTRIBUTOR.get())
                .pattern("SFS")
                .pattern("VCV")
                .pattern("SFS")
                .define('S', GCTags.Items.PLATES_STEEL)
                .define('F', GCItems.AIR_FAN.get())
                .define('V', GCItems.AIR_VENT.get())
                .define('C', GCItems.OXYGEN_CONCENTRATOR.get())
                .unlockedBy("has_oxygen_concentrator", has(GCItems.OXYGEN_CONCENTRATOR.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCBlocks.OXYGEN_SEALER.get())
                .pattern("AFA")
                .pattern("VCV")
                .pattern("SSS")
                .define('A', GCTags.Items.PLATES_ALUMINUM)
                .define('F', GCItems.AIR_FAN.get())
                .define('V', GCItems.AIR_VENT.get())
                .define('C', GCItems.OXYGEN_CONCENTRATOR.get())
                .define('S', GCTags.Items.PLATES_STEEL)
                .unlockedBy("has_oxygen_concentrator", has(GCItems.OXYGEN_CONCENTRATOR.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, GCBlocks.OXYGEN_DETECTOR.get())
                .pattern("SSS")
                .pattern("SRS")
                .pattern("TVT")
                .define('S', GCTags.Items.PLATES_STEEL)
                .define('R', Tags.Items.DUSTS_REDSTONE)
                .define('T', GCTags.Items.PLATES_TIN)
                .define('V', GCItems.AIR_VENT.get())
                .unlockedBy("has_air_vent", has(GCItems.AIR_VENT.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, GCBlocks.AIR_LOCK_FRAME.get(), 4)
                .pattern("AAA")
                .pattern("SCS")
                .pattern("AAA")
                .define('A', GCTags.Items.PLATES_ALUMINUM)
                .define('S', GCTags.Items.PLATES_STEEL)
                .define('C', GCItems.OXYGEN_CONCENTRATOR.get())
                .unlockedBy("has_oxygen_concentrator", has(GCItems.OXYGEN_CONCENTRATOR.get()))
                .save(output);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.REDSTONE, GCBlocks.AIR_LOCK_CONTROLLER.get())
                .requires(GCBlocks.AIR_LOCK_FRAME.get())
                .requires(GCItems.WAFER_BASIC.get())
                .unlockedBy("has_air_lock_frame", has(GCBlocks.AIR_LOCK_FRAME.get()))
                .save(output);

        // Phase 4 Rocket Parts, Pads, NASA Workbench & Cheeseburger
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCItems.NOSE_CONE.get())
                .pattern(" T ")
                .pattern("P P")
                .pattern("P P")
                .define('T', Blocks.REDSTONE_TORCH)
                .define('P', GCItems.HEAVY_PLATING_T1.get())
                .unlockedBy("has_heavy_plating", has(GCItems.HEAVY_PLATING_T1.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCItems.ROCKET_FINS.get())
                .pattern(" S ")
                .pattern("PSP")
                .pattern("P P")
                .define('S', GCTags.Items.PLATES_STEEL)
                .define('P', GCItems.HEAVY_PLATING_T1.get())
                .unlockedBy("has_heavy_plating", has(GCItems.HEAVY_PLATING_T1.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCItems.ROCKET_ENGINE_T1.get())
                .pattern(" B ")
                .pattern("PFP")
                .pattern("PVV")
                .define('B', Items.FLINT_AND_STEEL)
                .define('P', GCItems.HEAVY_PLATING_T1.get())
                .define('F', GCItems.CANISTER_TIN.get())
                .define('V', GCItems.AIR_VENT.get())
                .unlockedBy("has_heavy_plating", has(GCItems.HEAVY_PLATING_T1.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCItems.ROCKET_BOOSTER_T1.get())
                .pattern("MFM")
                .pattern("PWP")
                .pattern("PVP")
                .define('M', GCTags.Items.PLATES_METEORIC_IRON)
                .define('F', GCItems.FUEL_CANISTER.get())
                .define('P', GCItems.HEAVY_PLATING_T1.get())
                .define('W', Items.FLINT_AND_STEEL)
                .define('V', GCItems.AIR_VENT.get())
                .unlockedBy("has_heavy_plating", has(GCItems.HEAVY_PLATING_T1.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCBlocks.LANDING_PAD.get(), 9)
                .pattern("CCC")
                .pattern("III")
                .define('C', GCTags.Items.PLATES_IRON)
                .define('I', Items.IRON_BLOCK)
                .unlockedBy("has_compressed_iron", has(GCTags.Items.PLATES_IRON))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCBlocks.BUGGY_PAD.get(), 9)
                .pattern("CCC")
                .pattern("SSS")
                .define('C', GCTags.Items.PLATES_STEEL)
                .define('S', Items.IRON_BLOCK)
                .unlockedBy("has_compressed_steel", has(GCTags.Items.PLATES_STEEL))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCBlocks.NASA_WORKBENCH.get())
                .pattern("SWS")
                .pattern("LCL")
                .pattern("SRS")
                .define('S', GCTags.Items.PLATES_STEEL)
                .define('W', GCItems.WAFER_ADVANCED.get())
                .define('L', Items.LEVER)
                .define('C', Blocks.CRAFTING_TABLE)
                .define('R', Items.REDSTONE_TORCH)
                .unlockedBy("has_wafer_advanced", has(GCItems.WAFER_ADVANCED.get()))
                .save(output);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, GCItems.CHEESEBURGER.get())
                .requires(Items.BREAD)
                .requires(Items.COOKED_BEEF)
                .requires(GCItems.CHEESE_SLICE.get())
                .unlockedBy("has_cheese_slice", has(GCItems.CHEESE_SLICE.get()))
                .save(output);

        // Phase 5 Spin Thruster
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, GCBlocks.SPIN_THRUSTER.get())
                .pattern("YWZ")
                .pattern("PXP")
                .define('Y', GCItems.FUEL_CANISTER.get())
                .define('W', GCItems.WAFER_ADVANCED.get())
                .define('Z', GCItems.ROCKET_ENGINE_T1.get())
                .define('P', GCTags.Items.PLATES_STEEL)
                .define('X', GCTags.Items.INGOTS_METEORIC_IRON)
                .unlockedBy("has_rocket_engine_t1", has(GCItems.ROCKET_ENGINE_T1.get()))
                .save(output);

        // Phase 6 Dungeon Finder
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, GCItems.DUNGEON_FINDER.get())
                .pattern(" P ")
                .pattern("WCW")
                .pattern(" P ")
                .define('P', GCTags.Items.PLATES_STEEL)
                .define('W', GCItems.WAFER_ADVANCED.get())
                .define('C', Items.COMPASS)
                .unlockedBy("has_wafer_advanced", has(GCItems.WAFER_ADVANCED.get()))
                .save(output);
    }

    private void compressorRecipes(RecipeOutput output) {
        addCompressor(output, "compressed_copper", new ItemStack(GCItems.COMPRESSED_COPPER.get()),
                Ingredient.of(GCTags.Items.INGOTS_COPPER), Ingredient.of(GCTags.Items.INGOTS_COPPER));
        addCompressor(output, "compressed_tin", new ItemStack(GCItems.COMPRESSED_TIN.get()),
                Ingredient.of(GCTags.Items.INGOTS_TIN), Ingredient.of(GCTags.Items.INGOTS_TIN));
        addCompressor(output, "compressed_aluminum", new ItemStack(GCItems.COMPRESSED_ALUMINUM.get()),
                Ingredient.of(GCTags.Items.INGOTS_ALUMINUM), Ingredient.of(GCTags.Items.INGOTS_ALUMINUM));
        addCompressor(output, "compressed_iron", new ItemStack(GCItems.COMPRESSED_IRON.get()),
                Ingredient.of(Tags.Items.INGOTS_IRON), Ingredient.of(Tags.Items.INGOTS_IRON));
        addCompressor(output, "compressed_steel", new ItemStack(GCItems.COMPRESSED_STEEL.get()),
                Ingredient.of(Items.COAL), Ingredient.of(GCTags.Items.PLATES_IRON), Ingredient.of(Items.COAL));
        addCompressor(output, "compressed_steel_charcoal", new ItemStack(GCItems.COMPRESSED_STEEL.get()),
                Ingredient.of(Items.CHARCOAL), Ingredient.of(GCTags.Items.PLATES_IRON), Ingredient.of(Items.CHARCOAL));
        addCompressor(output, "compressed_steel_coal_block", new ItemStack(GCItems.COMPRESSED_STEEL.get()),
                Ingredient.of(Items.COAL_BLOCK), Ingredient.of(GCTags.Items.PLATES_IRON));
        addCompressor(output, "compressed_bronze", new ItemStack(GCItems.COMPRESSED_BRONZE.get()),
                Ingredient.of(GCTags.Items.PLATES_COPPER), Ingredient.of(GCTags.Items.PLATES_TIN));
        addCompressor(output, "compressed_meteoric_iron", new ItemStack(GCItems.COMPRESSED_METEORIC_IRON.get()),
                Ingredient.of(GCTags.Items.INGOTS_METEORIC_IRON));
        addCompressor(output, "heavy_plating_t1", new ItemStack(GCItems.HEAVY_PLATING_T1.get()),
                Ingredient.of(GCTags.Items.PLATES_STEEL),
                Ingredient.of(GCTags.Items.PLATES_STEEL),
                Ingredient.of(GCTags.Items.PLATES_ALUMINUM),
                Ingredient.of(GCTags.Items.PLATES_ALUMINUM),
                Ingredient.of(GCTags.Items.PLATES_BRONZE),
                Ingredient.of(GCTags.Items.PLATES_BRONZE));
    }

    private void addCompressor(RecipeOutput output, String name, ItemStack result, Ingredient... ingredients) {
        NonNullList<Ingredient> list = NonNullList.of(Ingredient.EMPTY, ingredients);
        output.accept(Constants.rl("compressor/" + name), new CompressorRecipe("compressor", result, list, 200), null);
    }

    private void circuitFabricatorRecipes(RecipeOutput output) {
        output.accept(
                Constants.rl("circuit_fabricator/wafer_basic"),
                new CircuitFabricatorRecipe("circuit_fabricator", Ingredient.of(Items.REDSTONE_TORCH), new ItemStack(GCItems.WAFER_BASIC.get(), 3), 300),
                null);
        output.accept(
                Constants.rl("circuit_fabricator/wafer_advanced"),
                new CircuitFabricatorRecipe("circuit_fabricator", Ingredient.of(Items.REPEATER), new ItemStack(GCItems.WAFER_ADVANCED.get(), 1), 300),
                null);
        output.accept(
                Constants.rl("circuit_fabricator/wafer_solar"),
                new CircuitFabricatorRecipe("circuit_fabricator", Ingredient.of(Tags.Items.GEMS_LAPIS), new ItemStack(GCItems.WAFER_SOLAR.get(), 9), 300),
                null);
    }

    private void steelTools(RecipeOutput output) {
        TagKey<Item> steel = GCTags.Items.PLATES_STEEL;
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, GCItems.STEEL_PICKAXE.get())
                .pattern("XXX").pattern(" Y ").pattern(" Y ")
                .define('X', steel).define('Y', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_compressed_steel", has(steel)).save(output);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, GCItems.STEEL_AXE.get())
                .pattern("XX").pattern("XY").pattern(" Y")
                .define('X', steel).define('Y', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_compressed_steel", has(steel)).save(output);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, GCItems.STEEL_SHOVEL.get())
                .pattern("X").pattern("Y").pattern("Y")
                .define('X', steel).define('Y', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_compressed_steel", has(steel)).save(output);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, GCItems.STEEL_HOE.get())
                .pattern("XX").pattern(" Y").pattern(" Y")
                .define('X', steel).define('Y', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_compressed_steel", has(steel)).save(output);
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, GCItems.STEEL_SWORD.get())
                .pattern("X").pattern("X").pattern("Y")
                .define('X', steel).define('Y', Tags.Items.RODS_WOODEN)
                .unlockedBy("has_compressed_steel", has(steel)).save(output);
    }

    private void steelArmor(RecipeOutput output) {
        TagKey<Item> steel = GCTags.Items.PLATES_STEEL;
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, GCItems.STEEL_HELMET.get())
                .pattern("XXX").pattern("X X")
                .define('X', steel).unlockedBy("has_compressed_steel", has(steel)).save(output);
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, GCItems.STEEL_CHESTPLATE.get())
                .pattern("X X").pattern("XXX").pattern("XXX")
                .define('X', steel).unlockedBy("has_compressed_steel", has(steel)).save(output);
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, GCItems.STEEL_LEGGINGS.get())
                .pattern("XXX").pattern("X X").pattern("X X")
                .define('X', steel).unlockedBy("has_compressed_steel", has(steel)).save(output);
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, GCItems.STEEL_BOOTS.get())
                .pattern("X X").pattern("X X")
                .define('X', steel).unlockedBy("has_compressed_steel", has(steel)).save(output);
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
                    .save(output, Constants.rl(getItemName(result) + "_from_smelting_" + getItemName(input)));
            SimpleCookingRecipeBuilder.blasting(Ingredient.of(input), RecipeCategory.MISC, result, xp, 100)
                    .group(group)
                    .unlockedBy(getHasName(input), has(input))
                    .save(output, Constants.rl(getItemName(result) + "_from_blasting_" + getItemName(input)));
        }
    }
}
