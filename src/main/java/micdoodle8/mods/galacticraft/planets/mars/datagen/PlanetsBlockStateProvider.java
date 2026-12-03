/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars.datagen;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.planets.asteroids.AsteroidsBlocks;
import micdoodle8.mods.galacticraft.planets.mars.MarsBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.StairBlock;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

public class PlanetsBlockStateProvider extends BlockStateProvider {
    public PlanetsBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, Constants.MOD_ID_PLANETS, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        simpleCube(MarsBlocks.MARS_SURFACE_ROCK, "top");
        simpleCube(MarsBlocks.MARS_SUBSURFACE_ROCK, "middle");
        simpleCube(MarsBlocks.MARS_STONE, "bottom");
        simpleCube(MarsBlocks.MARS_COBBLESTONE, "cobblestone");
        simpleCube(MarsBlocks.MARS_DUNGEON_BRICK, "brick");
        simpleCube(MarsBlocks.ORE_COPPER_MARS, "ore_copper_mars");
        simpleCube(MarsBlocks.ORE_TIN_MARS, "ore_tin_mars");
        simpleCube(MarsBlocks.ORE_IRON_MARS, "ore_iron_mars");
        simpleCube(MarsBlocks.ORE_DESH_MARS, "desh");
        simpleCube(MarsBlocks.BLOCK_DESH, "decoration_desh");
        simpleCube(MarsBlocks.CREEPER_EGG, "creeper_egg");
        simpleCube(MarsBlocks.MARS_DUNGEON_SPAWNER, "brick");

        stairsWithItem(MarsBlocks.MARS_COBBLESTONE_STAIRS, "cobblestone");
        stairsWithItem(MarsBlocks.MARS_BRICK_STAIRS, "brick");

        ModelFile vineModel = models().cross("cavernous_vine", planetBlock("vine_0")).renderType("cutout");
        simpleBlock(MarsBlocks.CAVERNOUS_VINE.get(), vineModel);
        itemModels().singleTexture("cavernous_vine", mcLoc("item/generated"), "layer0", planetBlock("vine_0"));

        chestBlock(MarsBlocks.TREASURE_CHEST_T2, "treasure_chest_mars");

        orientableHorizontalMachine(MarsBlocks.TERRAFORMER, "terraformer_0", "machineframe", "machineframe");
        orientableHorizontalMachine(MarsBlocks.GAS_LIQUEFIER, "gas_liquefier", "machineframe", "machineframe");
        orientableHorizontalMachine(MarsBlocks.METHANE_SYNTHESIZER, "methane_synthesizer", "machineframe", "machineframe");
        orientableHorizontalMachine(MarsBlocks.WATER_ELECTROLYZER, "electrolyzer", "machineframe", "machineframe");

        orientableStaticBlock(MarsBlocks.CRYOGENIC_CHAMBER, "cryo_1", "machineframe", "machineframe");
        orientableStaticBlock(MarsBlocks.LAUNCH_CONTROLLER, "launch_controller", "machineframe", "machineframe");

        simpleBlock(MarsBlocks.SLUDGE_BLOCK.get(), models().getBuilder("sludge")
                .texture("particle", planetBlock("fluids/sludge_still")));

        // Asteroids Blocks & Devices
        simpleCube(AsteroidsBlocks.ASTEROID_ROCK_0, "asteroid0");
        simpleCube(AsteroidsBlocks.ASTEROID_ROCK_1, "asteroid1");
        simpleCube(AsteroidsBlocks.ASTEROID_ROCK_2, "asteroid2");
        simpleCube(AsteroidsBlocks.ORE_ALUMINUM_ASTEROIDS, "ore_aluminum_asteroids");
        simpleCube(AsteroidsBlocks.ORE_ILMENITE, "ore_ilmenite");
        simpleCube(AsteroidsBlocks.ORE_IRON_ASTEROIDS, "ore_iron_asteroids");
        simpleCube(AsteroidsBlocks.BLOCK_TITANIUM, "block_titanium");
        simpleCube(AsteroidsBlocks.DENSE_ICE, "dense_ice");
        simpleCube(AsteroidsBlocks.WALKWAY, "walkway");
        simpleCube(AsteroidsBlocks.BEAM_REFLECTOR, "beam_reflector");
        simpleCube(AsteroidsBlocks.BEAM_RECEIVER, "beam_receiver");
        simpleCube(AsteroidsBlocks.SHORT_RANGE_TELEPAD, "telepad_short");
        simpleCube(AsteroidsBlocks.MINER_BASE, "minerbase");
    }

    private static ResourceLocation planetBlock(String name) {
        return Constants.rl(Constants.MOD_ID_PLANETS, "block/" + name);
    }

    protected void simpleCube(DeferredBlock<? extends Block> block, String textureName) {
        ModelFile model = models().cubeAll(block.getId().getPath(), planetBlock(textureName));
        simpleBlockWithItem(block.get(), model);
    }

    protected void stairsWithItem(DeferredBlock<StairBlock> block, String textureName) {
        ResourceLocation tex = planetBlock(textureName);
        stairsBlock(block.get(), tex);
        itemModels().stairs(block.getId().getPath(), tex, tex, tex);
    }

    protected void orientableHorizontalMachine(
            DeferredBlock<? extends Block> block, String front, String side, String top) {
        ModelFile model = models().orientable(
                block.getId().getPath(),
                planetBlock(side),
                planetBlock(front),
                planetBlock(top));
        horizontalBlock(block.get(), state -> model);
        simpleBlockItem(block.get(), model);
    }

    protected void orientableStaticBlock(
            DeferredBlock<? extends Block> block, String front, String side, String top) {
        ModelFile model = models().orientable(
                block.getId().getPath(),
                planetBlock(side),
                planetBlock(front),
                planetBlock(top));
        simpleBlockWithItem(block.get(), model);
    }

    protected void chestBlock(DeferredBlock<? extends Block> block, String texName) {
        String path = block.getId().getPath();
        ResourceLocation tex = planetBlock(texName);
        ModelFile model = models().getBuilder(path)
                .parent(models().getExistingFile(mcLoc("block/block")))
                .texture("chest", tex)
                .texture("particle", tex)
                .element().from(1, 0, 1).to(15, 14, 15)
                .allFaces((dir, face) -> face.texture("#chest").uvs(0, 0, 16, 16))
                .end();
        horizontalBlock(block.get(), state -> model);
        simpleBlockItem(block.get(), model);
    }
}
