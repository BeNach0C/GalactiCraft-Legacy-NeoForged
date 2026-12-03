/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.entities;

import java.util.List;
import micdoodle8.mods.galacticraft.core.worldgen.TreasureChestLoot;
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

public class MoonContentTest {
    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    public void testMeteorExplosionRadiusScaling() {
        assertEquals(2.25F, MeteorEntity.explosionRadiusForSize(1), 1e-5F);
        assertEquals(3.75F, MeteorEntity.explosionRadiusForSize(3), 1e-5F);
        assertTrue(MeteorEntity.explosionRadiusForSize(10) <= 4.5F);
    }

    @Test
    public void testBreathableEntityInterfaceContract() {
        assertTrue(IBreathableEntity.class.isAssignableFrom(EvolvedZombieEntity.class));
        assertTrue(IBreathableEntity.class.isAssignableFrom(EvolvedSkeletonEntity.class));
        assertTrue(IBreathableEntity.class.isAssignableFrom(EvolvedSpiderEntity.class));
        assertTrue(IBreathableEntity.class.isAssignableFrom(EvolvedCreeperEntity.class));
        assertTrue(IBreathableEntity.class.isAssignableFrom(EvolvedEndermanEntity.class));
        assertTrue(IBreathableEntity.class.isAssignableFrom(AlienVillagerEntity.class));
        assertTrue(IBreathableEntity.class.isAssignableFrom(SkeletonBossEntity.class));
    }

    @Test
    public void testTreasureChestLootPlacesSchematicAndExtras() {
        SimpleContainer container = new SimpleContainer(27);
        TreasureChestLoot.populateLoot(
                container,
                RandomSource.create(42L),
                new ItemStack(Items.NETHER_STAR),
                List.of(new ItemStack(Items.IRON_INGOT, 6), new ItemStack(Items.GOLD_INGOT, 4)));
        assertFalse(container.isEmpty());
        assertEquals(1, container.countItem(Items.NETHER_STAR));
        assertEquals(6, container.countItem(Items.IRON_INGOT));
        assertEquals(4, container.countItem(Items.GOLD_INGOT));
    }
}
