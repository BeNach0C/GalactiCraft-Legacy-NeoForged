/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.asteroids;

import micdoodle8.mods.galacticraft.core.celestial.CelestialRegistry;
import micdoodle8.mods.galacticraft.planets.asteroids.dimension.AsteroidsEnvironmentEvents;
import micdoodle8.mods.galacticraft.planets.asteroids.entities.Tier3RocketEntity;
import micdoodle8.mods.galacticraft.planets.asteroids.worldgen.AsteroidFieldMath;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AsteroidsProgressionTest {
    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    public void testTier3RocketAndCelestialGating() {
        assertEquals(1500, Tier3RocketEntity.MAX_FUEL);
        assertEquals(3, CelestialRegistry.ASTEROIDS.tierRequired());
        assertFalse(CelestialRegistry.ASTEROIDS.breathable());
        assertFalse(CelestialRegistry.ASTEROIDS.isReachable(2));
        assertTrue(CelestialRegistry.ASTEROIDS.isReachable(3));
    }

    @Test
    public void testAsteroidFieldMathGeneratesDeterministicSpheres() {
        int presentCells = 0;
        int rockVoxels = 0;
        for (int cx = 0; cx < 8; cx++) {
            AsteroidFieldMath.AsteroidSpec spec = AsteroidFieldMath.specForCell(123456L, cx, 0);
            if (spec.present()) {
                presentCells++;
                assertTrue(spec.rx() >= 4.0F);
                AsteroidFieldMath.BlockKind center = AsteroidFieldMath.classifyInAsteroid(
                        spec, spec.centerX(), spec.centerY(), spec.centerZ());
                if (center != AsteroidFieldMath.BlockKind.AIR || spec.hollow()) {
                    rockVoxels++;
                }
            }
        }
        assertTrue(presentCells > 0);
        assertTrue(rockVoxels > 0);
        assertEquals(
                AsteroidFieldMath.sampleAt(123456L, 64, 112, 64),
                AsteroidFieldMath.sampleAt(123456L, 64, 112, 64));
    }

    @Test
    public void testThermalPaddingIdentification() {
        assertTrue(AsteroidsEnvironmentEvents.isThermalPaddingItem(new ItemStack(AsteroidsItems.THERMAL_HELMET.get())));
        assertTrue(AsteroidsEnvironmentEvents.isThermalPaddingItem(new ItemStack(AsteroidsItems.THERMAL_CHESTPLATE.get())));
        assertFalse(AsteroidsEnvironmentEvents.isThermalPaddingItem(new ItemStack(Items.IRON_CHESTPLATE)));
    }
}
