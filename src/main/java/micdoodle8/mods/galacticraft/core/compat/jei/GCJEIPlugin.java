/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.compat.jei;

import java.util.List;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.GCBlocks;
import micdoodle8.mods.galacticraft.core.GCItems;
import micdoodle8.mods.galacticraft.core.GCRecipes;
import micdoodle8.mods.galacticraft.core.client.gui.CircuitFabricatorScreen;
import micdoodle8.mods.galacticraft.core.client.gui.ElectricCompressorScreen;
import micdoodle8.mods.galacticraft.core.client.gui.IngotCompressorScreen;
import micdoodle8.mods.galacticraft.core.client.gui.NasaWorkbenchScreen;
import micdoodle8.mods.galacticraft.core.client.gui.OxygenCompressorScreen;
import micdoodle8.mods.galacticraft.core.client.gui.RefineryScreen;
import micdoodle8.mods.galacticraft.core.compat.jei.GCJEIRecipeTypes.SimpleDisplay;
import micdoodle8.mods.galacticraft.planets.asteroids.AsteroidsBlocks;
import micdoodle8.mods.galacticraft.planets.asteroids.AsteroidsItems;
import micdoodle8.mods.galacticraft.planets.mars.MarsBlocks;
import micdoodle8.mods.galacticraft.planets.mars.MarsItems;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;

/**
 * JEI plugin for Galacticraft Legacy (12 recipe categories, catalysts, and GUI click areas).
 */
