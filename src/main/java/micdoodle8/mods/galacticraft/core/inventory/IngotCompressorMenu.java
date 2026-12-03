/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.inventory;

import micdoodle8.mods.galacticraft.core.GCBlocks;
import micdoodle8.mods.galacticraft.core.GCMenus;
import micdoodle8.mods.galacticraft.core.tile.IngotCompressorBlockEntity;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.items.SlotItemHandler;

public class IngotCompressorMenu extends AbstractMachineMenu<IngotCompressorBlockEntity> {
    public IngotCompressorMenu(int containerId, Inventory playerInventory, FriendlyByteBuf buf) {
        this(containerId, playerInventory, getMachine(playerInventory, buf.readBlockPos()));
    }

    public IngotCompressorMenu(int containerId, Inventory playerInventory, IngotCompressorBlockEntity machine) {
        super(GCMenus.COMPRESSOR.get(), containerId, playerInventory, machine, 11);
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                this.addSlot(new SlotItemHandler(machine.getInventory(), col + row * 3, 19 + col * 18, 18 + row * 18));
            }
        }
        this.addSlot(new SlotItemHandler(machine.getInventory(), IngotCompressorBlockEntity.FUEL_SLOT, 55, 75));
        this.addSlot(new SlotItemHandler(machine.getInventory(), IngotCompressorBlockEntity.OUTPUT_SLOT, 138, 38));
        addPlayerInventory(playerInventory, 8, 104);
    }

    public int getBurnTicks() {
        return getExtraData(0);
    }

    @Override
    protected Block getExpectedBlock() {
        return GCBlocks.COMPRESSOR.get();
    }
}
