/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.inventory;

import micdoodle8.mods.galacticraft.core.tile.RefineryBlockEntity;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.items.SlotItemHandler;

public class RefineryMenu extends AbstractMachineMenu<RefineryBlockEntity> {
    public RefineryMenu(int containerId, Inventory playerInventory, FriendlyByteBuf buf) {
        this(containerId, playerInventory, getMachine(playerInventory, buf.readBlockPos()));
    }

    public RefineryMenu(int containerId, Inventory playerInventory, RefineryBlockEntity machine) {
        super(machine.getMenuType(), containerId, playerInventory, machine, 3);
        this.addSlot(new SlotItemHandler(machine.getInventory(), 0, 38, 51));
        this.addSlot(new SlotItemHandler(machine.getInventory(), 1, 7, 7));
        this.addSlot(new SlotItemHandler(machine.getInventory(), 2, 153, 7));
        addPlayerInventory(playerInventory, 8, 86);
    }

    public int getOilAmount() {
        return getExtraData(0);
    }

    public int getFuelAmount() {
        return getExtraData(1);
    }

    @Override
    protected Block getExpectedBlock() {
        return machine.getBlockState().getBlock();
    }
}