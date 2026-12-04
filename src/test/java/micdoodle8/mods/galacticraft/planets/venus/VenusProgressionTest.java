/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.venus;

import micdoodle8.mods.galacticraft.core.celestial.CelestialRegistry;
import micdoodle8.mods.galacticraft.core.entities.IBreathableEntity;
import micdoodle8.mods.galacticraft.planets.venus.dimension.VenusEnvironmentEvents;
import micdoodle8.mods.galacticraft.planets.venus.entities.JuicerEntity;
import micdoodle8.mods.galacticraft.planets.venus.entities.SpiderQueenEntity;
import micdoodle8.mods.galacticraft.planets.venus.worldgen.VenusTreasureChestLoot;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.util.RandomSource;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class VenusProgressionTest {
    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    public void testVenusCelestialTierThreeGating() {
        assertEquals(3, CelestialRegistry.VENUS.tierRequired());
        assertFalse(CelestialRegistry.VENUS.breathable());
        assertEquals(0.90F, CelestialRegistry.VENUS.gravity(), 1e-5F);
        assertFalse(CelestialRegistry.VENUS.isReachable(2));
        assertTrue(CelestialRegistry.VENUS.isReachable(3));
    }

    @Test
    public void testVenusEntitiesAreBreathable() {
        assertTrue(IBreathableEntity.class.isAssignableFrom(JuicerEntity.class));
        assertTrue(IBreathableEntity.class.isAssignableFrom(SpiderQueenEntity.class));
    }

    @Test
    public void testThermalTier2Detection() {
        assertTrue(VenusEnvironmentEvents.isThermalTier2Item(new ItemStack(VenusItems.THERMAL_HELMET_T2.get())));
        assertTrue(VenusEnvironmentEvents.isThermalTier2Item(new ItemStack(VenusItems.THERMAL_CHESTPLATE_T2.get())));
        assertFalse(VenusEnvironmentEvents.isThermalTier2Item(new ItemStack(Items.NETHERITE_CHESTPLATE)));
    }

    @Test
    public void testTier3TreasureChestPopulatesEndgameLoot() {
        SimpleContainer container = new SimpleContainer(27);
        VenusTreasureChestLoot.populateTier3Loot(container, RandomSource.create(777L));
        assertFalse(container.isEmpty());
        assertTrue(container.countItem(VenusItems.SHIELD_CONTROLLER.get()) >= 1);
        assertTrue(container.countItem(VenusItems.INGOT_LEAD.get()) >= 6);
    }
}
