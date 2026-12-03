/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.asteroids.dimension;

import micdoodle8.mods.galacticraft.core.Constants;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;

public final class AsteroidsDimensions {
    public static final ResourceKey<Level> ASTEROIDS =
            ResourceKey.create(Registries.DIMENSION, Constants.rl(Constants.MOD_ID_PLANETS, "asteroids"));
    public static final ResourceKey<DimensionType> ASTEROIDS_TYPE =
            ResourceKey.create(Registries.DIMENSION_TYPE, Constants.rl(Constants.MOD_ID_PLANETS, "asteroids"));
    public static final ResourceKey<Biome> ASTEROIDS_BIOME =
            ResourceKey.create(Registries.BIOME, Constants.rl(Constants.MOD_ID_PLANETS, "asteroids"));
    public static final ResourceKey<LevelStem> ASTEROIDS_LEVEL_STEM =
            ResourceKey.create(Registries.LEVEL_STEM, Constants.rl(Constants.MOD_ID_PLANETS, "asteroids"));

    private AsteroidsDimensions() {
    }
}
