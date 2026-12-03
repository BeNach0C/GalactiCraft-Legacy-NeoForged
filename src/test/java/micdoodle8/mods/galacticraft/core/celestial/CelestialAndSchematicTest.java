/*
 * MIT License
 *
 * Copyright (c) 2024 Galacticraft Legacy
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */

package micdoodle8.mods.galacticraft.core.celestial;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.atmosphere.OxygenAtmosphereManager;
import micdoodle8.mods.galacticraft.core.dimension.GCDimensions;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.level.Level;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CelestialAndSchematicTest {
    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    public void testCelestialRegistryContainsOverworldAndMoon() {
        assertEquals(Level.OVERWORLD, CelestialRegistry.OVERWORLD.dimension());
        assertTrue(CelestialRegistry.OVERWORLD.breathable());
        assertEquals(1, CelestialRegistry.OVERWORLD.tierRequired());

        assertEquals(GCDimensions.MOON, CelestialRegistry.MOON.dimension());
        assertFalse(CelestialRegistry.MOON.breathable());
        assertTrue(CelestialRegistry.MOON.gravityMultiplier() < 0.25F);

        assertTrue(CelestialRegistry.reachableDestinations(1).contains(CelestialRegistry.OVERWORLD));
        assertTrue(CelestialRegistry.reachableDestinations(1).contains(CelestialRegistry.MOON));
    }

    @Test
    public void testMoonDimensionRegisteredAsVacuum() {
        OxygenAtmosphereManager.registerVacuumDimension(GCDimensions.MOON);
        assertTrue(OxygenAtmosphereManager.isVacuumDimension(GCDimensions.MOON));
    }

    @Test
    public void testSchematicRegistryLookups() {
        assertTrue(SchematicRegistry.get(Constants.rl("rocket_t1")).isPresent());
        assertTrue(SchematicRegistry.get(Constants.rl("moon_buggy")).isPresent());
        assertTrue(SchematicRegistry.get(Constants.rl("rocket_t2")).isPresent());
        assertEquals(2, SchematicRegistry.getByTier(1).size());
    }
}