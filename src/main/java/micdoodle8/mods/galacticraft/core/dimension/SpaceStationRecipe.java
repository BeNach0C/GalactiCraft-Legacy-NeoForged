/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.dimension;

import micdoodle8.mods.galacticraft.core.GCItems;
import micdoodle8.mods.galacticraft.core.GCTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.Tags;

/**
 * Legacy Overworld Space Station creation requirements: 32 Tin, 16 Aluminum, 24 Iron, 1 Advanced Wafer.
 */
public final class SpaceStationRecipe {
    public static final int TIN_REQUIRED = 32;
    public static final int ALUMINUM_REQUIRED = 16;
    public static final int IRON_REQUIRED = 24;
    public static final int WAFER_REQUIRED = 1;

    private SpaceStationRecipe() {
    }

    public static boolean canCraft(Player player) {
        if (player.isCreative()) {
            return true;
        }
        Inventory inv = player.getInventory();
        return countTag(inv, GCTags.Items.INGOTS_TIN) >= TIN_REQUIRED
                && countTag(inv, GCTags.Items.INGOTS_ALUMINUM) >= ALUMINUM_REQUIRED
                && countTag(inv, Tags.Items.INGOTS_IRON) >= IRON_REQUIRED
                && countItem(inv, GCItems.WAFER_ADVANCED.get()) >= WAFER_REQUIRED;
    }

    public static boolean consumeIngredients(Player player) {
        if (player.isCreative()) {
            return true;
        }
        if (!canCraft(player)) {
            return false;
        }
        Inventory inv = player.getInventory();
        consumeTag(inv, GCTags.Items.INGOTS_TIN, TIN_REQUIRED);
        consumeTag(inv, GCTags.Items.INGOTS_ALUMINUM, ALUMINUM_REQUIRED);
        consumeTag(inv, Tags.Items.INGOTS_IRON, IRON_REQUIRED);
        consumeItem(inv, GCItems.WAFER_ADVANCED.get(), WAFER_REQUIRED);
        inv.setChanged();
        return true;
    }

    private static int countTag(Inventory inv, TagKey<Item> tag) {
        int total = 0;
        for (int i = 0; i < inv.getContainerSize(); i++) {
            ItemStack stack = inv.getItem(i);
            if (!stack.isEmpty() && stack.is(tag)) {
                total += stack.getCount();
            }
        }
        return total;
    }

    private static int countItem(Inventory inv, Item item) {
        int total = 0;
        for (int i = 0; i < inv.getContainerSize(); i++) {
            ItemStack stack = inv.getItem(i);
            if (!stack.isEmpty() && stack.is(item)) {
                total += stack.getCount();
            }
        }
        return total;
    }

    private static void consumeTag(Inventory inv, TagKey<Item> tag, int amount) {
        int remaining = amount;
        for (int i = 0; i < inv.getContainerSize() && remaining > 0; i++) {
            ItemStack stack = inv.getItem(i);
            if (!stack.isEmpty() && stack.is(tag)) {
                int take = Math.min(remaining, stack.getCount());
                stack.shrink(take);
                remaining -= take;
            }
        }
    }

    private static void consumeItem(Inventory inv, Item item, int amount) {
        int remaining = amount;
        for (int i = 0; i < inv.getContainerSize() && remaining > 0; i++) {
            ItemStack stack = inv.getItem(i);
            if (!stack.isEmpty() && stack.is(item)) {
                int take = Math.min(remaining, stack.getCount());
                stack.shrink(take);
                remaining -= take;
            }
        }
    }
}
