/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars.worldgen;

import java.util.List;
import micdoodle8.mods.galacticraft.core.GCItems;
import micdoodle8.mods.galacticraft.core.worldgen.TreasureChestLoot;
import micdoodle8.mods.galacticraft.planets.mars.MarsItems;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * Tier 2 Mars Dungeon Treasure Chest loot table generator.
 */
public final class MarsTreasureChestLoot {
    private MarsTreasureChestLoot() {
    }

    public static void populateTier2Loot(Container container, RandomSource random) {
        ItemStack schematic = switch (random.nextInt(3)) {
            case 0 -> new ItemStack(MarsItems.SCHEMATIC_ROCKET_T3.get());
            case 1 -> new ItemStack(MarsItems.SCHEMATIC_CARGO_ROCKET.get());
            default -> new ItemStack(MarsItems.SCHEMATIC_ASTRO_MINER.get());
        };
        List<ItemStack> extras = List.of(
                new ItemStack(MarsItems.HEAVY_PLATING_T2.get(), 4 + random.nextInt(5)),
                new ItemStack(MarsItems.DESH_INGOT.get(), 4 + random.nextInt(5)),
                new ItemStack(MarsItems.COMPRESSED_DESH.get(), 3 + random.nextInt(4)),
                new ItemStack(GCItems.CHEESEBURGER.get(), 2 + random.nextInt(3)),
                new ItemStack(GCItems.OXYGEN_TANK_HEAVY.get()),
                new ItemStack(Items.DIAMOND, 2 + random.nextInt(4)));
        TreasureChestLoot.populateLoot(container, random, schematic, extras);
    }
}
