/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.compat.jei;

import java.util.List;
import java.util.function.Function;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

/**
 * Reusable JEI {@link IRecipeCategory} for Galacticraft machines and NASA Workbench schematics.
 */
public final class SimpleMachineCategory<T> implements IRecipeCategory<T> {
    private static final int WIDTH = 152;
    private static final int HEIGHT = 64;

    private final RecipeType<T> recipeType;
    private final Component title;
    private final IDrawable background;
    private final IDrawable icon;
    private final Function<T, List<Ingredient>> inputsExtractor;
    private final Function<T, ItemStack> outputExtractor;

    public SimpleMachineCategory(
            IGuiHelper guiHelper,
            RecipeType<T> recipeType,
            Component title,
            ItemLike iconItem,
            Function<T, List<Ingredient>> inputsExtractor,
            Function<T, ItemStack> outputExtractor) {
        this.recipeType = recipeType;
        this.title = title;
        this.background = guiHelper.createBlankDrawable(WIDTH, HEIGHT);
        this.icon = guiHelper.createDrawableItemStack(new ItemStack(iconItem));
        this.inputsExtractor = inputsExtractor;
        this.outputExtractor = outputExtractor;
    }

    @Override
    public RecipeType<T> getRecipeType() {
        return recipeType;
    }

    @Override
    public Component getTitle() {
        return title;
    }

    @Override
    public int getWidth() {
        return WIDTH;
    }

    @Override
    public int getHeight() {
        return HEIGHT;
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, T recipe, IFocusGroup focuses) {
        List<Ingredient> inputs = inputsExtractor.apply(recipe);
        int cols = inputs.size() <= 3 ? inputs.size() : 3;
        for (int i = 0; i < inputs.size(); i++) {
            int col = i % Math.max(1, cols);
            int row = i / Math.max(1, cols);
            builder.addSlot(RecipeIngredientRole.INPUT, 8 + col * 18, 6 + row * 18)
                    .addIngredients(inputs.get(i));
        }
        builder.addSlot(RecipeIngredientRole.OUTPUT, 124, 24)
                .addItemStack(outputExtractor.apply(recipe));
    }

    @Override
    public void draw(T recipe, IRecipeSlotsView recipeSlotsView, GuiGraphics guiGraphics, double mouseX, double mouseY) {
        background.draw(guiGraphics);
        guiGraphics.fill(78, 30, 108, 33, 0xFF8B8B8B);
        guiGraphics.fill(102, 26, 106, 37, 0xFF8B8B8B);
        guiGraphics.fill(106, 28, 110, 35, 0xFF8B8B8B);
    }
}
