/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars.datagen;

import java.util.Set;
import java.util.stream.Collectors;
import micdoodle8.mods.galacticraft.planets.mars.MarsBlocks;
import micdoodle8.mods.galacticraft.planets.mars.MarsItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.neoforged.neoforge.registries.DeferredHolder;

public class PlanetsBlockLootSubProvider extends BlockLootSubProvider {
    public PlanetsBlockLootSubProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        dropSelf(MarsBlocks.MARS_SURFACE_ROCK.get());
        dropSelf(MarsBlocks.MARS_SUBSURFACE_ROCK.get());
        add(MarsBlocks.MARS_STONE.get(), block -> createSingleItemTableWithSilkTouch(block, MarsBlocks.MARS_COBBLESTONE.get()));
        dropSelf(MarsBlocks.MARS_COBBLESTONE.get());
        dropSelf(MarsBlocks.MARS_DUNGEON_BRICK.get());

        dropSelf(MarsBlocks.ORE_COPPER_MARS.get());
        dropSelf(MarsBlocks.ORE_TIN_MARS.get());
        dropSelf(MarsBlocks.ORE_IRON_MARS.get());
        add(MarsBlocks.ORE_DESH_MARS.get(), block -> createOreDrop(block, MarsItems.DESH_RAW.get()));

        dropSelf(MarsBlocks.BLOCK_DESH.get());
        dropSelf(MarsBlocks.MARS_COBBLESTONE_STAIRS.get());
        dropSelf(MarsBlocks.MARS_BRICK_STAIRS.get());
        dropSelf(MarsBlocks.CAVERNOUS_VINE.get());
        dropSelf(MarsBlocks.CREEPER_EGG.get());
        dropSelf(MarsBlocks.TREASURE_CHEST_T2.get());

        dropSelf(MarsBlocks.TERRAFORMER.get());
        dropSelf(MarsBlocks.CRYOGENIC_CHAMBER.get());
        dropSelf(MarsBlocks.LAUNCH_CONTROLLER.get());
        dropSelf(MarsBlocks.GAS_LIQUEFIER.get());
        dropSelf(MarsBlocks.METHANE_SYNTHESIZER.get());
        dropSelf(MarsBlocks.WATER_ELECTROLYZER.get());
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return MarsBlocks.BLOCKS.getEntries().stream()
                .map(DeferredHolder::get)
                .filter(block -> !(block instanceof LiquidBlock)
                        && block != MarsBlocks.MARS_DUNGEON_SPAWNER.get())
                .collect(Collectors.toList());
    }
}
