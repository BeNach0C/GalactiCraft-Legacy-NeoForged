/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import micdoodle8.mods.galacticraft.core.GCRecipes;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.player.StackedContents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

public record CompressorRecipe(
        String group,
        ItemStack result,
        NonNullList<Ingredient> ingredients,
        int processTime) implements Recipe<CraftingInput> {

    @Override
    public boolean matches(CraftingInput input, Level level) {
        StackedContents stacked = new StackedContents();
        int nonEmptyCount = 0;
        for (int i = 0; i < input.size(); i++) {
            ItemStack stack = input.getItem(i);
            if (!stack.isEmpty()) {
                nonEmptyCount++;
                stacked.accountStack(stack, 1);
            }
        }
        return nonEmptyCount == ingredients.size() && stacked.canCraft(this, null);
    }

    @Override
    public ItemStack assemble(CraftingInput input, HolderLookup.Provider registries) {
        return result.copy();
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= ingredients.size();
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

    @Override
    public RecipeSerializer<?> getSerializer() {
        return GCRecipes.COMPRESSOR_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return GCRecipes.COMPRESSOR_TYPE.get();
    }

    public static final class Serializer implements RecipeSerializer<CompressorRecipe> {
        public static final MapCodec<CompressorRecipe> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                Codec.STRING.optionalFieldOf("group", "").forGetter(CompressorRecipe::group),
                ItemStack.STRICT_CODEC.fieldOf("result").forGetter(CompressorRecipe::result),
                Ingredient.CODEC_NONEMPTY.listOf().fieldOf("ingredients").flatXmap(
                        list -> {
                            if (list.isEmpty() || list.size() > 9) {
                                return DataResult.error(() -> "Compressor recipe requires 1..9 ingredients");
                            }
                            NonNullList<Ingredient> nnl = NonNullList.create();
                            nnl.addAll(list);
                            return DataResult.success(nnl);
                        },
                        DataResult::success
                ).forGetter(CompressorRecipe::ingredients),
                Codec.INT.optionalFieldOf("process_time", 200).forGetter(CompressorRecipe::processTime)
        ).apply(instance, CompressorRecipe::new));

        public static final StreamCodec<RegistryFriendlyByteBuf, CompressorRecipe> STREAM_CODEC = StreamCodec.of(
                (buf, recipe) -> {
                    buf.writeUtf(recipe.group());
                    ItemStack.STREAM_CODEC.encode(buf, recipe.result());
                    buf.writeVarInt(recipe.ingredients().size());
                    for (Ingredient ing : recipe.ingredients()) {
                        Ingredient.CONTENTS_STREAM_CODEC.encode(buf, ing);
                    }
                    buf.writeVarInt(recipe.processTime());
                },
                buf -> {
                    String group = buf.readUtf();
                    ItemStack result = ItemStack.STREAM_CODEC.decode(buf);
                    int size = buf.readVarInt();
                    NonNullList<Ingredient> ingredients = NonNullList.withSize(size, Ingredient.EMPTY);
                    for (int i = 0; i < size; i++) {
                        ingredients.set(i, Ingredient.CONTENTS_STREAM_CODEC.decode(buf));
                    }
                    int time = buf.readVarInt();
                    return new CompressorRecipe(group, result, ingredients, time);
                });

        @Override
        public MapCodec<CompressorRecipe> codec() {
            return CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, CompressorRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }
}
