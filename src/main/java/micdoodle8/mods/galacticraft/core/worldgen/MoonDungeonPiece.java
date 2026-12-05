/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.worldgen;

import micdoodle8.mods.galacticraft.core.GCBlocks;
import micdoodle8.mods.galacticraft.core.GCEntities;
import micdoodle8.mods.galacticraft.core.blocks.TreasureChestBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;

public class MoonDungeonPiece extends StructurePiece {
    private final int originX;
    private final int floorY;
    private final int surfaceY;
    private final int originZ;

    public MoonDungeonPiece(int originX, int floorY, int surfaceY, int originZ) {
        super(GCStructures.MOON_DUNGEON_PIECE.get(), 0, new BoundingBox(
                originX - 8, floorY - 1, originZ - 24,
                originX + 8, surfaceY + 8, originZ + 14));
        this.setOrientation(Direction.NORTH);
        this.originX = originX;
        this.floorY = floorY;
        this.surfaceY = surfaceY;
        this.originZ = originZ;
    }

    public MoonDungeonPiece(CompoundTag tag) {
        super(GCStructures.MOON_DUNGEON_PIECE.get(), tag);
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
        BlockState brick = GCBlocks.MOON_DUNGEON_BRICK.get().defaultBlockState();
        BlockState air = Blocks.AIR.defaultBlockState();
        BlockState torch = GCBlocks.GLOWSTONE_TORCH.get().defaultBlockState();
        BlockState cobweb = Blocks.COBWEB.defaultBlockState();

        // Exposed surface crater/shaft rim & stairway shaft down to dungeon level
        this.generateBox(level, chunkBB,
                this.originX - 2, this.floorY, this.originZ - 23,
                this.originX + 2, this.surfaceY + 1, this.originZ - 19,
                brick, air, false);
        this.generateAirBox(level, chunkBB,
                this.originX - 1, this.surfaceY, this.originZ - 22,
                this.originX + 1, this.surfaceY + 7, this.originZ - 20);
        this.placeBlock(level, torch, this.originX - 2, this.surfaceY + 2, this.originZ - 23, chunkBB);
        this.placeBlock(level, torch, this.originX + 2, this.surfaceY + 2, this.originZ - 23, chunkBB);

        // Entry corridor (Z -19..-15)
        this.generateBox(level, chunkBB,
                this.originX - 2, this.floorY, this.originZ - 19,
                this.originX + 2, this.floorY + 4, this.originZ - 15,
                brick, air, false);
        this.generateAirBox(level, chunkBB,
                this.originX - 1, this.floorY + 1, this.originZ - 20,
                this.originX + 1, this.floorY + 3, this.originZ - 14);
        this.placeBlock(level, cobweb, this.originX - 1, this.floorY + 3, this.originZ - 17, chunkBB);

        // Spawner & Loot Room (9x5x9, Z -15..-7)
        this.generateBox(level, chunkBB,
                this.originX - 4, this.floorY, this.originZ - 15,
                this.originX + 4, this.floorY + 4, this.originZ - 7,
                brick, air, false);
        this.generateAirBox(level, chunkBB,
                this.originX - 1, this.floorY + 1, this.originZ - 15,
                this.originX + 1, this.floorY + 3, this.originZ - 15);
        this.placeBlock(level, cobweb, this.originX - 3, this.floorY + 3, this.originZ - 14, chunkBB);
        this.placeBlock(level, cobweb, this.originX + 3, this.floorY + 3, this.originZ - 8, chunkBB);
        this.placeBlock(level, torch, this.originX - 3, this.floorY + 1, this.originZ - 11, chunkBB);
        this.placeBlock(level, torch, this.originX + 3, this.floorY + 1, this.originZ - 11, chunkBB);

        BlockPos spawnerPos = new BlockPos(this.originX, this.floorY + 1, this.originZ - 11);
        this.placeBlock(level, Blocks.SPAWNER.defaultBlockState(), spawnerPos.getX(), spawnerPos.getY(), spawnerPos.getZ(), chunkBB);
        if (chunkBB.isInside(spawnerPos) && level.getBlockEntity(spawnerPos) instanceof SpawnerBlockEntity spawner) {
            spawner.setEntityId(random.nextBoolean() ? GCEntities.EVOLVED_ZOMBIE.get() : GCEntities.EVOLVED_SKELETON.get(), random);
        }
        this.createChest(level, chunkBB, random, this.originX + 3, this.floorY + 1, this.originZ - 13, BuiltInLootTables.SIMPLE_DUNGEON);

        // Boss Room (13x7x13, Z -6..+6) + doorway
        this.generateBox(level, chunkBB,
                this.originX - 6, this.floorY, this.originZ - 6,
                this.originX + 6, this.floorY + 6, this.originZ + 6,
                brick, air, false);
        this.generateAirBox(level, chunkBB,
                this.originX - 1, this.floorY + 1, this.originZ - 7,
                this.originX + 1, this.floorY + 3, this.originZ - 6);

        // Corner glowstone torches & Skeleton Boss Spawner in center
        this.placeBlock(level, torch, this.originX - 4, this.floorY + 1, this.originZ - 4, chunkBB);
        this.placeBlock(level, torch, this.originX + 4, this.floorY + 1, this.originZ - 4, chunkBB);
        this.placeBlock(level, torch, this.originX - 4, this.floorY + 1, this.originZ + 4, chunkBB);
        this.placeBlock(level, torch, this.originX + 4, this.floorY + 1, this.originZ + 4, chunkBB);
        this.placeBlock(level, GCBlocks.DUNGEON_SPAWNER.get().defaultBlockState(), this.originX, this.floorY + 1, this.originZ, chunkBB);

        // Rear Treasure Room (7x5x7) + doorway + Locked T1 Treasure Chest
        this.generateBox(level, chunkBB,
                this.originX - 3, this.floorY, this.originZ + 6,
                this.originX + 3, this.floorY + 4, this.originZ + 12,
                brick, air, false);
        this.generateAirBox(level, chunkBB,
                this.originX - 1, this.floorY + 1, this.originZ + 6,
                this.originX + 1, this.floorY + 3, this.originZ + 6);
        this.placeBlock(level, torch, this.originX - 2, this.floorY + 1, this.originZ + 10, chunkBB);
        this.placeBlock(level, torch, this.originX + 2, this.floorY + 1, this.originZ + 10, chunkBB);
        this.placeBlock(level, GCBlocks.TREASURE_CHEST_T1.get().defaultBlockState()
                .setValue(TreasureChestBlock.LOCKED, true)
                .setValue(TreasureChestBlock.FACING, Direction.NORTH),
                this.originX, this.floorY + 1, this.originZ + 10, chunkBB);
    }
}
