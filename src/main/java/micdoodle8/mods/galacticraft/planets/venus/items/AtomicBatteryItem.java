/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.venus.items;

import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

/**
 * Endgame Radioisotope Atomic Battery item (1,000,000 FE slow trickle source).
 */
public class AtomicBatteryItem extends Item {
    public static final int CAPACITY_FE = 1_000_000;

    public AtomicBatteryItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public void appendHoverText(
            ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.literal("Radioisotope Power Cell (" + CAPACITY_FE + " FE)").withStyle(ChatFormatting.GREEN));
    }
}
