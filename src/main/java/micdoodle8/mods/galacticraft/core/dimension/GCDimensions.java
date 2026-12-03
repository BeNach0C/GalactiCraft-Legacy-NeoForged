/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.dimension;

import micdoodle8.mods.galacticraft.core.Constants;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;

public final class GCDimensions {
    public static final ResourceKey<Level> MOON = ResourceKey.create(Registries.DIMENSION, Constants.rl("moon"));
    public static final ResourceKey<DimensionType> MOON_TYPE = ResourceKey.create(Registries.DIMENSION_TYPE, Constants.rl("moon"));
    public static final ResourceKey<Biome> MOON_BIOME = ResourceKey.create(Registries.BIOME, Constants.rl("moon"));
    public static final ResourceKey<NoiseGeneratorSettings> MOON_NOISE_SETTINGS =
            ResourceKey.create(Registries.NOISE_SETTINGS, Constants.rl("moon"));
    public static final ResourceKey<LevelStem> MOON_LEVEL_STEM = ResourceKey.create(Registries.LEVEL_STEM, Constants.rl("moon"));

    private GCDimensions() {
    }
}
