/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.venus.worldgen;

import java.util.List;
import micdoodle8.mods.galacticraft.core.worldgen.TreasureChestLoot;
import micdoodle8.mods.galacticraft.planets.asteroids.AsteroidsItems;
import micdoodle8.mods.galacticraft.planets.venus.VenusItems;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * Tier 3 Venus Dungeon Treasure Chest loot table generator (guaranteed Shield Controller / Volcanic Pickaxe / Atomic Battery).
 */
public final class VenusTreasureChestLoot {
    private VenusTreasureChestLoot() {
    }

    public static void populateTier3Loot(Container container, RandomSource random) {
        ItemStack prize = switch (random.nextInt(3)) {
            case 0 -> new ItemStack(VenusItems.SHIELD_CONTROLLER.get());
            case 1 -> new ItemStack(VenusItems.VOLCANIC_PICKAXE.get());
            default -> new ItemStack(VenusItems.ATOMIC_BATTERY.get());
        };
        List<ItemStack> extras = List.of(
                new ItemStack(VenusItems.SHIELD_CONTROLLER.get()),
                new ItemStack(VenusItems.RADIOISOTOPE_CORE.get(), 1 + random.nextInt(2)),
                new ItemStack(VenusItems.SOLAR_DUST.get(), 4 + random.nextInt(5)),
                new ItemStack(VenusItems.INGOT_LEAD.get(), 6 + random.nextInt(6)),
                new ItemStack(AsteroidsItems.HEAVY_PLATING_T3.get(), 3 + random.nextInt(4)),
                new ItemStack(Items.DIAMOND, 3 + random.nextInt(4)));
        TreasureChestLoot.populateLoot(container, random, prize, extras);
    }
}
