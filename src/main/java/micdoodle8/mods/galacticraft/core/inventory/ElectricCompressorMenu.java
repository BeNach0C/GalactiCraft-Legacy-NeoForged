/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.inventory;

import micdoodle8.mods.galacticraft.core.GCBlocks;
import micdoodle8.mods.galacticraft.core.GCMenus;
import micdoodle8.mods.galacticraft.core.tile.ElectricCompressorBlockEntity;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.items.SlotItemHandler;

public class ElectricCompressorMenu extends AbstractMachineMenu<ElectricCompressorBlockEntity> {
    public ElectricCompressorMenu(int containerId, Inventory playerInventory, FriendlyByteBuf buf) {
        this(containerId, playerInventory, getMachine(playerInventory, buf.readBlockPos()));
    }

    public ElectricCompressorMenu(int containerId, Inventory playerInventory, ElectricCompressorBlockEntity machine) {
        super(GCMenus.ELECTRIC_COMPRESSOR.get(), containerId, playerInventory, machine, 12);
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                this.addSlot(new SlotItemHandler(machine.getInventory(), col + row * 3, 25 + col * 18, 17 + row * 18));
            }
        }
        this.addSlot(new SlotItemHandler(machine.getInventory(), ElectricCompressorBlockEntity.BATTERY_SLOT, 62, 86));
        this.addSlot(new SlotItemHandler(machine.getInventory(), ElectricCompressorBlockEntity.OUTPUT_SLOT_1, 138, 29));
        this.addSlot(new SlotItemHandler(machine.getInventory(), ElectricCompressorBlockEntity.OUTPUT_SLOT_2, 138, 47));
        addPlayerInventory(playerInventory, 8, 117);
    }

    @Override
    protected Block getExpectedBlock() {
        return GCBlocks.ELECTRIC_COMPRESSOR.get();
    }
}
