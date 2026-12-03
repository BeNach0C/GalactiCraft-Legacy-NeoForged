/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.items;

import java.util.List;
import micdoodle8.mods.galacticraft.core.GCDataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

/**
 * Portable oxygen tank item storing compressed oxygen in {@link GCDataComponents#OXYGEN}.
 */
public class OxygenTankItem extends Item {
    private final int maxOxygen;

    public OxygenTankItem(int maxOxygen, Properties properties) {
        super(properties.stacksTo(1).component(GCDataComponents.OXYGEN, maxOxygen));
        this.maxOxygen = maxOxygen;
    }

    public int getMaxOxygen() {
        return maxOxygen;
    }

    public int getOxygenStored(ItemStack stack) {
        return Mth.clamp(stack.getOrDefault(GCDataComponents.OXYGEN.get(), maxOxygen), 0, maxOxygen);
    }

    public void setOxygenStored(ItemStack stack, int amount) {
        stack.set(GCDataComponents.OXYGEN.get(), Mth.clamp(amount, 0, maxOxygen));
    }

    public int consumeOxygen(ItemStack stack, int amount) {
        int stored = getOxygenStored(stack);
        int consumed = Math.min(stored, amount);
        if (consumed > 0) {
            setOxygenStored(stack, stored - consumed);
        }
        return consumed;
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return true;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        return Math.round(13.0F * getOxygenStored(stack) / Math.max(1.0F, maxOxygen));
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return 0x55FFFF;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.literal("Oxygen: " + getOxygenStored(stack) + " / " + maxOxygen));
    }
}
