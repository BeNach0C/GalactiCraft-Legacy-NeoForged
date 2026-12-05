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

        // StructurePiece.setOrientation(Direction.NORTH) transforms local coords relative to boundingBox min.
        int ox = this.originX - this.boundingBox.minX();
        int fy = this.floorY - this.boundingBox.minY();
        int sy = this.surfaceY - this.boundingBox.minY();
        int oz = this.originZ - this.boundingBox.minZ();

        // Entrance shaft from surface down to corridor
        this.generateBox(level, chunkBB,
                ox - 2, fy, oz - 13,
                ox + 2, sy + 1, oz - 9,
                brick, air, false);
        this.generateAirBox(level, chunkBB,
                ox - 1, sy + 1, oz - 12,
                ox + 1, sy + 1, oz - 10);

        // Entry corridor connecting shaft to Creeper Boss arena
        this.generateBox(level, chunkBB,
                ox - 2, fy, oz - 9,
                ox + 2, fy + 4, oz - 6,
                brick, air, false);
        this.generateAirBox(level, chunkBB,
                ox - 1, fy + 1, oz - 10,
                ox + 1, fy + 3, oz - 5);

        // Creeper Boss Arena (15x7x15)
        this.generateBox(level, chunkBB,
                ox - 7, fy, oz - 7,
                ox + 7, fy + 6, oz + 7,
                brick, air, false);
        this.generateAirBox(level, chunkBB,
                ox - 1, fy + 1, oz - 7,
                ox + 1, fy + 3, oz - 7);

        // Corner glowstone torches, creeper eggs, & Creeper Boss Spawner in center
        this.placeBlock(level, torch, ox - 5, fy + 1, oz - 5, chunkBB);
        this.placeBlock(level, torch, ox + 5, fy + 1, oz - 5, chunkBB);
        this.placeBlock(level, torch, ox - 5, fy + 1, oz + 5, chunkBB);
        this.placeBlock(level, torch, ox + 5, fy + 1, oz + 5, chunkBB);
        this.placeBlock(level, egg, ox - 6, fy + 1, oz - 6, chunkBB);
        this.placeBlock(level, egg, ox + 6, fy + 1, oz - 6, chunkBB);
        this.placeBlock(level, MarsBlocks.MARS_DUNGEON_SPAWNER.get().defaultBlockState(), ox, fy + 1, oz, chunkBB);

        // Rear Treasure Room (7x5x7) + doorway + Locked T2 Treasure Chest
        this.generateBox(level, chunkBB,
                ox - 3, fy, oz + 7,
                ox + 3, fy + 4, oz + 13,
                brick, air, false);
        this.generateAirBox(level, chunkBB,
                ox - 1, fy + 1, oz + 7,
                ox + 1, fy + 3, oz + 7);
        this.placeBlock(level, torch, ox - 2, fy + 1, oz + 11, chunkBB);
        this.placeBlock(level, torch, ox + 2, fy + 1, oz + 11, chunkBB);
        this.placeBlock(level, MarsBlocks.TREASURE_CHEST_T2.get().defaultBlockState()
                .setValue(Tier2TreasureChestBlock.LOCKED, true)
                .setValue(Tier2TreasureChestBlock.FACING, Direction.NORTH),
                ox, fy + 1, oz + 11, chunkBB);
    }
}
