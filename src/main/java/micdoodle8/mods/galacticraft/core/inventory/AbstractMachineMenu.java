/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.inventory;

import micdoodle8.mods.galacticraft.core.tile.AbstractMachineBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;

public abstract class AbstractMachineMenu<T extends AbstractMachineBlockEntity> extends AbstractContainerMenu {
    protected final T machine;
    protected final ContainerData data;
    private final int machineSlotCount;

    protected AbstractMachineMenu(
            MenuType<?> menuType,
            int containerId,
            Inventory playerInventory,
            T machine,
            int machineSlotCount) {
        super(menuType, containerId);
        this.machine = machine;
        this.data = machine.getContainerData();
        this.machineSlotCount = machineSlotCount;
        this.addDataSlots(this.data);
    }

    @SuppressWarnings("unchecked")
    protected static <T extends AbstractMachineBlockEntity> T getMachine(Inventory playerInventory, BlockPos pos) {
        BlockEntity be = playerInventory.player.level().getBlockEntity(pos);
        return (T) be;
    }

    protected void addPlayerInventory(Inventory playerInventory, int startX, int startY) {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                this.addSlot(new Slot(playerInventory, col + row * 9 + 9, startX + col * 18, startY + row * 18));
            }
        }
        for (int col = 0; col < 9; col++) {
            this.addSlot(new Slot(playerInventory, col, startX + col * 18, startY + 58));
        }
    }

    public T getMachine() {
        return machine;
    }

    public int getEnergy() {
        return ((data.get(1) & 0xFFFF) << 16) | (data.get(0) & 0xFFFF);
    }

    public int getMaxEnergy() {
        return Math.max(1, ((data.get(3) & 0xFFFF) << 16) | (data.get(2) & 0xFFFF));
    }

    public int getProcess() {
        return data.get(4);
    }

    public int getMaxProcess() {
        return data.get(5);
    }

    protected int getExtraData(int extraIndex) {
        return data.get(6 + extraIndex);
    }

    protected abstract Block getExpectedBlock();

    @Override
    public boolean stillValid(Player player) {
        if (machine == null || machine.getLevel() == null) {
            return false;
        }
        return stillValid(ContainerLevelAccess.create(machine.getLevel(), machine.getBlockPos()), player, getExpectedBlock());
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack result = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot.hasItem()) {
            ItemStack stack = slot.getItem();
            result = stack.copy();
            int totalSlots = this.slots.size();
            if (index < machineSlotCount) {
                if (!this.moveItemStackTo(stack, machineSlotCount, totalSlots, true)) {
                    return ItemStack.EMPTY;
                }
            } else {
                if (!this.moveItemStackTo(stack, 0, machineSlotCount, false)) {
                    return ItemStack.EMPTY;
                }
            }
            if (stack.isEmpty()) {
                slot.setByPlayer(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
            if (stack.getCount() == result.getCount()) {
                return ItemStack.EMPTY;
            }
            slot.onTake(player, stack);
        }
        return result;
    }
}
