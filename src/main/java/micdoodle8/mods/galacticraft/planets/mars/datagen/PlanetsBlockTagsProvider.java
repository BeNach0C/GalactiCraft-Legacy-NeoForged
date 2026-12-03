/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars.datagen;

import java.util.concurrent.CompletableFuture;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.planets.mars.MarsBlocks;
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
                MarsBlocks.WATER_ELECTROLYZER.get());

        tag(BlockTags.NEEDS_STONE_TOOL).add(
                MarsBlocks.ORE_COPPER_MARS.get(),
                MarsBlocks.ORE_TIN_MARS.get(),
                MarsBlocks.ORE_IRON_MARS.get());

        tag(BlockTags.NEEDS_IRON_TOOL).add(
                MarsBlocks.ORE_DESH_MARS.get(),
                MarsBlocks.BLOCK_DESH.get());

        tag(BlockTags.CLIMBABLE).add(MarsBlocks.CAVERNOUS_VINE.get());
    }
}
