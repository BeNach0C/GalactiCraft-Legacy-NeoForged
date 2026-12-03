/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.asteroids.worldgen;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.GCBlocks;
import micdoodle8.mods.galacticraft.planets.asteroids.AsteroidsBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.NoiseColumn;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.biome.FixedBiomeSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.blending.Blender;

/**
 * Dedicated-server-safe void + spherical asteroid field ChunkGenerator.
 */
public class AsteroidChunkGenerator extends ChunkGenerator {
    public static final MapCodec<AsteroidChunkGenerator> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Biome.CODEC.fieldOf("biome").forGetter(AsteroidChunkGenerator::getBiome)
    ).apply(instance, AsteroidChunkGenerator::new));

    private static final NoiseColumn EMPTY_COLUMN = new NoiseColumn(0, new BlockState[0]);

    private final Holder<Biome> biome;

    public AsteroidChunkGenerator(Holder<Biome> biome) {
        super(new FixedBiomeSource(biome));
        this.biome = biome;
    }

    public Holder<Biome> getBiome() {
        return this.biome;
    }

    @Override
    protected MapCodec<? extends ChunkGenerator> codec() {
        return CODEC;
    }

    @Override
    public void applyCarvers(
            WorldGenRegion level,
            long seed,
            RandomState random,
            BiomeManager biomeManager,
            StructureManager structureManager,
            ChunkAccess chunk,
            GenerationStep.Carving step) {
    }

    @Override
    public void buildSurface(WorldGenRegion level, StructureManager structureManager, RandomState random, ChunkAccess chunk) {
    }

    @Override
    public void spawnOriginalMobs(WorldGenRegion level) {
    }

    @Override
    public int getGenDepth() {
        return 256;
    }

    @Override
    public CompletableFuture<ChunkAccess> fillFromNoise(
            Blender blender, RandomState random, StructureManager structureManager, ChunkAccess chunk) {
        ChunkPos chunkPos = chunk.getPos();
        int minX = chunkPos.getMinBlockX();
        int minZ = chunkPos.getMinBlockZ();
        long seed = random.getOrCreateRandomFactory(Constants.rl(Constants.MOD_ID_PLANETS, "asteroids"))
                .at(0, 0, 0).nextLong();
        BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos();

        int minCellX = Math.floorDiv(minX, AsteroidFieldMath.CELL_SIZE) - 1;
        int maxCellX = Math.floorDiv(minX + 15, AsteroidFieldMath.CELL_SIZE) + 1;
        int minCellZ = Math.floorDiv(minZ, AsteroidFieldMath.CELL_SIZE) - 1;
        int maxCellZ = Math.floorDiv(minZ + 15, AsteroidFieldMath.CELL_SIZE) + 1;

        for (int cx = minCellX; cx <= maxCellX; cx++) {
            for (int cz = minCellZ; cz <= maxCellZ; cz++) {
                AsteroidFieldMath.AsteroidSpec spec = AsteroidFieldMath.specForCell(seed, cx, cz);
                if (!spec.present()) {
                    continue;
                }
                int xStart = Math.max(minX, (int) Math.floor(spec.centerX() - spec.rx()));
                int xEnd = Math.min(minX + 15, (int) Math.ceil(spec.centerX() + spec.rx()));
                int zStart = Math.max(minZ, (int) Math.floor(spec.centerZ() - spec.rz()));
                int zEnd = Math.min(minZ + 15, (int) Math.ceil(spec.centerZ() + spec.rz()));
                if (xStart > xEnd || zStart > zEnd) {
                    continue;
                }
                int yStart = Math.max(16, (int) Math.floor(spec.centerY() - spec.ry()));
                int yEnd = Math.min(236, (int) Math.ceil(spec.centerY() + spec.ry()));

                for (int wx = xStart; wx <= xEnd; wx++) {
                    for (int wz = zStart; wz <= zEnd; wz++) {
                        for (int wy = yStart; wy <= yEnd; wy++) {
                            AsteroidFieldMath.BlockKind kind = AsteroidFieldMath.classifyInAsteroid(spec, wx, wy, wz);
                            if (kind != AsteroidFieldMath.BlockKind.AIR) {
                                mutable.set(wx & 15, wy, wz & 15);
                                chunk.setBlockState(mutable, stateForKind(kind), false);
                            }
                        }
                    }
                }
            }
        }
        return CompletableFuture.completedFuture(chunk);
    }

    private static BlockState stateForKind(AsteroidFieldMath.BlockKind kind) {
        return switch (kind) {
            case AIR -> Blocks.AIR.defaultBlockState();
            case ROCK_0 -> AsteroidsBlocks.ASTEROID_ROCK_0.get().defaultBlockState();
            case ROCK_1 -> AsteroidsBlocks.ASTEROID_ROCK_1.get().defaultBlockState();
            case ROCK_2 -> AsteroidsBlocks.ASTEROID_ROCK_2.get().defaultBlockState();
            case DENSE_ICE -> AsteroidsBlocks.DENSE_ICE.get().defaultBlockState();
            case ORE_ALUMINUM -> AsteroidsBlocks.ORE_ALUMINUM_ASTEROIDS.get().defaultBlockState();
            case ORE_ILMENITE -> AsteroidsBlocks.ORE_ILMENITE.get().defaultBlockState();
            case ORE_IRON -> AsteroidsBlocks.ORE_IRON_ASTEROIDS.get().defaultBlockState();
            case ORE_SILICON -> GCBlocks.ORE_SILICON.get().defaultBlockState();
            case ORE_DIAMOND -> Blocks.DIAMOND_ORE.defaultBlockState();
            case GLOWSTONE -> Blocks.GLOWSTONE.defaultBlockState();
        };
    }

    @Override
    public int getSeaLevel() {
        return 0;
    }

    @Override
    public int getMinY() {
        return 0;
    }

    @Override
    public int getBaseHeight(int x, int z, Heightmap.Types type, LevelHeightAccessor level, RandomState random) {
        return 112;
    }

    @Override
    public NoiseColumn getBaseColumn(int x, int z, LevelHeightAccessor level, RandomState random) {
        return EMPTY_COLUMN;
    }

    @Override
    public void addDebugScreenInfo(List<String> info, RandomState random, BlockPos pos) {
    }
}
