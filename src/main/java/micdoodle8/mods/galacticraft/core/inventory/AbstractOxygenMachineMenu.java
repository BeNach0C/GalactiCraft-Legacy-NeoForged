/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.inventory;

import micdoodle8.mods.galacticraft.core.tile.AbstractOxygenMachineBlockEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

public abstract class AbstractOxygenMachineMenu<T extends AbstractOxygenMachineBlockEntity> extends AbstractMachineMenu<T> {
    protected AbstractOxygenMachineMenu(
            MenuType<?> menuType,
            int containerId,
            Inventory playerInventory,
            T machine,
            int machineSlotCount) {
        super(menuType, containerId, playerInventory, machine, machineSlotCount);
    }

    public int getOxygenStored() {
        return ((getExtraData(1) & 0xFFFF) << 16) | (getExtraData(0) & 0xFFFF);
    }

    public int getMaxOxygen() {
        return Math.max(1, ((getExtraData(3) & 0xFFFF) << 16) | (getExtraData(2) & 0xFFFF));
    }

    protected int getOxygenExtraData(int index) {
        return getExtraData(4 + index);
    }
}
