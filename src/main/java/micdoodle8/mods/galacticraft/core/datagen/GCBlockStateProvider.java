/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.datagen;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.GCBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

public class GCBlockStateProvider extends BlockStateProvider {
    public GCBlockStateProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Constants.MOD_ID_CORE, existingFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        simpleCube(GCBlocks.DECO_BLOCK_0, "deco_block");
        cubeBottomTopBlock(GCBlocks.DECO_BLOCK_1, "deco_block_side", "deco_block", "deco_block_up");
        simpleCube(GCBlocks.ORE_COPPER, "ore_copper");
    }

    protected void simpleCube(DeferredBlock<? extends Block> block, String textureName) {
        ModelFile model = models().cubeAll(block.getId().getPath(), Constants.rl("block/" + textureName));
        simpleBlockWithItem(block.get(), model);
    }

    protected void cubeBottomTopBlock(DeferredBlock<? extends Block> block, String side, String bottom, String top) {
        ModelFile model = models().cubeBottomTop(
                block.getId().getPath(),
                Constants.rl("block/" + side),
                Constants.rl("block/" + bottom),
                Constants.rl("block/" + top));
        simpleBlockWithItem(block.get(), model);
    }
}
