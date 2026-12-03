/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.inventory;

import micdoodle8.mods.galacticraft.core.tile.EnergyStorageModuleBlockEntity;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.items.SlotItemHandler;

public class EnergyStorageMenu extends AbstractMachineMenu<EnergyStorageModuleBlockEntity> {
    public EnergyStorageMenu(int containerId, Inventory playerInventory, FriendlyByteBuf buf) {
        this(containerId, playerInventory, getMachine(playerInventory, buf.readBlockPos()));
    }

    public EnergyStorageMenu(int containerId, Inventory playerInventory, EnergyStorageModuleBlockEntity machine) {
        super(machine.getMenuType(), containerId, playerInventory, machine, 2);
        this.addSlot(new SlotItemHandler(machine.getInventory(), 0, 33, 24));
        this.addSlot(new SlotItemHandler(machine.getInventory(), 1, 33, 48));
        addPlayerInventory(playerInventory, 8, 84);
    }

    @Override
    protected Block getExpectedBlock() {
        return machine.getBlockState().getBlock();
    }
}