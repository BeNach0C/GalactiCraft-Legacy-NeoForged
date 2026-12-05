/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.asteroids.worldgen;

import micdoodle8.mods.galacticraft.core.GCBlocks;
import micdoodle8.mods.galacticraft.planets.asteroids.AsteroidsBlocks;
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

public class AbandonedBasePiece extends StructurePiece {
    private final int originX;
    private final int originY;
    private final int originZ;

    public AbandonedBasePiece(int originX, int originY, int originZ) {
        super(AsteroidsStructures.ABANDONED_BASE_PIECE.get(), 0, new BoundingBox(
                originX - 6, originY - 1, originZ - 6,
                originX + 6, originY + 6, originZ + 6));
        this.setOrientation(Direction.NORTH);
        this.originX = originX;
        this.originY = originY;
        this.originZ = originZ;
    }

    public AbandonedBasePiece(CompoundTag tag) {
        super(AsteroidsStructures.ABANDONED_BASE_PIECE.get(), tag);
        this.setOrientation(Direction.NORTH);
        this.originX = tag.getInt("OX");
        this.originY = tag.getInt("OY");
        this.originZ = tag.getInt("OZ");
    }

    @Override
    protected void addAdditionalSaveData(StructurePieceSerializationContext context, CompoundTag tag) {
        tag.putInt("OX", this.originX);
        tag.putInt("OY", this.originY);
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
        BlockState hull = AsteroidsBlocks.ASTEROID_ROCK_2.get().defaultBlockState();
        BlockState walkway = AsteroidsBlocks.WALKWAY.get().defaultBlockState();
        BlockState glass = GCBlocks.SPACE_GLASS_CLEAR_TIN.get().defaultBlockState();
        BlockState air = Blocks.AIR.defaultBlockState();

        // Main enclosed shelter (7x5x7) + entrance walkway bridge
        this.generateBox(level, chunkBB,
                this.originX - 3, this.originY, this.originZ - 3,
                this.originX + 3, this.originY + 4, this.originZ + 3,
                hull, air, false);
        this.generateBox(level, chunkBB,
                this.originX - 1, this.originY + 2, this.originZ - 3,
                this.originX + 1, this.originY + 2, this.originZ - 3,
                glass, glass, false);
        this.generateAirBox(level, chunkBB,
                this.originX, this.originY + 1, this.originZ + 3,
                this.originX, this.originY + 2, this.originZ + 3);
        this.generateBox(level, chunkBB,
                this.originX - 1, this.originY, this.originZ + 4,
                this.originX + 1, this.originY, this.originZ + 6,
                walkway, walkway, false);

        this.placeBlock(level, AsteroidsBlocks.SHORT_RANGE_TELEPAD.get().defaultBlockState(),
                this.originX, this.originY + 1, this.originZ, chunkBB);
        this.placeBlock(level, GCBlocks.GLOWSTONE_TORCH.get().defaultBlockState(),
                this.originX - 2, this.originY + 1, this.originZ - 2, chunkBB);
        this.placeBlock(level, GCBlocks.GLOWSTONE_TORCH.get().defaultBlockState(),
                this.originX + 2, this.originY + 1, this.originZ - 2, chunkBB);
    }
}
