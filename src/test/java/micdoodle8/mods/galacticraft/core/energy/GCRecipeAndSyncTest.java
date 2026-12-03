/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.energy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import micdoodle8.mods.galacticraft.core.recipe.CompressorRecipe;
import net.minecraft.SharedConstants;
import net.minecraft.core.NonNullList;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.Ingredient;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

class GCRecipeAndSyncTest {
    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void energy32BitSplitRoundTripsAboveShortMax() {
        int[] samples = {0, 15_000, 30_000, 32_767, 32_768, 500_000, 2_500_000};
        for (int expected : samples) {
            int low = expected & 0xFFFF;
            int high = (expected >>> 16) & 0xFFFF;
            int reconstructed = ((high & 0xFFFF) << 16) | (low & 0xFFFF);
            assertEquals(expected, reconstructed);
        }
    }

    @Test
    void compressorRecipeMatchesShapelessInputs() {
        CompressorRecipe recipe = new CompressorRecipe(
                "compressor",
                new ItemStack(Items.IRON_BLOCK),
                NonNullList.of(Ingredient.EMPTY, Ingredient.of(Items.IRON_INGOT), Ingredient.of(Items.COAL)),
                200);

        CraftingInput valid = CraftingInput.of(3, 3, List.of(
                new ItemStack(Items.COAL), ItemStack.EMPTY, ItemStack.EMPTY,
                ItemStack.EMPTY, new ItemStack(Items.IRON_INGOT), ItemStack.EMPTY,
                ItemStack.EMPTY, ItemStack.EMPTY, ItemStack.EMPTY));
        assertTrue(recipe.matches(valid, null));

        CraftingInput wrongCount = CraftingInput.of(3, 3, List.of(
                new ItemStack(Items.COAL), ItemStack.EMPTY, ItemStack.EMPTY,
                ItemStack.EMPTY, ItemStack.EMPTY, ItemStack.EMPTY,
                ItemStack.EMPTY, ItemStack.EMPTY, ItemStack.EMPTY));
        assertFalse(recipe.matches(wrongCount, null));
    }
}
