/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.compat.jei;

import java.util.List;
import mezz.jei.api.recipe.RecipeType;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.recipe.CircuitFabricatorRecipe;
import micdoodle8.mods.galacticraft.core.recipe.CompressorRecipe;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

/**
 * JEI {@link RecipeType} definitions for all 12 Galacticraft Legacy machine and workbench categories.
 */
public final class GCJEIRecipeTypes {
    public record SimpleDisplay(List<Ingredient> inputs, ItemStack output) {
    }

    public static final RecipeType<CompressorRecipe> COMPRESSOR =
            RecipeType.create(Constants.MOD_ID_CORE, "ingot_compressor", CompressorRecipe.class);
    public static final RecipeType<CircuitFabricatorRecipe> CIRCUIT_FABRICATOR =
            RecipeType.create(Constants.MOD_ID_CORE, "circuit_fabricator", CircuitFabricatorRecipe.class);

    public static final RecipeType<SimpleDisplay> REFINERY =
            RecipeType.create(Constants.MOD_ID_CORE, "refinery", SimpleDisplay.class);
    public static final RecipeType<SimpleDisplay> OXYGEN_COMPRESSOR =
            RecipeType.create(Constants.MOD_ID_CORE, "oxygen_compressor", SimpleDisplay.class);
    public static final RecipeType<SimpleDisplay> TIER_1_ROCKET =
            RecipeType.create(Constants.MOD_ID_CORE, "rocket_t1", SimpleDisplay.class);
    public static final RecipeType<SimpleDisplay> MOON_BUGGY =
            RecipeType.create(Constants.MOD_ID_CORE, "buggy", SimpleDisplay.class);
    public static final RecipeType<SimpleDisplay> TIER_2_ROCKET =
            RecipeType.create(Constants.MOD_ID_CORE, "rocket_t2", SimpleDisplay.class);
    public static final RecipeType<SimpleDisplay> CARGO_ROCKET =
            RecipeType.create(Constants.MOD_ID_CORE, "cargo_rocket", SimpleDisplay.class);
    public static final RecipeType<SimpleDisplay> TIER_3_ROCKET =
            RecipeType.create(Constants.MOD_ID_CORE, "rocket_t3", SimpleDisplay.class);
    public static final RecipeType<SimpleDisplay> ASTRO_MINER =
            RecipeType.create(Constants.MOD_ID_CORE, "astro_miner", SimpleDisplay.class);
    public static final RecipeType<SimpleDisplay> GAS_LIQUEFIER =
            RecipeType.create(Constants.MOD_ID_CORE, "gas_liquefier", SimpleDisplay.class);
    public static final RecipeType<SimpleDisplay> METHANE_SYNTHESIZER =
            RecipeType.create(Constants.MOD_ID_CORE, "methane_synthesizer", SimpleDisplay.class);

    private GCJEIRecipeTypes() {
    }
}
