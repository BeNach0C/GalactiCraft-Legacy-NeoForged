/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.venus.worldgen;

import micdoodle8.mods.galacticraft.planets.venus.VenusBlocks;
import micdoodle8.mods.galacticraft.planets.venus.blocks.Tier3TreasureChestBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;

public class VenusDungeonPiece extends StructurePiece {
    private final int originX;
    private final int floorY;
    private final int surfaceY;
    private final int originZ;

    public VenusDungeonPiece(int originX, int floorY, int surfaceY, int originZ) {
        super(VenusStructures.VENUS_DUNGEON_PIECE.get(), 0, new BoundingBox(
                originX - 9, floorY - 1, originZ - 14,
                originX + 9, surfaceY + 4, originZ + 16));
        this.setOrientation(Direction.NORTH);
        this.originX = originX;
        this.floorY = floorY;
        this.surfaceY = surfaceY;
        this.originZ = originZ;
    }

    public VenusDungeonPiece(CompoundTag tag) {
        super(VenusStructures.VENUS_DUNGEON_PIECE.get(), tag);
        this.setOrientation(Direction.NORTH);
        this.originX = tag.getInt("OX");
        this.floorY = tag.getInt("FY");
        this.surfaceY = tag.getInt("SY");
        this.originZ = tag.getInt("OZ");
    }

    @Override
    protected void addAdditionalSaveData(StructurePieceSerializationContext context, CompoundTag tag) {
        tag.putInt("OX", this.originX);
        tag.putInt("FY", this.floorY);
        tag.putInt("SY", this.surfaceY);
        tag.putInt("OZ", this.originZ);
    }

    @Override
    public void postProcess(
            WorldGenLevel level,
            StructureManager structureManager,
            ChunkGenerator generator,
            RandomSource random,
            BoundingBox chunkBB,
            ChunkPos chunkPos,
            BlockPos pos) {
        BlockState brick1 = VenusBlocks.DUNGEON_BRICK_VENUS_1.get().defaultBlockState();
        BlockState brick2 = VenusBlocks.DUNGEON_BRICK_VENUS_2.get().defaultBlockState();
        BlockState air = Blocks.AIR.defaultBlockState();
        BlockState webTorch = VenusBlocks.WEB_TORCH.get().defaultBlockState();
        BlockState web = Blocks.COBWEB.defaultBlockState();

        // Entrance shaft down into Venus Tier 3 Dungeon
        this.generateBox(level, chunkBB,
                this.originX - 2, this.floorY, this.originZ - 13,
                this.originX + 2, this.surfaceY + 1, this.originZ - 9,
                brick1, air, false);
        this.generateAirBox(level, chunkBB,
                this.originX - 1, this.surfaceY + 1, this.originZ - 12,
                this.originX + 1, this.surfaceY + 1, this.originZ - 10);

        // Entry corridor connecting shaft to Spider Queen Boss Arena
        this.generateBox(level, chunkBB,
                this.originX - 2, this.floorY, this.originZ - 9,
                this.originX + 2, this.floorY + 4, this.originZ - 6,
                brick2, air, false);
        this.generateAirBox(level, chunkBB,
                this.originX - 1, this.floorY + 1, this.originZ - 10,
                this.originX + 1, this.floorY + 3, this.originZ - 5);

        // Spider Queen Arena (15x7x15)
        this.generateBox(level, chunkBB,
                this.originX - 7, this.floorY, this.originZ - 7,
                this.originX + 7, this.floorY + 6, this.originZ + 7,
                brick1, air, false);
        this.generateAirBox(level, chunkBB,
                this.originX - 1, this.floorY + 1, this.originZ - 7,
                this.originX + 1, this.floorY + 3, this.originZ - 7);

        // Web torches, corner cobwebs & Spider Queen Spawner
        this.placeBlock(level, webTorch, this.originX - 5, this.floorY + 1, this.originZ - 5, chunkBB);
        this.placeBlock(level, webTorch, this.originX + 5, this.floorY + 1, this.originZ - 5, chunkBB);
        this.placeBlock(level, webTorch, this.originX - 5, this.floorY + 1, this.originZ + 5, chunkBB);
        this.placeBlock(level, webTorch, this.originX + 5, this.floorY + 1, this.originZ + 5, chunkBB);
        this.placeBlock(level, web, this.originX - 6, this.floorY + 5, this.originZ - 6, chunkBB);
        this.placeBlock(level, web, this.originX + 6, this.floorY + 5, this.originZ + 6, chunkBB);
        this.placeBlock(level, VenusBlocks.VENUS_DUNGEON_SPAWNER.get().defaultBlockState(), this.originX, this.floorY + 1, this.originZ, chunkBB);

        // Rear Tier 3 Treasure Room
        this.generateBox(level, chunkBB,
                this.originX - 3, this.floorY, this.originZ + 7,
                this.originX + 3, this.floorY + 4, this.originZ + 13,
                brick2, air, false);
        this.generateAirBox(level, chunkBB,
                this.originX - 1, this.floorY + 1, this.originZ + 7,
                this.originX + 1, this.floorY + 3, this.originZ + 7);
        this.placeBlock(level, webTorch, this.originX - 2, this.floorY + 1, this.originZ + 11, chunkBB);
        this.placeBlock(level, webTorch, this.originX + 2, this.floorY + 1, this.originZ + 11, chunkBB);
        this.placeBlock(level, VenusBlocks.TREASURE_CHEST_T3.get().defaultBlockState()
                .setValue(Tier3TreasureChestBlock.LOCKED, true)
                .setValue(Tier3TreasureChestBlock.FACING, Direction.NORTH),
                this.originX, this.floorY + 1, this.originZ + 11, chunkBB);
    }
}
