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
import net.minecraft.resources.ResourceLocation;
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
        ResourceLocation deco0Tex = Constants.rl("block/deco_block");
        ResourceLocation deco1Side = Constants.rl("block/deco_block_side");
        ResourceLocation deco1Up = Constants.rl("block/deco_block_up");

        simpleCube(GCBlocks.DECO_BLOCK_0, "deco_block");
        cubeBottomTopBlock(GCBlocks.DECO_BLOCK_1, "deco_block_side", "deco_block", "deco_block_up");

        simpleCube(GCBlocks.ORE_COPPER, "ore_copper");
        simpleCube(GCBlocks.ORE_TIN, "ore_tin");
        simpleCube(GCBlocks.ORE_ALUMINUM, "ore_aluminum");
        simpleCube(GCBlocks.ORE_SILICON, "ore_silicon");

        simpleCube(GCBlocks.BLOCK_COPPER, "block_copper");
        simpleCube(GCBlocks.BLOCK_TIN, "block_tin");
        simpleCube(GCBlocks.BLOCK_ALUMINUM, "block_aluminum");
        simpleCube(GCBlocks.BLOCK_METEORIC_IRON, "block_meteoric_iron");
        simpleCube(GCBlocks.BLOCK_SILICON, "block_silicon");

        // Stairs
        stairsBlock(GCBlocks.TIN_STAIRS_1.get(), deco0Tex);
        itemModels().stairs("tin_stairs_1", deco0Tex, deco0Tex, deco0Tex);
        stairsBlock(GCBlocks.TIN_STAIRS_2.get(), deco1Side, deco0Tex, deco1Up);
        itemModels().stairs("tin_stairs_2", deco1Side, deco0Tex, deco1Up);

        // Slabs
        slabBlock(GCBlocks.TIN_SLAB_1.get(), Constants.rl("block/deco_block_0"), deco0Tex);
        itemModels().slab("tin_slab_1", deco0Tex, deco0Tex, deco0Tex);
        slabBlock(GCBlocks.TIN_SLAB_2.get(), Constants.rl("block/deco_block_1"), deco1Side, deco0Tex, deco1Up);
        itemModels().slab("tin_slab_2", deco1Side, deco0Tex, deco1Up);

        // Walls
        wallBlock(GCBlocks.TIN_WALL_1.get(), deco0Tex);
        itemModels().wallInventory("tin_wall_1", deco0Tex);
        wallBlock(GCBlocks.TIN_WALL_2.get(), deco1Side);
        itemModels().wallInventory("tin_wall_2", deco1Side);

        // Space glass
        translucentCube(GCBlocks.SPACE_GLASS_CLEAR, "space_glass_clear");
        translucentCube(GCBlocks.SPACE_GLASS_VANILLA, "space_glass_vanilla");
        translucentCube(GCBlocks.SPACE_GLASS_STRONG, "space_glass_strong");
        translucentCube(GCBlocks.SPACE_GLASS_CLEAR_TIN, "space_glass_clear");
        translucentCube(GCBlocks.SPACE_GLASS_VANILLA_TIN, "space_glass_vanilla");
        translucentCube(GCBlocks.SPACE_GLASS_STRONG_TIN, "space_glass_strong");

        // Glowstone torch
        ModelFile torchModel = models().torch("glowstone_torch", Constants.rl("block/glowstone_torch")).renderType("cutout");
        ModelFile wallTorchModel = models().torchWall("glowstone_wall_torch", Constants.rl("block/glowstone_torch")).renderType("cutout");
        simpleBlock(GCBlocks.GLOWSTONE_TORCH.get(), torchModel);
        horizontalBlock(GCBlocks.GLOWSTONE_WALL_TORCH.get(), wallTorchModel, 90);
        itemModels().singleTexture("glowstone_torch", mcLoc("item/generated"), "layer0", Constants.rl("block/glowstone_torch"));

        // Misc
        simpleCube(GCBlocks.CHEESE_BLOCK, "cheese_block");
        simpleCube(GCBlocks.FALLEN_METEOR, "fallen_meteor");

        // Fluid blocks (particle texture only; LiquidBlockRenderer draws fluid sprites)
        simpleBlock(GCBlocks.CRUDE_OIL.get(), models().getBuilder("oil")
                .texture("particle", Constants.rl("block/fluids/oil_still")));
        simpleBlock(GCBlocks.FUEL.get(), models().getBuilder("fuel")
                .texture("particle", Constants.rl("block/fluids/fuel_still")));
    }

    protected void simpleCube(DeferredBlock<? extends Block> block, String textureName) {
        ModelFile model = models().cubeAll(block.getId().getPath(), Constants.rl("block/" + textureName));
        simpleBlockWithItem(block.get(), model);
    }

    protected void translucentCube(DeferredBlock<? extends Block> block, String textureName) {
        ModelFile model = models().cubeAll(block.getId().getPath(), Constants.rl("block/" + textureName)).renderType("translucent");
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
