/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars.datagen;

import java.util.concurrent.CompletableFuture;
import micdoodle8.mods.galacticraft.core.Constants;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = Constants.MOD_ID_PLANETS)
public final class PlanetsDataGenerators {
    private PlanetsDataGenerators() {
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        generator.addProvider(event.includeClient(), new PlanetsBlockStateProvider(packOutput, existingFileHelper));
        generator.addProvider(event.includeClient(), new PlanetsItemModelProvider(packOutput, existingFileHelper));

        generator.addProvider(event.includeServer(), new PlanetsBlockTagsProvider(packOutput, lookupProvider, existingFileHelper));
        generator.addProvider(event.includeServer(), named("Loot Tables: " + Constants.MOD_ID_PLANETS,
                new PlanetsLootTableProvider(packOutput, lookupProvider)));
        generator.addProvider(event.includeServer(), named("Recipes: " + Constants.MOD_ID_PLANETS,
                new PlanetsRecipeProvider(packOutput, lookupProvider)));
        generator.addProvider(event.includeServer(), named("Registries: " + Constants.MOD_ID_PLANETS,
                new MarsWorldgenProvider(packOutput, lookupProvider)));
    }

    private static DataProvider named(String name, DataProvider delegate) {
        return new DataProvider() {
            @Override
            public CompletableFuture<?> run(CachedOutput output) {
                return delegate.run(output);
            }

            @Override
            public String getName() {
                return name;
            }
        };
    }
}
