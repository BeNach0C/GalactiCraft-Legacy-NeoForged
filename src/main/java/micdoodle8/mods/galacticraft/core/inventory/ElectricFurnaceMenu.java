/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.inventory;

import micdoodle8.mods.galacticraft.core.tile.ElectricFurnaceBlockEntity;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.items.SlotItemHandler;

public class ElectricFurnaceMenu extends AbstractMachineMenu<ElectricFurnaceBlockEntity> {
    public ElectricFurnaceMenu(int containerId, Inventory playerInventory, FriendlyByteBuf buf) {
        this(containerId, playerInventory, getMachine(playerInventory, buf.readBlockPos()));
    }

    public ElectricFurnaceMenu(int containerId, Inventory playerInventory, ElectricFurnaceBlockEntity machine) {
        super(machine.getMenuType(), containerId, playerInventory, machine, machine.isArc() ? 4 : 3);
        this.addSlot(new SlotItemHandler(machine.getInventory(), 0, 8, 49));
        this.addSlot(new SlotItemHandler(machine.getInventory(), 1, 56, 25));
        this.addSlot(new SlotItemHandler(machine.getInventory(), 2, 109, 25));
        if (machine.isArc()) {
            this.addSlot(new SlotItemHandler(machine.getInventory(), 3, 127, 25));
        }
        addPlayerInventory(playerInventory, 8, 84);
    }

    @Override
    protected Block getExpectedBlock() {
        return machine.getBlockState().getBlock();
    }
}