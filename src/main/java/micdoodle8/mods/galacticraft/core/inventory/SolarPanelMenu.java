/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.inventory;

import micdoodle8.mods.galacticraft.core.GCMenus;
import micdoodle8.mods.galacticraft.core.tile.SolarPanelBlockEntity;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.items.SlotItemHandler;

public class SolarPanelMenu extends AbstractMachineMenu<SolarPanelBlockEntity> {
    public SolarPanelMenu(int containerId, Inventory playerInventory, FriendlyByteBuf buf) {
        this(containerId, playerInventory, getMachine(playerInventory, buf.readBlockPos()));
    }

    public SolarPanelMenu(int containerId, Inventory playerInventory, SolarPanelBlockEntity machine) {
        super(GCMenus.SOLAR_PANEL.get(), containerId, playerInventory, machine, 1);
        this.addSlot(new SlotItemHandler(machine.getInventory(), 0, 152, 83));
        addPlayerInventory(playerInventory, 8, 119);
    }

    public int getGeneratedPerTick() {
        return getExtraData(0);
    }

    @Override
    protected Block getExpectedBlock() {
        return machine.getBlockState().getBlock();
    }
}