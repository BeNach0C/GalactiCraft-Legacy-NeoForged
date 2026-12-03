/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.celestial;

import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;

/**
 * Celestial body metadata used by rockets, Celestial Selection UI, and dimension travel.
 */
public sealed interface CelestialBody permits CelestialBody.SolarSystem, CelestialBody.Planet, CelestialBody.Moon, CelestialBody.Satellite {
    ResourceLocation id();

    String displayName();

    ResourceLocation iconTexture();

    record SolarSystem(
            ResourceLocation id,
            String displayName,
            ResourceLocation iconTexture) implements CelestialBody {
    }

    record Planet(
            ResourceLocation id,
            String displayName,
            ResourceLocation solarSystemId,
            ResourceKey<Level> dimension,
            int tierRequired,
            float gravityMultiplier,
            boolean breathable,
            float relativeDistance,
            ResourceLocation iconTexture) implements CelestialBody {
    }

    record Moon(
            ResourceLocation id,
            String displayName,
            ResourceLocation parentPlanetId,
            ResourceKey<Level> dimension,
            int tierRequired,
            float gravityMultiplier,
            boolean breathable,
            float relativeDistance,
            ResourceLocation iconTexture) implements CelestialBody {
    }

    record Satellite(
            ResourceLocation id,
            String displayName,
            ResourceLocation parentPlanetId,
            ResourceKey<Level> dimension,
            int tierRequired,
            float gravityMultiplier,
            boolean breathable,
            ResourceLocation iconTexture) implements CelestialBody {
    }

    default boolean isReachable(int rocketTier) {
        return switch (this) {
            case SolarSystem ignored -> false;
            case Planet p -> p.dimension() != null && p.tierRequired() <= rocketTier;
            case Moon m -> m.dimension() != null && m.tierRequired() <= rocketTier;
            case Satellite s -> s.dimension() != null && s.tierRequired() <= rocketTier;
        };
    }

    default ResourceKey<Level> targetDimension() {
        return switch (this) {
            case SolarSystem ignored -> null;
            case Planet p -> p.dimension();
            case Moon m -> m.dimension();
            case Satellite s -> s.dimension();
        };
    }

    default int requiredTier() {
        return switch (this) {
            case SolarSystem ignored -> Integer.MAX_VALUE;
            case Planet p -> p.tierRequired();
            case Moon m -> m.tierRequired();
            case Satellite s -> s.tierRequired();
        };
    }

    default float gravity() {
        return switch (this) {
            case SolarSystem ignored -> 1.0F;
            case Planet p -> p.gravityMultiplier();
            case Moon m -> m.gravityMultiplier();
            case Satellite s -> s.gravityMultiplier();
        };
    }

    default boolean isBreathable() {
        return switch (this) {
            case SolarSystem ignored -> true;
            case Planet p -> p.breathable();
            case Moon m -> m.breathable();
            case Satellite s -> s.breathable();
        };
    }
}
