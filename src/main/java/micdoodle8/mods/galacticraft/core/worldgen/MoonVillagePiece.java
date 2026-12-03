/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.worldgen;

import micdoodle8.mods.galacticraft.core.GCBlocks;
import micdoodle8.mods.galacticraft.core.GCEntities;
import micdoodle8.mods.galacticraft.core.entities.AlienVillagerEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;

public class MoonVillagePiece extends StructurePiece {
    private final int originX;
    private final int surfaceY;
    private final int originZ;

    public MoonVillagePiece(int originX, int surfaceY, int originZ) {
        super(GCStructures.MOON_VILLAGE_PIECE.get(), 0, new BoundingBox(
                originX - 8, surfaceY - 4, originZ - 8,
                originX + 8, surfaceY + 8, originZ + 8));
        this.originX = originX;
        this.surfaceY = surfaceY;
        this.originZ = originZ;
    }

    public MoonVillagePiece(CompoundTag tag) {
        super(GCStructures.MOON_VILLAGE_PIECE.get(), tag);
        this.originX = tag.getInt("OX");
        this.surfaceY = tag.getInt("SY");
        this.originZ = tag.getInt("OZ");
    }

    @Override
    protected void addAdditionalSaveData(StructurePieceSerializationContext context, CompoundTag tag) {
        tag.putInt("OX", this.originX);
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
        BlockState deco0 = GCBlocks.DECO_BLOCK_0.get().defaultBlockState();
        BlockState deco1 = GCBlocks.DECO_BLOCK_1.get().defaultBlockState();
        BlockState glass = GCBlocks.SPACE_GLASS_CLEAR.get().defaultBlockState();
        BlockState torch = GCBlocks.GLOWSTONE_TORCH.get().defaultBlockState();
        BlockState air = Blocks.AIR.defaultBlockState();

        // Foundation & central colony plaza
        this.generateBox(level, chunkBB,
                this.originX - 8, this.surfaceY - 4, this.originZ - 8,
                this.originX + 8, this.surfaceY - 1, this.originZ + 8,
                deco0, deco0, false);
        this.generateAirBox(level, chunkBB,
                this.originX - 8, this.surfaceY, this.originZ - 8,
                this.originX + 8, this.surfaceY + 7, this.originZ + 8);

        // Two habitat cabins flanking the central path
        buildCabin(level, chunkBB, this.originX - 7, this.surfaceY, this.originZ - 3, deco1, glass, torch, air, 1);
        buildCabin(level, chunkBB, this.originX + 2, this.surfaceY, this.originZ - 3, deco1, glass, torch, air, -1);

        // Center plaza glowstone light
        this.placeBlock(level, deco1, this.originX, this.surfaceY, this.originZ + 5, chunkBB);
        this.placeBlock(level, torch, this.originX, this.surfaceY + 1, this.originZ + 5, chunkBB);

        // Spawn 2 Alien Villagers inside the habitats
        spawnVillager(level, chunkBB, new BlockPos(this.originX - 5, this.surfaceY, this.originZ));
        spawnVillager(level, chunkBB, new BlockPos(this.originX + 4, this.surfaceY, this.originZ));
    }

    private void buildCabin(
            WorldGenLevel level, BoundingBox chunkBB, int minX, int y, int minZ,
            BlockState wall, BlockState glass, BlockState torch, BlockState air, int doorSide) {
        this.generateBox(level, chunkBB, minX, y - 1, minZ, minX + 5, y + 4, minZ + 6, wall, air, false);
        this.generateBox(level, chunkBB, minX + 1, y + 1, minZ, minX + 4, y + 2, minZ, glass, glass, false);
        this.generateBox(level, chunkBB, minX + 1, y + 1, minZ + 6, minX + 4, y + 2, minZ + 6, glass, glass, false);
        int doorX = doorSide > 0 ? minX + 5 : minX;
        this.generateAirBox(level, chunkBB, doorX, y, minZ + 2, doorX, y + 2, minZ + 4);
        this.placeBlock(level, torch, minX + 2, y, minZ + 3, chunkBB);
    }

    private void spawnVillager(WorldGenLevel level, BoundingBox chunkBB, BlockPos spawnPos) {
        if (!chunkBB.isInside(spawnPos)) {
            return;
        }
        AlienVillagerEntity villager = GCEntities.ALIEN_VILLAGER.get().create(level.getLevel());
        if (villager != null) {
            villager.setPersistenceRequired();
            villager.moveTo(spawnPos.getX() + 0.5, spawnPos.getY(), spawnPos.getZ() + 0.5, 0.0F, 0.0F);
            villager.finalizeSpawn(level, level.getCurrentDifficultyAt(spawnPos), MobSpawnType.STRUCTURE, null);
            level.addFreshEntityWithPassengers(villager);
        }
    }
}
