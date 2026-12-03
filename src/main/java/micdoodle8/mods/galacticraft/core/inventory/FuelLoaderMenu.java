/*
 * Copyright (c) 2024 Galacticraft
 * Licensed under the MIT license.
 *
 * See LICENSE.md for more information.
 */

package micdoodle8.mods.galacticraft.core.inventory;

import micdoodle8.mods.galacticraft.core.tile.FuelLoaderBlockEntity;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.items.SlotItemHandler;

public class FuelLoaderMenu extends AbstractMachineMenu<FuelLoaderBlockEntity> {
    public FuelLoaderMenu(int containerId, Inventory playerInventory, FriendlyByteBuf buf) {
        this(containerId, playerInventory, getMachine(playerInventory, buf.readBlockPos()));
    }

    public FuelLoaderMenu(int containerId, Inventory playerInventory, FuelLoaderBlockEntity machine) {
        super(machine.getMenuType(), containerId, playerInventory, machine, 2);
        this.addSlot(new SlotItemHandler(machine.getInventory(), 0, 51, 55));
        this.addSlot(new SlotItemHandler(machine.getInventory(), 1, 7, 12));
        addPlayerInventory(playerInventory, 8, 89);
    }

    public int getFuelAmount() {
        return getExtraData(0);
    }

    @Override
    protected Block getExpectedBlock() {
        return machine.getBlockState().getBlock();
    }
}