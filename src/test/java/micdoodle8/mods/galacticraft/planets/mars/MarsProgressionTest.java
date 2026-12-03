/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars;

import java.util.List;
import micdoodle8.mods.galacticraft.core.celestial.CelestialRegistry;
import micdoodle8.mods.galacticraft.core.entities.IBreathableEntity;
import micdoodle8.mods.galacticraft.core.worldgen.TreasureChestLoot;
import micdoodle8.mods.galacticraft.planets.mars.entities.CargoRocketEntity;
import micdoodle8.mods.galacticraft.planets.mars.entities.CreeperBossEntity;
import micdoodle8.mods.galacticraft.planets.mars.entities.SlimelingEntity;
import micdoodle8.mods.galacticraft.planets.mars.entities.SludgelingEntity;
import micdoodle8.mods.galacticraft.planets.mars.entities.Tier2RocketEntity;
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

public class MarsProgressionTest {
    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    public void testTier2RocketAndCargoCapacities() {
        assertEquals(1500, Tier2RocketEntity.MAX_FUEL);
        assertEquals(1500, CargoRocketEntity.MAX_FUEL);
    }

    @Test
    public void testMarsCelestialTierTwoGating() {
        assertEquals(2, CelestialRegistry.MARS.tierRequired());
        assertFalse(CelestialRegistry.MARS.breathable());
        assertEquals(0.38F, CelestialRegistry.MARS.gravity(), 1e-5F);
        assertFalse(CelestialRegistry.MARS.isReachable(1));
        assertTrue(CelestialRegistry.MARS.isReachable(2));
    }

    @Test
    public void testMarsEntitiesAreBreathable() {
        assertTrue(IBreathableEntity.class.isAssignableFrom(SludgelingEntity.class));
        assertTrue(IBreathableEntity.class.isAssignableFrom(SlimelingEntity.class));
        assertTrue(IBreathableEntity.class.isAssignableFrom(CreeperBossEntity.class));
    }

    @Test
    public void testTier2TreasureLootDistribution() {
        SimpleContainer container = new SimpleContainer(27);
        TreasureChestLoot.populateLoot(
                container,
                RandomSource.create(99L),
                new ItemStack(Items.NETHERITE_INGOT),
                List.of(new ItemStack(Items.IRON_INGOT, 8), new ItemStack(Items.DIAMOND, 3)));
        assertFalse(container.isEmpty());
        assertEquals(1, container.countItem(Items.NETHERITE_INGOT));
        assertEquals(8, container.countItem(Items.IRON_INGOT));
        assertEquals(3, container.countItem(Items.DIAMOND));
    }
}
