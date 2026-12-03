/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.inventory;

import micdoodle8.mods.galacticraft.core.GCAttachments;
import micdoodle8.mods.galacticraft.core.GCMenus;
import micdoodle8.mods.galacticraft.core.attachments.GCPlayerGear;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.neoforged.neoforge.items.SlotItemHandler;

public class ExtendedInventoryMenu extends AbstractContainerMenu {
    private static final EquipmentSlot[] ARMOR_SLOTS = {
            EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET
    };
    private static final int EXTENDED_START = 4;
    private static final int PLAYER_INV_START = EXTENDED_START + GCPlayerGear.SIZE;

    public ExtendedInventoryMenu(int containerId, Inventory playerInventory, FriendlyByteBuf buf) {
        this(containerId, playerInventory);
    }

    public ExtendedInventoryMenu(int containerId, Inventory playerInventory) {
        super(GCMenus.EXTENDED_INVENTORY.get(), containerId);
        Player player = playerInventory.player;
        GCPlayerGear gear = player.getData(GCAttachments.PLAYER_GEAR.get());
        ItemStackHandler gearInv = gear.getInventory();

        // 0..3: Player armor slots (same placement as Legacy ContainerExtendedInventory)
        for (int i = 0; i < 4; i++) {
            final EquipmentSlot eqSlot = ARMOR_SLOTS[i];
            this.addSlot(new Slot(playerInventory, 39 - i, 61, 8 + i * 18) {
                @Override
                public int getMaxStackSize() {
                    return 1;
                }

                @Override
                public boolean mayPlace(ItemStack stack) {
                    return stack.canEquip(eqSlot, player);
                }
            });
        }

        // 4..14: 11 Galacticraft Gear slots
        this.addSlot(new SlotItemHandler(gearInv, 0, 125, 26));
        this.addSlot(new SlotItemHandler(gearInv, 1, 125, 44));
        this.addSlot(new SlotItemHandler(gearInv, 2, 116, 62));
        this.addSlot(new SlotItemHandler(gearInv, 3, 134, 62));
        this.addSlot(new SlotItemHandler(gearInv, 4, 143, 26));
        this.addSlot(new SlotItemHandler(gearInv, 5, 107, 26));
        for (int i = 0; i < 4; i++) {
            this.addSlot(new SlotItemHandler(gearInv, 6 + i, 79, 8 + i * 18));
        }
        this.addSlot(new SlotItemHandler(gearInv, 10, 125, 8));

        // 15..50: Player main inventory & hotbar
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                this.addSlot(new Slot(playerInventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }
        for (int col = 0; col < 9; col++) {
            this.addSlot(new Slot(playerInventory, col, 8 + col * 18, 142));
        }
    }

    @Override
    public boolean stillValid(Player player) {
        return player.isAlive();
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack copy = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot.hasItem()) {
            ItemStack stack = slot.getItem();
            copy = stack.copy();
            int totalSlots = this.slots.size();
            if (index < PLAYER_INV_START) {
                if (!this.moveItemStackTo(stack, PLAYER_INV_START, totalSlots, true)) {
                    return ItemStack.EMPTY;
                }
            } else {
                if (!this.moveItemStackTo(stack, 0, PLAYER_INV_START, false)) {
                    return ItemStack.EMPTY;
                }
            }
            if (stack.isEmpty()) {
                slot.setByPlayer(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
            if (stack.getCount() == copy.getCount()) {
                return ItemStack.EMPTY;
            }
            slot.onTake(player, stack);
        }
        return copy;
    }
}
