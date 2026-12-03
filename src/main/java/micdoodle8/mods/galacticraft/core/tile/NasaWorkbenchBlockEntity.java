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
package micdoodle8.mods.galacticraft.core.tile;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.GCDataComponents;
import micdoodle8.mods.galacticraft.core.GCItems;
import micdoodle8.mods.galacticraft.core.GCMenus;
import micdoodle8.mods.galacticraft.core.inventory.NasaWorkbenchMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Containers;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;

public class NasaWorkbenchBlockEntity extends BlockEntity implements MenuProvider {
    public static final int OUTPUT_SLOT = 17;
    public static final int TOTAL_SLOTS = 18;

    private final ItemStackHandler inventory;
    private boolean updatingOutput = false;

    public NasaWorkbenchBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        this.inventory = new ItemStackHandler(TOTAL_SLOTS) {
            @Override
            protected void onContentsChanged(int slot) {
                setChanged();
                if (slot != OUTPUT_SLOT) {
                    updateResult();
                }
            }

            @Override
            public boolean isItemValid(int slot, ItemStack stack) {
                return slot != OUTPUT_SLOT;
            }
        };
    }

    public void updateResult() {
        if (updatingOutput) {
            return;
        }
        updatingOutput = true;

        try {
            ItemStack cone = inventory.getStackInSlot(0);
            Item heavyPlating = GCItems.HEAVY_PLATING_T1.get();
            Item fin = GCItems.ROCKET_FINS.get();

            boolean allBodyPlating = true;
            for (int i = 1; i <= 8; i++) {
                if (!inventory.getStackInSlot(i).is(heavyPlating)) {
                    allBodyPlating = false;
                    break;
                }
            }

            boolean isRocketPattern = cone.is(GCItems.NOSE_CONE.get())
                    && allBodyPlating
                    && inventory.getStackInSlot(9).is(fin)
                    && inventory.getStackInSlot(10).is(fin)
                    && inventory.getStackInSlot(11).is(GCItems.ROCKET_ENGINE_T1.get())
                    && inventory.getStackInSlot(12).is(fin)
                    && inventory.getStackInSlot(13).is(fin)
                    && isEmptyOrItem(14, Items.CHEST)
                    && isEmptyOrItem(15, Items.CHEST)
                    && isEmptyOrItem(16, Items.CHEST);

            if (isRocketPattern) {
                setVehicleOutput(Constants.rl("rocket_t1"));
                return;
            }

            Item platingT2 = BuiltInRegistries.ITEM
                    .getOptional(Constants.rl(Constants.MOD_ID_PLANETS, "heavy_plating_t2")).orElse(Items.AIR);
            Item finsT2 = BuiltInRegistries.ITEM
                    .getOptional(Constants.rl(Constants.MOD_ID_PLANETS, "rocket_fins_t2")).orElse(Items.AIR);
            if (platingT2 != Items.AIR && finsT2 != Items.AIR
                    && cone.is(GCItems.NOSE_CONE.get())
                    && allSlotsMatch(1, 8, platingT2)
                    && inventory.getStackInSlot(9).is(finsT2)
                    && inventory.getStackInSlot(10).is(finsT2)
                    && inventory.getStackInSlot(11).is(GCItems.ROCKET_ENGINE_T1.get())
                    && inventory.getStackInSlot(12).is(finsT2)
                    && inventory.getStackInSlot(13).is(finsT2)
                    && isEmptyOrItem(14, Items.CHEST)
                    && isEmptyOrItem(15, Items.CHEST)
                    && isEmptyOrItem(16, Items.CHEST)) {
                setVehicleOutput(Constants.rl(Constants.MOD_ID_PLANETS, "rocket_t2"));
                return;
            }

            Item heavyCone = BuiltInRegistries.ITEM
                    .getOptional(Constants.rl(Constants.MOD_ID_PLANETS, "heavy_nose_cone")).orElse(Items.AIR);
            Item platingT3 = BuiltInRegistries.ITEM
                    .getOptional(Constants.rl(Constants.MOD_ID_PLANETS, "heavy_plating_t3")).orElse(Items.AIR);
            if (heavyCone != Items.AIR && platingT3 != Items.AIR && finsT2 != Items.AIR
                    && cone.is(heavyCone)
                    && allSlotsMatch(1, 8, platingT3)
                    && inventory.getStackInSlot(9).is(finsT2)
                    && inventory.getStackInSlot(10).is(finsT2)
                    && inventory.getStackInSlot(11).is(GCItems.ROCKET_ENGINE_T1.get())
                    && inventory.getStackInSlot(12).is(finsT2)
                    && inventory.getStackInSlot(13).is(finsT2)
                    && isEmptyOrItem(14, Items.CHEST)
                    && isEmptyOrItem(15, Items.CHEST)
                    && isEmptyOrItem(16, Items.CHEST)) {
                setVehicleOutput(Constants.rl(Constants.MOD_ID_PLANETS, "rocket_t3"));
                return;
            }

            Item wheel = GCItems.BUGGY_WHEEL.get();
            Item storage = GCItems.BUGGY_STORAGE.get();
            boolean isBuggyPattern = cone.is(GCItems.BUGGY_SEAT.get())
                    && allBodyPlating
                    && inventory.getStackInSlot(9).is(wheel)
                    && inventory.getStackInSlot(10).is(wheel)
                    && inventory.getStackInSlot(11).is(heavyPlating)
                    && inventory.getStackInSlot(12).is(wheel)
                    && inventory.getStackInSlot(13).is(wheel)
                    && isEmptyOrItem(14, storage)
                    && isEmptyOrItem(15, storage)
                    && isEmptyOrItem(16, storage);

            if (isBuggyPattern) {
                Item buggyItem = BuiltInRegistries.ITEM.getOptional(Constants.rl("buggy")).orElse(Items.AIR);
                if (buggyItem != Items.AIR) {
                    ItemStack result = new ItemStack(buggyItem);
                    result.set(GCDataComponents.CHEST_COUNT.get(), countNonEmptyAddons());
                    result.set(GCDataComponents.FUEL.get(), 0);
                    inventory.setStackInSlot(OUTPUT_SLOT, result);
                    return;
                }
            }

            inventory.setStackInSlot(OUTPUT_SLOT, ItemStack.EMPTY);
        } finally {
            updatingOutput = false;
        }
    }

    private boolean allSlotsMatch(int from, int to, Item expected) {
        for (int i = from; i <= to; i++) {
            if (!inventory.getStackInSlot(i).is(expected)) {
                return false;
            }
        }
        return true;
    }

    private void setVehicleOutput(net.minecraft.resources.ResourceLocation id) {
        Item vehicleItem = BuiltInRegistries.ITEM.getOptional(id).orElse(Items.AIR);
        if (vehicleItem != Items.AIR) {
            ItemStack result = new ItemStack(vehicleItem);
            result.set(GCDataComponents.CHEST_COUNT.get(), countNonEmptyAddons());
            result.set(GCDataComponents.FUEL.get(), 0);
            inventory.setStackInSlot(OUTPUT_SLOT, result);
        } else {
            inventory.setStackInSlot(OUTPUT_SLOT, ItemStack.EMPTY);
        }
    }

    private boolean isEmptyOrItem(int slot, Item expected) {
        ItemStack stack = inventory.getStackInSlot(slot);
        return stack.isEmpty() || stack.is(expected);
    }

    private int countNonEmptyAddons() {
        int count = 0;
        for (int i = 14; i <= 16; i++) {
            if (!inventory.getStackInSlot(i).isEmpty()) {
                count++;
            }
        }
        return count;
    }

    public void consumeInputsOnCraft() {
        for (int i = 0; i <= 16; i++) {
            if (!inventory.getStackInSlot(i).isEmpty()) {
                inventory.extractItem(i, 1, false);
            }
        }
        updateResult();
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("container.galacticraftcore.nasa_workbench");
    }

    @Override
    public AbstractContainerMenu createMenu(int id, Inventory playerInventory, Player player) {
        return new NasaWorkbenchMenu(id, playerInventory, this);
    }

    public ItemStackHandler getInventory() {
        return inventory;
    }

    public void dropItemStack(int slot) {
        if (level != null && !level.isClientSide) {
            ItemStack stack = inventory.getStackInSlot(slot);
            if (!stack.isEmpty()) {
                Containers.dropItemStack(level, worldPosition.getX(), worldPosition.getY(), worldPosition.getZ(), stack.copy());
                inventory.setStackInSlot(slot, ItemStack.EMPTY);
            }
        }
    }

    @Override
    protected void saveAdditional(CompoundTag compound, HolderLookup.Provider registries) {
        super.saveAdditional(compound, registries);
        compound.put("Inventory", inventory.serializeNBT(registries));
    }

    @Override
    protected void loadAdditional(CompoundTag compound, HolderLookup.Provider registries) {
        super.loadAdditional(compound, registries);
        if (compound.contains("Inventory")) {
            inventory.deserializeNBT(registries, compound.getCompound("Inventory"));
        }
        updateResult();
    }

    public MenuType<?> getMenuType() {
        return GCMenus.NASA_WORKBENCH.get();
    }
}
