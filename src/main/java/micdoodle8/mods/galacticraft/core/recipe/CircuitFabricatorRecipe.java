/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import micdoodle8.mods.galacticraft.core.GCRecipes;
import micdoodle8.mods.galacticraft.core.GCTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.Tags;

/**
 * 5-slot Circuit Fabricator recipe:
 * [0]=Diamond, [1]=Silicon, [2]=Silicon, [3]=Redstone, [4]=Recipe-specific extra ingredient.
 */
public class CircuitFabricatorRecipe implements Recipe<RecipeInput> {
    private final String group;
    private final Ingredient extraIngredient;
    private final ItemStack result;
    private final int processTime;
    private final NonNullList<Ingredient> ingredients;

    public CircuitFabricatorRecipe(String group, Ingredient extraIngredient, ItemStack result, int processTime) {
        this.group = group;
        this.extraIngredient = extraIngredient;
        this.result = result;
        this.processTime = processTime;
        this.ingredients = NonNullList.of(
                Ingredient.EMPTY,
                Ingredient.of(Tags.Items.GEMS_DIAMOND),
                Ingredient.of(GCTags.Items.SILICON),
                Ingredient.of(GCTags.Items.SILICON),
                Ingredient.of(Tags.Items.DUSTS_REDSTONE),
                extraIngredient);
    }

    @Override
    public boolean matches(RecipeInput input, Level level) {
        if (input.size() < 5) {
            return false;
        }
        for (int i = 0; i < 5; i++) {
            if (!ingredients.get(i).test(input.getItem(i))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public ItemStack assemble(RecipeInput input, HolderLookup.Provider registries) {
        return result.copy();
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return true;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries) {
        return result;
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        return ingredients;
    }

    @Override
    public String getGroup() {
        return group;
    }

    public Ingredient getExtraIngredient() {
        return extraIngredient;
    }

    public int getProcessTime() {
        return processTime;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return GCRecipes.CIRCUIT_FABRICATOR_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return GCRecipes.CIRCUIT_FABRICATOR_TYPE.get();
    }

    public static final class Serializer implements RecipeSerializer<CircuitFabricatorRecipe> {
        public static final MapCodec<CircuitFabricatorRecipe> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                Codec.STRING.optionalFieldOf("group", "").forGetter(CircuitFabricatorRecipe::getGroup),
                Ingredient.CODEC_NONEMPTY.fieldOf("ingredient").forGetter(CircuitFabricatorRecipe::getExtraIngredient),
                ItemStack.STRICT_CODEC.fieldOf("result").forGetter(r -> r.result),
                Codec.INT.optionalFieldOf("process_time", 300).forGetter(CircuitFabricatorRecipe::getProcessTime)
        ).apply(instance, CircuitFabricatorRecipe::new));

        public static final StreamCodec<RegistryFriendlyByteBuf, CircuitFabricatorRecipe> STREAM_CODEC = StreamCodec.of(
                (buf, recipe) -> {
                    buf.writeUtf(recipe.getGroup());
                    Ingredient.CONTENTS_STREAM_CODEC.encode(buf, recipe.getExtraIngredient());
                    ItemStack.STREAM_CODEC.encode(buf, recipe.result);
                    buf.writeVarInt(recipe.getProcessTime());
                },
                buf -> new CircuitFabricatorRecipe(
                        buf.readUtf(),
                        Ingredient.CONTENTS_STREAM_CODEC.decode(buf),
                        ItemStack.STREAM_CODEC.decode(buf),
                        buf.readVarInt()));

        @Override
        public MapCodec<CircuitFabricatorRecipe> codec() {
            return CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, CircuitFabricatorRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }
}
