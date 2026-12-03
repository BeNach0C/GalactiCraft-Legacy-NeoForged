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
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;

public class GCRecipeProvider extends RecipeProvider {
    public GCRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {
        // Smelting + Blasting
        oreSmeltingAndBlasting(output, List.of(GCBlocks.ORE_COPPER.get()), GCItems.INGOT_COPPER.get(), 0.7F, "ingot_copper");
        oreSmeltingAndBlasting(output, List.of(GCBlocks.ORE_TIN.get()), GCItems.INGOT_TIN.get(), 0.7F, "ingot_tin");
        oreSmeltingAndBlasting(output, List.of(GCBlocks.ORE_ALUMINUM.get()), GCItems.INGOT_ALUMINUM.get(), 0.7F, "ingot_aluminum");
        oreSmeltingAndBlasting(output, List.of(GCItems.METEORIC_IRON_RAW.get()), GCItems.METEORIC_IRON_INGOT.get(), 1.0F, "meteoric_iron_ingot");

        // 9 <-> 1 Storage Blocks
        nineBlockStorageRecipes(output, RecipeCategory.MISC, GCItems.INGOT_COPPER.get(), RecipeCategory.BUILDING_BLOCKS, GCBlocks.BLOCK_COPPER.get(),
                Constants.MOD_ID_CORE + ":block_copper_gc", null, Constants.MOD_ID_CORE + ":ingot_copper_from_block", null);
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
