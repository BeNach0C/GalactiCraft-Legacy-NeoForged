/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core;

import micdoodle8.mods.galacticraft.core.recipe.CircuitFabricatorRecipe;
import micdoodle8.mods.galacticraft.core.recipe.CompressorRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class GCRecipes {
    public static final DeferredRegister<RecipeType<?>> RECIPE_TYPES =
            DeferredRegister.create(Registries.RECIPE_TYPE, Constants.MOD_ID_CORE);
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, Constants.MOD_ID_CORE);

    public static final DeferredHolder<RecipeType<?>, RecipeType<CompressorRecipe>> COMPRESSOR_TYPE =
            RECIPE_TYPES.register("compressor", () -> RecipeType.simple(Constants.rl("compressor")));
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<CompressorRecipe>> COMPRESSOR_SERIALIZER =
            RECIPE_SERIALIZERS.register("compressor", CompressorRecipe.Serializer::new);

    public static final DeferredHolder<RecipeType<?>, RecipeType<CircuitFabricatorRecipe>> CIRCUIT_FABRICATOR_TYPE =
            RECIPE_TYPES.register("circuit_fabricator", () -> RecipeType.simple(Constants.rl("circuit_fabricator")));
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<CircuitFabricatorRecipe>> CIRCUIT_FABRICATOR_SERIALIZER =
            RECIPE_SERIALIZERS.register("circuit_fabricator", CircuitFabricatorRecipe.Serializer::new);

    private GCRecipes() {
    }

    public static void register(IEventBus modEventBus) {
        RECIPE_TYPES.register(modEventBus);
        RECIPE_SERIALIZERS.register(modEventBus);
    }
}
