/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars.dimension;

import micdoodle8.mods.galacticraft.core.Constants;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;

public final class MarsDimensions {
    public static final ResourceKey<Level> MARS =
            ResourceKey.create(Registries.DIMENSION, Constants.rl(Constants.MOD_ID_PLANETS, "mars"));
    public static final ResourceKey<DimensionType> MARS_TYPE =
            ResourceKey.create(Registries.DIMENSION_TYPE, Constants.rl(Constants.MOD_ID_PLANETS, "mars"));
    public static final ResourceKey<Biome> MARS_BIOME =
            ResourceKey.create(Registries.BIOME, Constants.rl(Constants.MOD_ID_PLANETS, "mars"));
    public static final ResourceKey<NoiseGeneratorSettings> MARS_NOISE_SETTINGS =
            ResourceKey.create(Registries.NOISE_SETTINGS, Constants.rl(Constants.MOD_ID_PLANETS, "mars"));
    public static final ResourceKey<LevelStem> MARS_LEVEL_STEM =
            ResourceKey.create(Registries.LEVEL_STEM, Constants.rl(Constants.MOD_ID_PLANETS, "mars"));

    private MarsDimensions() {
    }
}
