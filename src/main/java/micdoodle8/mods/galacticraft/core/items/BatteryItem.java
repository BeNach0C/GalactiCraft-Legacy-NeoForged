/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.items;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.TooltipContext;
import net.neoforged.neoforge.energy.IEnergyStorage;
import micdoodle8.mods.galacticraft.core.GCDataComponents;

import java.util.List;

public class BatteryItem extends Item {
    public static final int CAPACITY = 15_000;
    public static final int MAX_TRANSFER = 15_000;

    public BatteryItem(Properties properties) {
        super(properties.stacksTo(1).component(GCDataComponents.ENERGY.get(), 0));
    }

    public static int getEnergy(ItemStack stack) {
        return Math.max(0, Math.min(CAPACITY, stack.getOrDefault(GCDataComponents.ENERGY.get(), 0)));
    }

    public static void setEnergy(ItemStack stack, int energy) {
        stack.set(GCDataComponents.ENERGY.get(), Math.max(0, Math.min(CAPACITY, energy)));
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return true;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        return Math.round(13.0F * getEnergy(stack) / CAPACITY);
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return 0x00E5FF;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.literal(getEnergy(stack) + " / " + CAPACITY + " gJ"));
    }

    public static IEnergyStorage createEnergyStorage(ItemStack stack) {
        return new IEnergyStorage() {
            @Override
            public int receiveEnergy(int maxReceive, boolean simulate) {
                if (maxReceive <= 0) return 0;
                int energy = getEnergy(stack);
                int energyReceived = Math.min(CAPACITY - energy, Math.min(MAX_TRANSFER, maxReceive));
                if (!simulate && energyReceived > 0) {
                    setEnergy(stack, energy + energyReceived);
                }
                return energyReceived;
            }

            @Override
            public int extractEnergy(int maxExtract, boolean simulate) {
                if (maxExtract <= 0) return 0;
                int energy = getEnergy(stack);
                int energyExtracted = Math.min(energy, Math.min(MAX_TRANSFER, maxExtract));
                if (!simulate && energyExtracted > 0) {
                    setEnergy(stack, energy - energyExtracted);
                }
                return energyExtracted;
            }

            @Override
            public int getEnergyStored() {
                return getEnergy(stack);
            }

            @Override
            public int getMaxEnergyStored() {
                return CAPACITY;
            }

            @Override
            public boolean canExtract() {
                return true;
            }

            @Override
            public boolean canReceive() {
                return true;
            }
        };
    }
}