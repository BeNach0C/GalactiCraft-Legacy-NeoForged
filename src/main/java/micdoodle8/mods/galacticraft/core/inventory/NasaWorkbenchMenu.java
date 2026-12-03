/*
 * MIT License
 *
 * Copyright (c) 2024 Micdoodle8
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */
package micdoodle8.mods.galacticraft.core.inventory;

import micdoodle8.mods.galacticraft.core.tile.NasaWorkbenchBlockEntity;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.SlotItemHandler;

public class NasaWorkbenchMenu extends AbstractContainerMenu {
    private final NasaWorkbenchBlockEntity be;

    public NasaWorkbenchMenu(int containerId, Inventory playerInventory, FriendlyByteBuf buf) {
        this(containerId, playerInventory, (NasaWorkbenchBlockEntity) playerInventory.player.level().getBlockEntity(buf.readBlockPos()));
    }

    public NasaWorkbenchMenu(int containerId, Inventory playerInventory, NasaWorkbenchBlockEntity be) {
        super(be.getMenuType(), containerId);
        this.be = be;

        // Input slots (0-16)
        // Cone slot
        this.addSlot(new SlotItemHandler(be.getInventory(), 0, 48, 19));

        // Body left slots (1-4)
        for (int i = 0; i < 4; i++) {
            this.addSlot(new SlotItemHandler(be.getInventory(), 1 + i, 39, 37 + i * 18));
        }

        // Body right slots (5-8)
        for (int i = 0; i < 4; i++) {
            this.addSlot(new SlotItemHandler(be.getInventory(), 5 + i, 57, 37 + i * 18));
        }

        // Fin slots
        this.addSlot(new SlotItemHandler(be.getInventory(), 9, 21, 91));  // Left fin 1
        this.addSlot(new SlotItemHandler(be.getInventory(), 10, 21, 109)); // Left fin 2
        this.addSlot(new SlotItemHandler(be.getInventory(), 11, 48, 109)); // Engine
        this.addSlot(new SlotItemHandler(be.getInventory(), 12, 75, 91)); // Right fin 1
        this.addSlot(new SlotItemHandler(be.getInventory(), 13, 75, 109)); // Right fin 2

        // Addon slots (14-16)
        for (int i = 0; i < 3; i++) {
            this.addSlot(new SlotItemHandler(be.getInventory(), 14 + i, 93 + i * 26, 12));
        }

        // Output slot (17)
        this.addSlot(new SlotItemHandler(be.getInventory(), 17, 142, 96) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return false;
            }

            @Override
            public void onTake(Player player, ItemStack stack) {
                super.onTake(player, stack);
                if (!player.level().isClientSide) {
                    be.consumeInputsOnCraft();
                }
            }
        });

        // Player inventory 3x9 (8 + col*18, 138 + row*18)
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                this.addSlot(new Slot(playerInventory, col + row * 9 + 9, 8 + col * 18, 138 + row * 18));
            }
        }

        // Hotbar (8 + col*18, 196)
        for (int col = 0; col < 9; col++) {
            this.addSlot(new Slot(playerInventory, col, 8 + col * 18, 196));
        }
    }

    @Override
    public boolean stillValid(Player player) {
        return be != null && !be.isRemoved()
                && player.distanceToSqr(be.getBlockPos().getCenter()) <= 64.0;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack itemstack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);

        if (slot != null && slot.hasItem()) {
            ItemStack itemstack1 = slot.getItem();
            itemstack = itemstack1.copy();

            if (index == 17) { // Output slot
                if (!this.moveItemStackTo(itemstack1, 18, 54, true)) {
                    return ItemStack.EMPTY;
                }
                slot.onQuickCraft(itemstack1, itemstack);
            } else if (index >= 18) { // From player inventory to workbench
                if (!this.moveItemStackTo(itemstack1, 0, 17, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (!this.moveItemStackTo(itemstack1, 18, 54, false)) { // From workbench to player inventory
                return ItemStack.EMPTY;
            }

            if (itemstack1.isEmpty()) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }

            if (index == 17) {
                slot.onTake(player, itemstack1);
            }
        }

        return itemstack;
    }
}