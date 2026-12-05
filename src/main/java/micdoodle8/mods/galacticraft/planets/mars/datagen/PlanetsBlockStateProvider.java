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
import micdoodle8.mods.galacticraft.planets.venus.VenusBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.StairBlock;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.client.model.generators.loaders.ObjModelBuilder;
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
        objBlock(AsteroidsBlocks.BEAM_REFLECTOR, "models/block/reflector.obj", "beam_reflector", 0.35F);
        objBlock(AsteroidsBlocks.BEAM_RECEIVER, "models/block/receiver.obj", "beam_receiver", 0.35F);
        objBlock(AsteroidsBlocks.SHORT_RANGE_TELEPAD, "models/block/telepad_short.obj", "telepad_short", 0.25F);
        objBlock(AsteroidsBlocks.MINER_BASE, "models/minerbase.obj", "minerbase", 0.35F);

        // Venus Blocks, Machines, Chest & Acid
        simpleCube(VenusBlocks.VENUS_ROCK_0, "venus_rock_0");
        simpleCube(VenusBlocks.VENUS_ROCK_1, "venus_rock_1");
        simpleCube(VenusBlocks.VENUS_ROCK_2, "venus_rock_2");
        simpleCube(VenusBlocks.VENUS_ROCK_3, "venus_rock_3");
        simpleCube(VenusBlocks.VENUS_ROCK_SCORCHED, "venus_rock_scorched");
        simpleCube(VenusBlocks.DUNGEON_BRICK_VENUS_1, "dungeon_brick_venus_1");
        simpleCube(VenusBlocks.DUNGEON_BRICK_VENUS_2, "dungeon_brick_venus_2");
        simpleCube(VenusBlocks.ORE_ALUMINUM_VENUS, "ore_aluminum_venus");
        simpleCube(VenusBlocks.ORE_COPPER_VENUS, "ore_copper_venus");
        simpleCube(VenusBlocks.ORE_GALENA, "ore_galena");
        simpleCube(VenusBlocks.ORE_QUARTZ_VENUS, "ore_quartz_venus");
        simpleCube(VenusBlocks.ORE_SILICON_VENUS, "ore_silicon_venus");
        simpleCube(VenusBlocks.ORE_TIN_VENUS, "ore_tin_venus");
        simpleCube(VenusBlocks.ORE_SOLAR, "ore_solar");
        simpleCube(VenusBlocks.BLOCK_LEAD, "block_lead");
        simpleCube(VenusBlocks.SPOUT, "spout");
        simpleCube(VenusBlocks.CRASHED_PROBE, "probe");
        ModelFile laserModel = models().getBuilder("laser_turret")
                .customLoader(ObjModelBuilder::begin)
                .modelLocation(Constants.rl(Constants.MOD_ID_PLANETS, "models/laser.obj"))
                .flipV(true)
                .end()
                .texture("particle", planetBlock("laser"))
                .rootTransforms()
                .translation(0.5F, 1.5F, 0.5F)
                .scale(0.0625F)
                .end()
                .transforms()
                .transform(ItemDisplayContext.GUI)
                .rotation(30, 225, 0)
                .translation(0, -2.5F, 0)
                .scale(0.55F, 0.55F, 0.55F)
                .end()
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND)
                .rotation(75, 45, 0)
                .translation(0, 2.5F, 0)
                .scale(0.375F, 0.375F, 0.375F)
                .end()
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND)
                .rotation(0, 45, 0)
                .scale(0.4F, 0.4F, 0.4F)
                .end()
                .transform(ItemDisplayContext.GROUND)
                .translation(0, 2.0F, 0)
                .scale(0.25F, 0.25F, 0.25F)
                .end()
                .end();
        simpleBlockWithItem(VenusBlocks.LASER_TURRET.get(), laserModel);
        simpleCube(VenusBlocks.VENUS_DUNGEON_SPAWNER, "dungeon_brick_venus_1");

        ModelFile webTorchModel = models().cross("web_torch", planetBlock("web_torch_0")).renderType("cutout");
        simpleBlock(VenusBlocks.WEB_TORCH.get(), webTorchModel);
        itemModels().singleTexture("web_torch", mcLoc("item/generated"), "layer0", planetBlock("web_torch_0"));

        orientableHorizontalMachine(VenusBlocks.GEOTHERMAL_GENERATOR, "geothermal", "machineframe", "machineframe");
        ModelFile solarModule = models().cubeColumn(
                "solar_array_module", planetBlock("solar_side"), planetBlock("solar_top"));
        simpleBlockWithItem(VenusBlocks.SOLAR_ARRAY_MODULE.get(), solarModule);
        orientableHorizontalMachine(
                VenusBlocks.SOLAR_ARRAY_CONTROLLER,
                "solar_controller_output",
                "solar_controller_side",
                "solar_controller_top");

        chestBlock(VenusBlocks.TREASURE_CHEST_T3, "treasure_chest_venus");
        simpleBlock(VenusBlocks.SULPHURIC_ACID_BLOCK.get(), models().getBuilder("sulphuric_acid")
                .texture("particle", planetBlock("fluids/sulphuric_acid_still")));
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

    protected void objBlock(DeferredBlock<? extends Block> block, String objPath, String particleTex, float guiScale) {
        String path = block.getId().getPath();
        ModelFile model = models().getBuilder(path)
                .customLoader(ObjModelBuilder::begin)
                .modelLocation(Constants.rl(Constants.MOD_ID_PLANETS, objPath))
                .flipV(true)
                .end()
                .texture("particle", planetBlock(particleTex))
                .transforms()
                .transform(ItemDisplayContext.GUI)
                .rotation(30, 225, 0)
                .translation(0, -2.0F, 0)
                .scale(guiScale, guiScale, guiScale)
                .end()
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND)
                .rotation(75, 45, 0)
                .translation(0, 2.5F, 0)
                .scale(0.25F, 0.25F, 0.25F)
                .end()
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND)
                .rotation(0, 45, 0)
                .scale(0.3F, 0.3F, 0.3F)
                .end()
                .transform(ItemDisplayContext.GROUND)
                .translation(0, 2.0F, 0)
                .scale(0.25F, 0.25F, 0.25F)
                .end()
                .end();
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
                .allFaces((dir, face) -> face.texture("#chest").uvs(0, 0, 14, 14))
                .end();
        horizontalBlock(block.get(), state -> model);
        simpleBlockItem(block.get(), model);
    }
}
