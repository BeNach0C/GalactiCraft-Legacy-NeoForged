/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.celestial;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.dimension.GCDimensions;
import micdoodle8.mods.galacticraft.planets.asteroids.dimension.AsteroidsDimensions;
import micdoodle8.mods.galacticraft.planets.mars.dimension.MarsDimensions;
import micdoodle8.mods.galacticraft.planets.venus.dimension.VenusDimensions;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;

/**
 * Registry of all Solar Systems, Planets, and Moons reachable in Galacticraft.
 */
public final class CelestialRegistry {
    private static final Map<ResourceLocation, CelestialBody> BODIES = new LinkedHashMap<>();

    public static final CelestialBody.SolarSystem SOL = register(new CelestialBody.SolarSystem(
            Constants.rl("sol"),
            "Sol",
            Constants.rl("textures/gui/celestialbodies/sol.png")));

    public static final CelestialBody.Planet OVERWORLD = register(new CelestialBody.Planet(
            Constants.rl("overworld"),
            "Overworld",
            SOL.id(),
            Level.OVERWORLD,
            1,
            1.0F,
            true,
            1.0F,
            Constants.rl("textures/gui/celestialbodies/earth.png")));

    public static final CelestialBody.Moon MOON = register(new CelestialBody.Moon(
            Constants.rl("moon"),
            "Moon",
            OVERWORLD.id(),
            GCDimensions.MOON,
            1,
            0.18F,
            false,
            0.0026F,
            Constants.rl("textures/gui/celestialbodies/moon.png")));

    public static final CelestialBody.Satellite OVERWORLD_ORBIT = register(new CelestialBody.Satellite(
            Constants.rl("overworld_orbit"),
            "Space Station",
            OVERWORLD.id(),
            GCDimensions.OVERWORLD_ORBIT,
            1,
            0.0F,
            false,
            Constants.rl("textures/gui/celestialbodies/earth.png")));

    public static final CelestialBody.Planet MARS = register(new CelestialBody.Planet(
            Constants.rl(Constants.MOD_ID_PLANETS, "mars"),
            "Mars",
            SOL.id(),
            MarsDimensions.MARS,
            2,
            0.38F,
            false,
            1.25F,
            Constants.rl(Constants.MOD_ID_PLANETS, "textures/gui/planets/mars.png")));

    public static final CelestialBody.Planet ASTEROIDS = register(new CelestialBody.Planet(
            Constants.rl(Constants.MOD_ID_PLANETS, "asteroids"),
            "Asteroids",
            SOL.id(),
            AsteroidsDimensions.ASTEROIDS,
            3,
            0.02F,
            false,
            1.8F,
            Constants.rl(Constants.MOD_ID_PLANETS, "textures/block/asteroid0.png")));

    public static final CelestialBody.Planet VENUS = register(new CelestialBody.Planet(
            Constants.rl(Constants.MOD_ID_PLANETS, "venus"),
            "Venus",
            SOL.id(),
            VenusDimensions.VENUS,
            3,
            0.90F,
            false,
            0.72F,
            Constants.rl(Constants.MOD_ID_PLANETS, "textures/block/venus_rock_0.png")));

    private CelestialRegistry() {
    }

    public static <T extends CelestialBody> T register(T body) {
        BODIES.put(body.id(), body);
        return body;
    }

    public static Optional<CelestialBody> get(ResourceLocation id) {
        return Optional.ofNullable(BODIES.get(id));
    }

    public static Collection<CelestialBody> all() {
        return Collections.unmodifiableCollection(BODIES.values());
    }

    public static List<CelestialBody> reachableDestinations(int rocketTier) {
        return BODIES.values().stream()
                .filter(body -> body.isReachable(rocketTier))
                .toList();
    }
}