@JeiPlugin
public class GCJEIPlugin implements IModPlugin {
    @Override
    public ResourceLocation getPluginUid() {
        return Constants.rl("jei_plugin");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        IGuiHelper gui = registration.getJeiHelpers().getGuiHelper();
        registration.addRecipeCategories(
                new SimpleMachineCategory<>(
                        gui,
                        GCJEIRecipeTypes.COMPRESSOR,
                        Component.translatable("tile.machine.7.name"),
                        GCBlocks.COMPRESSOR.get(),
                        r -> r.ingredients(),
                        r -> r.result()),
                new SimpleMachineCategory<>(
                        gui,
                        GCJEIRecipeTypes.CIRCUIT_FABRICATOR,
                        Component.translatable("tile.machine2.5.name"),
                        GCBlocks.CIRCUIT_FABRICATOR.get(),
                        r -> r.getIngredients(),
                        r -> r.getResultItem(null)),
                new SimpleMachineCategory<>(
                        gui,
                        GCJEIRecipeTypes.REFINERY,
                        Component.translatable("tile.refinery.name"),
                        GCBlocks.REFINERY.get(),
                        SimpleDisplay::inputs,
                        SimpleDisplay::output),
                new SimpleMachineCategory<>(
                        gui,
                        GCJEIRecipeTypes.OXYGEN_COMPRESSOR,
                        Component.translatable("tile.oxygen_compressor.0.name"),
                        GCBlocks.OXYGEN_COMPRESSOR.get(),
                        SimpleDisplay::inputs,
                        SimpleDisplay::output),
                new SimpleMachineCategory<>(
                        gui,
                        GCJEIRecipeTypes.TIER_1_ROCKET,
                        Component.translatable("item.spaceship.name"),
                        GCBlocks.NASA_WORKBENCH.get(),
                        SimpleDisplay::inputs,
                        SimpleDisplay::output),
                new SimpleMachineCategory<>(
                        gui,
                        GCJEIRecipeTypes.MOON_BUGGY,
                        Component.translatable("item.buggy.name"),
                        GCBlocks.NASA_WORKBENCH.get(),
                        SimpleDisplay::inputs,
                        SimpleDisplay::output),
                new SimpleMachineCategory<>(
                        gui,
                        GCJEIRecipeTypes.TIER_2_ROCKET,
                        Component.translatable("item.spaceship_t2.name"),
                        GCBlocks.NASA_WORKBENCH.get(),
                        SimpleDisplay::inputs,
                        SimpleDisplay::output),
                new SimpleMachineCategory<>(
                        gui,
                        GCJEIRecipeTypes.CARGO_ROCKET,
                        Component.translatable("item.cargo_rocket.name"),
                        GCBlocks.NASA_WORKBENCH.get(),
                        SimpleDisplay::inputs,
                        SimpleDisplay::output),
                new SimpleMachineCategory<>(
                        gui,
                        GCJEIRecipeTypes.TIER_3_ROCKET,
                        Component.translatable("item.spaceship_t3.name"),
                        GCBlocks.NASA_WORKBENCH.get(),
                        SimpleDisplay::inputs,
                        SimpleDisplay::output),
                new SimpleMachineCategory<>(
                        gui,
                        GCJEIRecipeTypes.ASTRO_MINER,
                        Component.translatable("item.astro_miner.name"),
                        GCBlocks.NASA_WORKBENCH.get(),
                        SimpleDisplay::inputs,
                        SimpleDisplay::output),
                new SimpleMachineCategory<>(
                        gui,
                        GCJEIRecipeTypes.GAS_LIQUEFIER,
                        Component.translatable("tile.mars_machine.4.name"),
                        MarsBlocks.GAS_LIQUEFIER.get(),
                        SimpleDisplay::inputs,
                        SimpleDisplay::output),
                new SimpleMachineCategory<>(
                        gui,
                        GCJEIRecipeTypes.METHANE_SYNTHESIZER,
                        Component.translatable("tile.mars_machine.5.name"),
                        MarsBlocks.METHANE_SYNTHESIZER.get(),
                        SimpleDisplay::inputs,
                        SimpleDisplay::output)
        );
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        if (Minecraft.getInstance().level == null) {
            return;
        }
        RecipeManager rm = Minecraft.getInstance().level.getRecipeManager();
        registration.addRecipes(
                GCJEIRecipeTypes.COMPRESSOR,
                rm.getAllRecipesFor(GCRecipes.COMPRESSOR_TYPE.get()).stream().map(RecipeHolder::value).toList());
        registration.addRecipes(
                GCJEIRecipeTypes.CIRCUIT_FABRICATOR,
                rm.getAllRecipesFor(GCRecipes.CIRCUIT_FABRICATOR_TYPE.get()).stream().map(RecipeHolder::value).toList());

        registration.addRecipes(GCJEIRecipeTypes.REFINERY, List.of(
                new SimpleDisplay(
                        List.of(Ingredient.of(GCItems.BUCKET_OIL.get())),
                        new ItemStack(GCItems.BUCKET_FUEL.get()))));
        registration.addRecipes(GCJEIRecipeTypes.OXYGEN_COMPRESSOR, List.of(
                new SimpleDisplay(
                        List.of(Ingredient.of(GCItems.OXYGEN_TANK_LIGHT.get())),
                        new ItemStack(GCItems.OXYGEN_TANK_LIGHT.get())),
                new SimpleDisplay(
                        List.of(Ingredient.of(GCItems.OXYGEN_TANK_MEDIUM.get())),
                        new ItemStack(GCItems.OXYGEN_TANK_MEDIUM.get())),
                new SimpleDisplay(
                        List.of(Ingredient.of(GCItems.OXYGEN_TANK_HEAVY.get())),
                        new ItemStack(GCItems.OXYGEN_TANK_HEAVY.get()))));

        registration.addRecipes(GCJEIRecipeTypes.TIER_1_ROCKET, List.of(
                new SimpleDisplay(
                        List.of(
                                Ingredient.of(GCItems.NOSE_CONE.get()),
                                Ingredient.of(GCItems.HEAVY_PLATING_T1.get()),
                                Ingredient.of(GCItems.ROCKET_ENGINE_T1.get()),
                                Ingredient.of(GCItems.ROCKET_FINS.get())),
                        new ItemStack(GCItems.ROCKET_T1.get()))));
        registration.addRecipes(GCJEIRecipeTypes.MOON_BUGGY, List.of(
                new SimpleDisplay(
                        List.of(
                                Ingredient.of(GCItems.BUGGY_SEAT.get()),
                                Ingredient.of(GCItems.BUGGY_WHEEL.get()),
                                Ingredient.of(GCItems.HEAVY_PLATING_T1.get())),
                        new ItemStack(GCItems.BUGGY.get()))));
        registration.addRecipes(GCJEIRecipeTypes.TIER_2_ROCKET, List.of(
                new SimpleDisplay(
                        List.of(
                                Ingredient.of(GCItems.NOSE_CONE.get()),
                                Ingredient.of(MarsItems.COMPRESSED_DESH.get()),
                                Ingredient.of(GCItems.ROCKET_ENGINE_T1.get()),
                                Ingredient.of(GCItems.ROCKET_FINS.get())),
                        new ItemStack(MarsItems.ROCKET_T2.get()))));
        registration.addRecipes(GCJEIRecipeTypes.CARGO_ROCKET, List.of(
                new SimpleDisplay(
                        List.of(
                                Ingredient.of(GCItems.NOSE_CONE.get()),
                                Ingredient.of(MarsItems.COMPRESSED_DESH.get()),
                                Ingredient.of(GCItems.ROCKET_ENGINE_T1.get())),
                        new ItemStack(MarsItems.CARGO_ROCKET.get()))));
        registration.addRecipes(GCJEIRecipeTypes.TIER_3_ROCKET, List.of(
                new SimpleDisplay(
                        List.of(
                                Ingredient.of(GCItems.NOSE_CONE.get()),
                                Ingredient.of(AsteroidsItems.COMPRESSED_TITANIUM.get()),
                                Ingredient.of(GCItems.ROCKET_ENGINE_T1.get()),
                                Ingredient.of(GCItems.ROCKET_FINS.get())),
                        new ItemStack(AsteroidsItems.ROCKET_T3.get()))));
        registration.addRecipes(GCJEIRecipeTypes.ASTRO_MINER, List.of(
                new SimpleDisplay(
                        List.of(
                                Ingredient.of(AsteroidsItems.COMPRESSED_TITANIUM.get()),
                                Ingredient.of(GCItems.WAFER_ADVANCED.get()),
                                Ingredient.of(AsteroidsBlocks.BEAM_RECEIVER.get())),
                        new ItemStack(AsteroidsItems.ASTRO_MINER.get()))));
        registration.addRecipes(GCJEIRecipeTypes.GAS_LIQUEFIER, List.of(
                new SimpleDisplay(
                        List.of(Ingredient.of(GCItems.CANISTER_TIN.get())),
                        new ItemStack(MarsItems.BUCKET_METHANE.get()))));
        registration.addRecipes(GCJEIRecipeTypes.METHANE_SYNTHESIZER, List.of(
                new SimpleDisplay(
                        List.of(Ingredient.of(GCItems.CANISTER_TIN.get())),
                        new ItemStack(GCItems.BUCKET_FUEL.get()))));
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalyst(new ItemStack(GCBlocks.COMPRESSOR.get()), GCJEIRecipeTypes.COMPRESSOR);
        registration.addRecipeCatalyst(new ItemStack(GCBlocks.ELECTRIC_COMPRESSOR.get()), GCJEIRecipeTypes.COMPRESSOR);
        registration.addRecipeCatalyst(new ItemStack(GCBlocks.CIRCUIT_FABRICATOR.get()), GCJEIRecipeTypes.CIRCUIT_FABRICATOR);
        registration.addRecipeCatalyst(new ItemStack(GCBlocks.REFINERY.get()), GCJEIRecipeTypes.REFINERY);
        registration.addRecipeCatalyst(new ItemStack(GCBlocks.OXYGEN_COMPRESSOR.get()), GCJEIRecipeTypes.OXYGEN_COMPRESSOR);
        registration.addRecipeCatalyst(new ItemStack(GCBlocks.NASA_WORKBENCH.get()),
                GCJEIRecipeTypes.TIER_1_ROCKET,
                GCJEIRecipeTypes.MOON_BUGGY,
                GCJEIRecipeTypes.TIER_2_ROCKET,
                GCJEIRecipeTypes.CARGO_ROCKET,
                GCJEIRecipeTypes.TIER_3_ROCKET,
                GCJEIRecipeTypes.ASTRO_MINER);
        registration.addRecipeCatalyst(new ItemStack(MarsBlocks.GAS_LIQUEFIER.get()), GCJEIRecipeTypes.GAS_LIQUEFIER);
        registration.addRecipeCatalyst(new ItemStack(MarsBlocks.METHANE_SYNTHESIZER.get()), GCJEIRecipeTypes.METHANE_SYNTHESIZER);
    }

    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration registration) {
        registration.addRecipeClickArea(IngotCompressorScreen.class, 78, 36, 24, 16, GCJEIRecipeTypes.COMPRESSOR);
        registration.addRecipeClickArea(ElectricCompressorScreen.class, 78, 36, 24, 16, GCJEIRecipeTypes.COMPRESSOR);
        registration.addRecipeClickArea(CircuitFabricatorScreen.class, 78, 36, 24, 16, GCJEIRecipeTypes.CIRCUIT_FABRICATOR);
        registration.addRecipeClickArea(RefineryScreen.class, 78, 36, 24, 16, GCJEIRecipeTypes.REFINERY);
        registration.addRecipeClickArea(OxygenCompressorScreen.class, 78, 36, 24, 16, GCJEIRecipeTypes.OXYGEN_COMPRESSOR);
        registration.addRecipeClickArea(NasaWorkbenchScreen.class, 110, 48, 20, 20, GCJEIRecipeTypes.TIER_1_ROCKET);
    }
}
