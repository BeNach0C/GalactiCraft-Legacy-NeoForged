/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.worldgen;

import java.util.List;
import micdoodle8.mods.galacticraft.core.GCItems;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * Generates Tier 1 Moon Dungeon Treasure Chest loot including schematics and spacecraft materials.
 */
public final class TreasureChestLoot {
    private TreasureChestLoot() {
    }

    public static void populateTier1Loot(Container container, RandomSource random) {
        ItemStack schematic = random.nextBoolean()
                ? new ItemStack(GCItems.SCHEMATIC_BUGGY.get())
                : new ItemStack(GCItems.SCHEMATIC_ROCKET_T2.get());
        List<ItemStack> extras = List.of(
                new ItemStack(GCItems.HEAVY_PLATING_T1.get(), 4 + random.nextInt(5)),
                new ItemStack(GCItems.COMPRESSED_STEEL.get(), 4 + random.nextInt(5)),
                new ItemStack(GCItems.COMPRESSED_ALUMINUM.get(), 4 + random.nextInt(5)),
                new ItemStack(GCItems.CHEESE_CURD.get(), 4 + random.nextInt(5)),
                new ItemStack(GCItems.BATTERY.get()),
                new ItemStack(GCItems.FUEL_CANISTER.get()),
                new ItemStack(Items.IRON_INGOT, 4 + random.nextInt(5)));
        populateLoot(container, random, schematic, extras);
    }

    public static void populateLoot(
            Container container, RandomSource random, ItemStack guaranteedSchematic, List<ItemStack> extras) {
        if (!guaranteedSchematic.isEmpty()) {
            placeInRandomEmptySlot(container, guaranteedSchematic.copy(), random);
        }
        for (ItemStack extra : extras) {
            if (!extra.isEmpty()) {
                placeInRandomEmptySlot(container, extra.copy(), random);
            }
        }
    }

    private static void placeInRandomEmptySlot(Container container, ItemStack stack, RandomSource random) {
        int size = container.getContainerSize();
        for (int attempt = 0; attempt < size * 2; attempt++) {
            int slot = random.nextInt(size);
            if (container.getItem(slot).isEmpty()) {
                container.setItem(slot, stack);
                return;
            }
        }
        for (int slot = 0; slot < size; slot++) {
            if (container.getItem(slot).isEmpty()) {
                container.setItem(slot, stack);
                return;
            }
        }
    }
}
