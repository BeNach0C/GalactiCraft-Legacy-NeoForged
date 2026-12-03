/*
 * Copyright (c) 2023-2024 MicDoodle8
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

import micdoodle8.mods.galacticraft.core.inventory.OxygenStorageModuleMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class OxygenStorageModuleBlockEntity extends AbstractOxygenMachineBlockEntity {
    public static final int OXYGEN_CAPACITY = 60_000;
    public static final int MAX_OUTPUT = 500;
    
    private final Supplier<? extends MenuType<?>> menuTypeSupplier;
    
    public OxygenStorageModuleBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, Supplier<? extends MenuType<?>> menuType) {
        super(type, pos, state, 1, 0, 0, 0, OXYGEN_CAPACITY);
        this.menuTypeSupplier = menuType;
    }
    
    public MenuType<?> getMenuType() {
        return menuTypeSupplier.get();
    }
    
    @Override
    protected boolean isItemValid(int slot, ItemStack stack) {
        return slot == 0 && isOxygenSupplyItem(stack);
    }
    
    @Override
    public void serverTick() {
        if (level == null) return;
        drainOxygenItemSlot(0, MAX_OUTPUT);
        pushOxygenToNeighbors(MAX_OUTPUT);
        setLit(oxygenTank.getFluidAmount() > 0);
    }
    
    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new OxygenStorageModuleMenu(containerId, playerInventory, this);
    }
}