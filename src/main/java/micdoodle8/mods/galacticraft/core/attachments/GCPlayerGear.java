/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.attachments;

import micdoodle8.mods.galacticraft.core.GCItems;
import micdoodle8.mods.galacticraft.core.items.InfiniteOxygenCanisterItem;
import micdoodle8.mods.galacticraft.core.items.OxygenTankItem;
import micdoodle8.mods.galacticraft.core.items.ParachuteItem;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.util.INBTSerializable;
import net.neoforged.neoforge.items.ItemStackHandler;

/**
 * 11-slot Galacticraft extended player gear inventory attached to players and preserved on death:
 * 0=Mask, 1=Gear, 2=Tank1, 3=Tank2, 4=Parachute, 5=FreqModule, 6..9=ThermalPadding, 10=Shield.
 */
public class GCPlayerGear implements INBTSerializable<CompoundTag> {
    public static final int SLOT_MASK = 0;
    public static final int SLOT_GEAR = 1;
    public static final int SLOT_TANK_1 = 2;
    public static final int SLOT_TANK_2 = 3;
    public static final int SLOT_PARACHUTE = 4;
    public static final int SLOT_FREQUENCY_MODULE = 5;
    public static final int SIZE = 11;

    private final ItemStackHandler inventory = new ItemStackHandler(SIZE) {
        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return switch (slot) {
                case SLOT_MASK -> stack.is(GCItems.OXYGEN_MASK.get());
                case SLOT_GEAR -> stack.is(GCItems.OXYGEN_GEAR.get());
                case SLOT_TANK_1, SLOT_TANK_2 ->
                        stack.getItem() instanceof OxygenTankItem || stack.getItem() instanceof InfiniteOxygenCanisterItem;
                case SLOT_PARACHUTE -> stack.getItem() instanceof ParachuteItem;
                case SLOT_FREQUENCY_MODULE -> stack.is(GCItems.FREQUENCY_MODULE.get());
                default -> true;
            };
        }

        @Override
        public int getSlotLimit(int slot) {
            return 1;
        }
    };

    public ItemStackHandler getInventory() {
        return inventory;
    }

    public boolean hasMaskAndGear() {
        return inventory.getStackInSlot(SLOT_MASK).is(GCItems.OXYGEN_MASK.get())
                && inventory.getStackInSlot(SLOT_GEAR).is(GCItems.OXYGEN_GEAR.get());
    }

    public boolean hasParachute() {
        return inventory.getStackInSlot(SLOT_PARACHUTE).getItem() instanceof ParachuteItem;
    }

    @Override
    public CompoundTag serializeNBT(HolderLookup.Provider registries) {
        return inventory.serializeNBT(registries);
    }

    @Override
    public void deserializeNBT(HolderLookup.Provider registries, CompoundTag nbt) {
        inventory.deserializeNBT(registries, nbt);
    }
}
