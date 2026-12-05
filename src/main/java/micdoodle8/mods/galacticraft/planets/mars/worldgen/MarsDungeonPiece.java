/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars.worldgen;

import micdoodle8.mods.galacticraft.core.GCBlocks;
import micdoodle8.mods.galacticraft.planets.mars.MarsBlocks;
import micdoodle8.mods.galacticraft.planets.mars.blocks.Tier2TreasureChestBlock;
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

public class MarsDungeonPiece extends StructurePiece {
    private final int originX;
    private final int floorY;
    private final int surfaceY;
    private final int originZ;

    public MarsDungeonPiece(int originX, int floorY, int surfaceY, int originZ) {
        super(MarsStructures.MARS_DUNGEON_PIECE.get(), 0, new BoundingBox(
                originX - 9, floorY - 1, originZ - 14,
                originX + 9, surfaceY + 4, originZ + 16));
        this.setOrientation(Direction.NORTH);
        this.originX = originX;
        this.floorY = floorY;
        this.surfaceY = surfaceY;
        this.originZ = originZ;
    }

    public MarsDungeonPiece(CompoundTag tag) {
        super(MarsStructures.MARS_DUNGEON_PIECE.get(), tag);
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
        BlockState brick = MarsBlocks.MARS_DUNGEON_BRICK.get().defaultBlockState();
        BlockState air = Blocks.AIR.defaultBlockState();
        BlockState torch = GCBlocks.GLOWSTONE_TORCH.get().defaultBlockState();
        BlockState egg = MarsBlocks.CREEPER_EGG.get().defaultBlockState();

        // Entrance shaft from surface down to corridor
        this.generateBox(level, chunkBB,
                this.originX - 2, this.floorY, this.originZ - 13,
                this.originX + 2, this.surfaceY + 1, this.originZ - 9,
                brick, air, false);
        this.generateAirBox(level, chunkBB,
                this.originX - 1, this.surfaceY + 1, this.originZ - 12,
                this.originX + 1, this.surfaceY + 1, this.originZ - 10);

        // Entry corridor connecting shaft to Creeper Boss arena
        this.generateBox(level, chunkBB,
                this.originX - 2, this.floorY, this.originZ - 9,
                this.originX + 2, this.floorY + 4, this.originZ - 6,
                brick, air, false);
        this.generateAirBox(level, chunkBB,
                this.originX - 1, this.floorY + 1, this.originZ - 10,
                this.originX + 1, this.floorY + 3, this.originZ - 5);

        // Creeper Boss Arena (15x7x15)
        this.generateBox(level, chunkBB,
                this.originX - 7, this.floorY, this.originZ - 7,
                this.originX + 7, this.floorY + 6, this.originZ + 7,
                brick, air, false);
        this.generateAirBox(level, chunkBB,
                this.originX - 1, this.floorY + 1, this.originZ - 7,
                this.originX + 1, this.floorY + 3, this.originZ - 7);

        // Corner glowstone torches, creeper eggs, & Creeper Boss Spawner in center
        this.placeBlock(level, torch, this.originX - 5, this.floorY + 1, this.originZ - 5, chunkBB);
        this.placeBlock(level, torch, this.originX + 5, this.floorY + 1, this.originZ - 5, chunkBB);
        this.placeBlock(level, torch, this.originX - 5, this.floorY + 1, this.originZ + 5, chunkBB);
        this.placeBlock(level, torch, this.originX + 5, this.floorY + 1, this.originZ + 5, chunkBB);
        this.placeBlock(level, egg, this.originX - 6, this.floorY + 1, this.originZ - 6, chunkBB);
        this.placeBlock(level, egg, this.originX + 6, this.floorY + 1, this.originZ - 6, chunkBB);
        this.placeBlock(level, MarsBlocks.MARS_DUNGEON_SPAWNER.get().defaultBlockState(), this.originX, this.floorY + 1, this.originZ, chunkBB);

        // Rear Treasure Room (7x5x7) + doorway + Locked T2 Treasure Chest
        this.generateBox(level, chunkBB,
                this.originX - 3, this.floorY, this.originZ + 7,
                this.originX + 3, this.floorY + 4, this.originZ + 13,
                brick, air, false);
        this.generateAirBox(level, chunkBB,
                this.originX - 1, this.floorY + 1, this.originZ + 7,
                this.originX + 1, this.floorY + 3, this.originZ + 7);
        this.placeBlock(level, torch, this.originX - 2, this.floorY + 1, this.originZ + 11, chunkBB);
        this.placeBlock(level, torch, this.originX + 2, this.floorY + 1, this.originZ + 11, chunkBB);
        this.placeBlock(level, MarsBlocks.TREASURE_CHEST_T2.get().defaultBlockState()
                .setValue(Tier2TreasureChestBlock.LOCKED, true)
                .setValue(Tier2TreasureChestBlock.FACING, Direction.NORTH),
                this.originX, this.floorY + 1, this.originZ + 11, chunkBB);
    }
}
