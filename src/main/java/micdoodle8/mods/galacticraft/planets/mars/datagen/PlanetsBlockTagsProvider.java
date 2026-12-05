/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars.datagen;

import java.util.concurrent.CompletableFuture;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.planets.asteroids.AsteroidsBlocks;
import micdoodle8.mods.galacticraft.planets.mars.MarsBlocks;
import micdoodle8.mods.galacticraft.planets.venus.VenusBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

public class PlanetsBlockTagsProvider extends BlockTagsProvider {
    public PlanetsBlockTagsProvider(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> lookupProvider,
            @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, Constants.MOD_ID_PLANETS, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(
                MarsBlocks.MARS_SURFACE_ROCK.get(),
                MarsBlocks.MARS_SUBSURFACE_ROCK.get(),
                MarsBlocks.MARS_STONE.get(),
                MarsBlocks.MARS_COBBLESTONE.get(),
                MarsBlocks.MARS_DUNGEON_BRICK.get(),
                MarsBlocks.ORE_COPPER_MARS.get(),
                MarsBlocks.ORE_TIN_MARS.get(),
                MarsBlocks.ORE_IRON_MARS.get(),
                MarsBlocks.ORE_DESH_MARS.get(),
                MarsBlocks.BLOCK_DESH.get(),
                MarsBlocks.MARS_COBBLESTONE_STAIRS.get(),
                MarsBlocks.MARS_BRICK_STAIRS.get(),
                MarsBlocks.CREEPER_EGG.get(),
                MarsBlocks.TREASURE_CHEST_T2.get(),
                MarsBlocks.TERRAFORMER.get(),
                MarsBlocks.CRYOGENIC_CHAMBER.get(),
                MarsBlocks.LAUNCH_CONTROLLER.get(),
                MarsBlocks.GAS_LIQUEFIER.get(),
                MarsBlocks.METHANE_SYNTHESIZER.get(),
                MarsBlocks.WATER_ELECTROLYZER.get(),
                AsteroidsBlocks.ASTEROID_ROCK_0.get(),
                AsteroidsBlocks.ASTEROID_ROCK_1.get(),
                AsteroidsBlocks.ASTEROID_ROCK_2.get(),
                AsteroidsBlocks.ORE_ALUMINUM_ASTEROIDS.get(),
                AsteroidsBlocks.ORE_ILMENITE.get(),
                AsteroidsBlocks.ORE_IRON_ASTEROIDS.get(),
                AsteroidsBlocks.BLOCK_TITANIUM.get(),
                AsteroidsBlocks.DENSE_ICE.get(),
                AsteroidsBlocks.WALKWAY.get(),
                AsteroidsBlocks.BEAM_REFLECTOR.get(),
                AsteroidsBlocks.BEAM_RECEIVER.get(),
                AsteroidsBlocks.SHORT_RANGE_TELEPAD.get(),
                AsteroidsBlocks.MINER_BASE.get(),
                VenusBlocks.VENUS_ROCK_0.get(),
                VenusBlocks.VENUS_ROCK_1.get(),
                VenusBlocks.VENUS_ROCK_2.get(),
                VenusBlocks.VENUS_ROCK_3.get(),
                VenusBlocks.VENUS_ROCK_SCORCHED.get(),
                VenusBlocks.DUNGEON_BRICK_VENUS_1.get(),
                VenusBlocks.DUNGEON_BRICK_VENUS_2.get(),
                VenusBlocks.ORE_ALUMINUM_VENUS.get(),
                VenusBlocks.ORE_COPPER_VENUS.get(),
                VenusBlocks.ORE_GALENA.get(),
                VenusBlocks.ORE_QUARTZ_VENUS.get(),
                VenusBlocks.ORE_SILICON_VENUS.get(),
                VenusBlocks.ORE_TIN_VENUS.get(),
                VenusBlocks.ORE_SOLAR.get(),
                VenusBlocks.BLOCK_LEAD.get(),
                VenusBlocks.SPOUT.get(),
                VenusBlocks.CRASHED_PROBE.get(),
                VenusBlocks.GEOTHERMAL_GENERATOR.get(),
                VenusBlocks.SOLAR_ARRAY_MODULE.get(),
                VenusBlocks.SOLAR_ARRAY_CONTROLLER.get(),
                VenusBlocks.LASER_TURRET.get(),
                VenusBlocks.TREASURE_CHEST_T3.get());

        tag(BlockTags.NEEDS_STONE_TOOL).add(
                MarsBlocks.ORE_COPPER_MARS.get(),
                MarsBlocks.ORE_TIN_MARS.get(),
                MarsBlocks.ORE_IRON_MARS.get(),
                AsteroidsBlocks.ORE_ALUMINUM_ASTEROIDS.get(),
                AsteroidsBlocks.ORE_IRON_ASTEROIDS.get(),
                VenusBlocks.ORE_ALUMINUM_VENUS.get(),
                VenusBlocks.ORE_COPPER_VENUS.get(),
                VenusBlocks.ORE_TIN_VENUS.get());

        tag(BlockTags.NEEDS_IRON_TOOL).add(
                MarsBlocks.ORE_DESH_MARS.get(),
                MarsBlocks.BLOCK_DESH.get(),
                AsteroidsBlocks.ORE_ILMENITE.get(),
                AsteroidsBlocks.BLOCK_TITANIUM.get(),
                VenusBlocks.ORE_GALENA.get(),
                VenusBlocks.ORE_QUARTZ_VENUS.get(),
                VenusBlocks.ORE_SILICON_VENUS.get(),
                VenusBlocks.ORE_SOLAR.get(),
                VenusBlocks.BLOCK_LEAD.get());

        tag(BlockTags.CLIMBABLE).add(MarsBlocks.CAVERNOUS_VINE.get());

        tag(BlockTags.OVERWORLD_CARVER_REPLACEABLES).add(
                MarsBlocks.MARS_STONE.get(),
                MarsBlocks.MARS_SUBSURFACE_ROCK.get(),
                MarsBlocks.MARS_SURFACE_ROCK.get(),
                VenusBlocks.VENUS_ROCK_0.get(),
                VenusBlocks.VENUS_ROCK_1.get(),
                VenusBlocks.VENUS_ROCK_2.get(),
                VenusBlocks.VENUS_ROCK_3.get(),
                VenusBlocks.VENUS_ROCK_SCORCHED.get());
    }
}
