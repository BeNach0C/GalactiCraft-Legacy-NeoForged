/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.venus.dimension;

import micdoodle8.mods.galacticraft.core.Constants;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;

public final class VenusDimensions {
    public static final ResourceKey<Level> VENUS =
            ResourceKey.create(Registries.DIMENSION, Constants.rl(Constants.MOD_ID_PLANETS, "venus"));
    public static final ResourceKey<DimensionType> VENUS_TYPE =
            ResourceKey.create(Registries.DIMENSION_TYPE, Constants.rl(Constants.MOD_ID_PLANETS, "venus"));
    public static final ResourceKey<Biome> VENUS_FLAT_BIOME =
            ResourceKey.create(Registries.BIOME, Constants.rl(Constants.MOD_ID_PLANETS, "venus"));
    public static final ResourceKey<Biome> VENUS_MOUNTAIN_BIOME =
            ResourceKey.create(Registries.BIOME, Constants.rl(Constants.MOD_ID_PLANETS, "venus_mountain"));
    public static final ResourceKey<Biome> VENUS_VALLEY_BIOME =
            ResourceKey.create(Registries.BIOME, Constants.rl(Constants.MOD_ID_PLANETS, "venus_valley"));
    public static final ResourceKey<NoiseGeneratorSettings> VENUS_NOISE_SETTINGS =
            ResourceKey.create(Registries.NOISE_SETTINGS, Constants.rl(Constants.MOD_ID_PLANETS, "venus"));
    public static final ResourceKey<LevelStem> VENUS_LEVEL_STEM =
            ResourceKey.create(Registries.LEVEL_STEM, Constants.rl(Constants.MOD_ID_PLANETS, "venus"));

    private VenusDimensions() {
    }
}
