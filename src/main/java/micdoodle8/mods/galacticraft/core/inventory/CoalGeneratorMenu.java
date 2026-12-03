/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.inventory;

import micdoodle8.mods.galacticraft.core.GCBlocks;
import micdoodle8.mods.galacticraft.core.GCMenus;
import micdoodle8.mods.galacticraft.core.tile.CoalGeneratorBlockEntity;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.items.SlotItemHandler;

public class CoalGeneratorMenu extends AbstractMachineMenu<CoalGeneratorBlockEntity> {
    public CoalGeneratorMenu(int containerId, Inventory playerInventory, FriendlyByteBuf buf) {
        this(containerId, playerInventory, getMachine(playerInventory, buf.readBlockPos()));
    }

    public CoalGeneratorMenu(int containerId, Inventory playerInventory, CoalGeneratorBlockEntity machine) {
        super(GCMenus.COAL_GENERATOR.get(), containerId, playerInventory, machine, 1);
        this.addSlot(new SlotItemHandler(machine.getInventory(), 0, 33, 34));
        addPlayerInventory(playerInventory, 8, 84);
    }

    public int getHeatPercent() {
        return getExtraData(0);
    }

    @Override
    protected Block getExpectedBlock() {
        return GCBlocks.COAL_GENERATOR.get();
    }
}
