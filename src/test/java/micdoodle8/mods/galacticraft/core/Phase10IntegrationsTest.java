/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core;

import micdoodle8.mods.galacticraft.core.advancement.GCTriggers;
import micdoodle8.mods.galacticraft.core.compat.curios.CuriosCompat;
import micdoodle8.mods.galacticraft.core.config.GCConfig;
import micdoodle8.mods.galacticraft.planets.config.PlanetsConfig;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Phase10IntegrationsTest {
    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    public void testCoreConfigDefaults() {
        assertNotNull(GCConfig.COMMON_SPEC);
        assertNotNull(GCConfig.CLIENT_SPEC);
        assertFalse(GCConfig.COMMON.hardMode.getDefault());
        assertFalse(GCConfig.COMMON.quickMode.getDefault());
        assertTrue(GCConfig.COMMON.enableCopperOreGen.getDefault());
        assertTrue(GCConfig.COMMON.enableTinOreGen.getDefault());
        assertTrue(GCConfig.COMMON.enableAluminumOreGen.getDefault());
        assertTrue(GCConfig.COMMON.enableSiliconOreGen.getDefault());
        assertEquals(100, GCConfig.COMMON.rocketFuelFactor.getDefault());
        assertEquals(1.8, GCConfig.COMMON.oilGenFactor.getDefault(), 1e-6);
        assertTrue(GCConfig.CLIENT.moreStars.getDefault());
        assertTrue(GCConfig.CLIENT.enableSpaceMusic.getDefault());
    }

    @Test
    public void testPlanetsConfigDefaults() {
        assertNotNull(PlanetsConfig.COMMON_SPEC);
        assertTrue(PlanetsConfig.COMMON.launchControllerChunkLoad.getDefault());
        assertFalse(PlanetsConfig.COMMON.launchControllerAllDims.getDefault());
        assertEquals(6, PlanetsConfig.COMMON.astroMinerMax.getDefault());
        assertFalse(PlanetsConfig.COMMON.disableAmbientLightning.getDefault());
    }

    @Test
    public void testSoundsAndTriggersRegistered() {
        assertEquals(17, GCSounds.SOUND_EVENTS.getEntries().size());
        assertEquals(3, GCTriggers.TRIGGERS.getEntries().size());
    }

    @Test
    public void testCuriosCompatSafeWhenAbsent() {
        assertFalse(CuriosCompat.isLoaded());
        assertFalse(CuriosCompat.hasEquipped(null, stack -> true));
    }
}
