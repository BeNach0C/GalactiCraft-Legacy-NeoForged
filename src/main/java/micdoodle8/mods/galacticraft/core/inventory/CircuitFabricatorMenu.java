/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.inventory;

import micdoodle8.mods.galacticraft.core.tile.CircuitFabricatorBlockEntity;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.items.SlotItemHandler;

public class CircuitFabricatorMenu extends AbstractMachineMenu<CircuitFabricatorBlockEntity> {
    public CircuitFabricatorMenu(int containerId, Inventory playerInventory, FriendlyByteBuf buf) {
        this(containerId, playerInventory, getMachine(playerInventory, buf.readBlockPos()));
    }

    public CircuitFabricatorMenu(int containerId, Inventory playerInventory, CircuitFabricatorBlockEntity machine) {
        super(machine.getMenuType(), containerId, playerInventory, machine, 7);
        this.addSlot(new SlotItemHandler(machine.getInventory(), 0, 6, 69));
        this.addSlot(new SlotItemHandler(machine.getInventory(), 1, 15, 17));
        this.addSlot(new SlotItemHandler(machine.getInventory(), 2, 74, 46));
        this.addSlot(new SlotItemHandler(machine.getInventory(), 3, 74, 64));
        this.addSlot(new SlotItemHandler(machine.getInventory(), 4, 122, 46));
        this.addSlot(new SlotItemHandler(machine.getInventory(), 5, 145, 20));
        this.addSlot(new SlotItemHandler(machine.getInventory(), 6, 152, 86));
        addPlayerInventory(playerInventory, 8, 110);
    }

    @Override
    protected Block getExpectedBlock() {
        return machine.getBlockState().getBlock();
    }
}