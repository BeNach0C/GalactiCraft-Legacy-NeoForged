/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.datagen;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.GCBlocks;
import micdoodle8.mods.galacticraft.core.blocks.AluminumWireBlock;
import micdoodle8.mods.galacticraft.core.blocks.OxygenPipeBlock;
import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.client.model.generators.MultiPartBlockStateBuilder;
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

        // Aluminum Wires (4 variants, 6-way multipart)
        wireBlock(GCBlocks.ALUMINUM_WIRE, "aluminum_wire", "aluminum_wire_item", 2);
        wireBlock(GCBlocks.ALUMINUM_WIRE_HEAVY, "aluminum_wire", "aluminum_wire_heavy_item", 3);
        wireBlock(GCBlocks.ALUMINUM_WIRE_SWITCH, "aluminum_wire_switch", "aluminum_wire_switch_item", 2);
        wireBlock(GCBlocks.ALUMINUM_WIRE_SWITCH_HEAVY, "aluminum_wire_switch", "aluminum_wire_heavy_switch_item", 3);

        // Phase 2 Machines (12 machines)
        machineBlock(GCBlocks.COAL_GENERATOR, "coal_generator", "machine_side", "machine");
        machineBlock(GCBlocks.COMPRESSOR, "compressor", "machine_side", "machine");
        machineBlock(GCBlocks.ELECTRIC_COMPRESSOR, "electric_compressor", "machine_side", "machine");
        solarPanelBlock(GCBlocks.SOLAR_BASIC, "solar_basic_0", "solar_basic_1");
        solarPanelBlock(GCBlocks.SOLAR_ADVANCED, "solar_advanced_0", "solar_advanced_1");
        machineBlock(GCBlocks.ENERGY_STORAGE_MODULE, "energy_storage_module_0", "machine_side", "machine");
        machineBlock(GCBlocks.ENERGY_STORAGE_CLUSTER, "energy_storage_module_16", "machine_side", "machine");
        machineBlock(GCBlocks.ELECTRIC_FURNACE, "electric_furnace", "machine_side", "machine");
        machineBlock(GCBlocks.ELECTRIC_ARC_FURNACE, "electric_furnace", "machine_side", "machine_blank");
        machineBlock(GCBlocks.CIRCUIT_FABRICATOR, "circuit_fabricator", "machine_side", "machine");
        machineBlock(GCBlocks.REFINERY, "refinery_front", "refinery_side", "refinery_top");
        machineBlock(GCBlocks.FUEL_LOADER, "machine_fuelloader", "machine_side", "machine");

        // Phase 3 Oxygen Pipes
        pipeBlock(GCBlocks.OXYGEN_PIPE, "pipe_oxygen_light_blue");
        pipeBlock(GCBlocks.OXYGEN_PIPE_PULL, "pipe_pull");

        // Phase 3 Oxygen Machines & Air Locks
        machineBlock(GCBlocks.OXYGEN_COLLECTOR, "collector", "machine_side", "machine");
        machineBlock(GCBlocks.OXYGEN_STORAGE_MODULE, "oxygen_storage_module", "machine_side", "machine");
        machineBlock(GCBlocks.OXYGEN_COMPRESSOR, "oxygen_compressor", "machine_side", "machine");
        machineBlock(GCBlocks.OXYGEN_DECOMPRESSOR, "oxygen_decompressor", "machine_side", "machine");
        machineBlock(GCBlocks.OXYGEN_DISTRIBUTOR, "distributor", "distributor_side", "machine");
        machineBlock(GCBlocks.OXYGEN_SEALER, "machine_sealer", "machine_side", "machine");

        cubeBottomTopBlock(GCBlocks.OXYGEN_DETECTOR, "detector_side", "machine", "machine");
        simpleCube(GCBlocks.AIR_LOCK_FRAME, "air_lock_frame");
        cubeBottomTopBlock(GCBlocks.AIR_LOCK_CONTROLLER, "air_lock_controller", "air_lock_frame", "air_lock_frame");
        translucentCube(GCBlocks.AIR_LOCK_SEAL, "air_lock_seal");

        // Phase 4 Moon Terrain, Ores, Parachest, Pads & NASA Workbench
        cubeBottomTopBlock(GCBlocks.MOON_TURF, "top_side", "middle", "top");
        simpleCube(GCBlocks.MOON_DIRT, "middle");
        simpleCube(GCBlocks.MOON_STONE, "bottom");
        simpleCube(GCBlocks.MOON_DUNGEON_BRICK, "brick");
        simpleCube(GCBlocks.ORE_COPPER_MOON, "ore_copper_moon");
        simpleCube(GCBlocks.ORE_TIN_MOON, "ore_tin_moon");
        simpleCube(GCBlocks.ORE_CHEESE_MOON, "moonore_cheese");
        simpleCube(GCBlocks.ORE_SAPPHIRE_MOON, "moonore_sapphire");
        simpleCube(GCBlocks.PARACHEST, "parachest");
        padBlock(GCBlocks.LANDING_PAD, "landing_pad");
        padBlock(GCBlocks.BUGGY_PAD, "buggy_pad");
        cubeBottomTopBlock(GCBlocks.NASA_WORKBENCH, "workbench_nasa_side", "machine", "rocket_workbench");

        // Phase 5 Space Station Blocks
        cubeBottomTopBlock(GCBlocks.SPACE_STATION_BASE, "space_station_side", "space_station_top", "space_station_top");
        thrusterBlock(GCBlocks.SPIN_THRUSTER, "thruster");

        // Phase 6 Moon Dungeon Blocks
        chestBlock(GCBlocks.TREASURE_CHEST_T1, "treasure_chest");
        simpleCube(GCBlocks.DUNGEON_SPAWNER, "brick");
    }

    protected void solarPanelBlock(DeferredBlock<? extends Block> block, String sideTex, String topTex) {
        String path = block.getId().getPath();
        ResourceLocation side = Constants.rl("block/" + sideTex);
        ResourceLocation top = Constants.rl("block/" + topTex);
        ResourceLocation frame = Constants.rl("block/machine_side");
        ModelFile model = models().getBuilder(path)
                .parent(models().getExistingFile(mcLoc("block/block")))
                .texture("side", side)
                .texture("top", top)
                .texture("frame", frame)
                .texture("particle", side)
                .element().from(0, 0, 0).to(16, 16, 16)
                .allFaces((dir, face) -> face.texture(dir.getAxis().isVertical() ? "#frame" : "#side"))
                .end()
                .element().from(-16, 16, -16).to(32, 19, 32)
                .allFaces((dir, face) -> face.texture(dir == Direction.UP ? "#top" : "#frame"))
                .end();
        horizontalBlock(block.get(), state -> model);
        simpleBlockItem(block.get(), model);
    }

    protected void chestBlock(DeferredBlock<? extends Block> block, String texName) {
        String path = block.getId().getPath();
        ResourceLocation tex = Constants.rl("block/" + texName);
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

    protected void thrusterBlock(DeferredBlock<? extends Block> block, String texName) {
        String path = block.getId().getPath();
        ResourceLocation tex = Constants.rl("block/" + texName);
        ModelFile model = models().getBuilder(path)
                .parent(models().getExistingFile(mcLoc("block/block")))
                .texture("thruster", tex)
                .texture("particle", tex)
                .element().from(2, 2, 0).to(14, 14, 14)
                .allFaces((dir, face) -> face.texture("#thruster").uvs(0, 0, 16, 16))
                .end();
        horizontalBlock(block.get(), state -> model);
        simpleBlockItem(block.get(), model);
    }

    protected void padBlock(DeferredBlock<? extends Block> block, String texName) {
        String path = block.getId().getPath();
        ResourceLocation tex = Constants.rl("block/" + texName);
        ModelFile model = models().getBuilder(path)
                .parent(models().getExistingFile(mcLoc("block/block")))
                .texture("pad", tex)
                .texture("particle", tex)
                .element().from(0, 0, 0).to(16, 3, 16)
                .allFaces((dir, face) -> face.texture("#pad").uvs(0, 0, 16, 16))
                .end();
        simpleBlockWithItem(block.get(), model);
    }

    protected void pipeBlock(DeferredBlock<OxygenPipeBlock> block, String texName) {
        String path = block.getId().getPath();
        ResourceLocation tex = Constants.rl("block/" + texName);
        int min = 6;
        int max = 10;

        ModelFile center = models().getBuilder(path + "_center")
                .parent(models().getExistingFile(mcLoc("block/block")))
                .texture("pipe", tex)
                .texture("particle", tex)
                .element().from(min, min, min).to(max, max, max)
                .allFaces((dir, face) -> face.texture("#pipe").uvs(0, 0, 16, 16))
                .end();

        MultiPartBlockStateBuilder builder = getMultipartBuilder(block.get())
                .part().modelFile(center).addModel().end();

        addPipeArm(builder, path, tex, Direction.NORTH, OxygenPipeBlock.NORTH, min, min, 0, max, max, min);
        addPipeArm(builder, path, tex, Direction.SOUTH, OxygenPipeBlock.SOUTH, min, min, max, max, max, 16);
        addPipeArm(builder, path, tex, Direction.WEST, OxygenPipeBlock.WEST, 0, min, min, min, max, max);
        addPipeArm(builder, path, tex, Direction.EAST, OxygenPipeBlock.EAST, max, min, min, 16, max, max);
        addPipeArm(builder, path, tex, Direction.DOWN, OxygenPipeBlock.DOWN, min, 0, min, max, min, max);
        addPipeArm(builder, path, tex, Direction.UP, OxygenPipeBlock.UP, min, max, min, max, 16, max);

        itemModels().singleTexture(path, mcLoc("item/generated"), "layer0", tex);
    }

    private void addPipeArm(
            MultiPartBlockStateBuilder builder,
            String basePath,
            ResourceLocation tex,
            Direction dir,
            BooleanProperty prop,
            int x1, int y1, int z1,
            int x2, int y2, int z2) {
        ModelFile arm = models().getBuilder(basePath + "_" + dir.getName())
                .parent(models().getExistingFile(mcLoc("block/block")))
                .texture("pipe", tex)
                .texture("particle", tex)
                .element().from(x1, y1, z1).to(x2, y2, z2)
                .allFaces((faceDir, face) -> face.texture("#pipe").uvs(0, 0, 16, 16))
                .end();
        builder.part().modelFile(arm).addModel().condition(prop, true).end();
    }

    protected void machineBlock(DeferredBlock<? extends Block> block, String front, String side, String top) {
        String path = block.getId().getPath();
        ModelFile model = models().orientable(
                path,
                Constants.rl("block/" + side),
                Constants.rl("block/" + front),
                Constants.rl("block/" + top));
        horizontalBlock(block.get(), state -> model);
        simpleBlockItem(block.get(), model);
    }

    protected void wireBlock(DeferredBlock<AluminumWireBlock> block, String blockTex, String itemTex, int halfWidth) {
        String path = block.getId().getPath();
        ResourceLocation tex = Constants.rl("block/" + blockTex);
        int min = 8 - halfWidth;
        int max = 8 + halfWidth;

        ModelFile center = models().getBuilder(path + "_center")
                .parent(models().getExistingFile(mcLoc("block/block")))
                .texture("wire", tex)
                .texture("particle", tex)
                .element().from(min, min, min).to(max, max, max)
                .allFaces((dir, face) -> face.texture("#wire").uvs(0, 0, 16, 16))
                .end();

        MultiPartBlockStateBuilder builder = getMultipartBuilder(block.get())
                .part().modelFile(center).addModel().end();

        addWireArm(builder, path, tex, Direction.NORTH, AluminumWireBlock.NORTH, min, min, 0, max, max, min);
        addWireArm(builder, path, tex, Direction.SOUTH, AluminumWireBlock.SOUTH, min, min, max, max, max, 16);
        addWireArm(builder, path, tex, Direction.WEST, AluminumWireBlock.WEST, 0, min, min, min, max, max);
        addWireArm(builder, path, tex, Direction.EAST, AluminumWireBlock.EAST, max, min, min, 16, max, max);
        addWireArm(builder, path, tex, Direction.DOWN, AluminumWireBlock.DOWN, min, 0, min, max, min, max);
        addWireArm(builder, path, tex, Direction.UP, AluminumWireBlock.UP, min, max, min, max, 16, max);

        itemModels().singleTexture(path, mcLoc("item/generated"), "layer0", Constants.rl("block/" + itemTex));
    }

    private void addWireArm(
            MultiPartBlockStateBuilder builder,
            String basePath,
            ResourceLocation tex,
            Direction dir,
            BooleanProperty prop,
            int x1, int y1, int z1,
            int x2, int y2, int z2) {
        ModelFile arm = models().getBuilder(basePath + "_" + dir.getName())
                .parent(models().getExistingFile(mcLoc("block/block")))
                .texture("wire", tex)
                .texture("particle", tex)
                .element().from(x1, y1, z1).to(x2, y2, z2)
                .allFaces((faceDir, face) -> face.texture("#wire").uvs(0, 0, 16, 16))
                .end();
        builder.part().modelFile(arm).addModel().condition(prop, true).end();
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
