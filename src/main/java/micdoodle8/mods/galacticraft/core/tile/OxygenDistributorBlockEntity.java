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

import micdoodle8.mods.galacticraft.core.atmosphere.OxygenAtmosphereManager;
import micdoodle8.mods.galacticraft.core.inventory.OxygenDistributorMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class OxygenDistributorBlockEntity extends AbstractOxygenMachineBlockEntity {
    public static final int CAPACITY = 6_000;
    public static final int ENERGY_PER_TICK = 15;
    public static final int OXYGEN_CAPACITY = 6_000;
    public static final int OXYGEN_PER_TICK = 20;
    public static final float MAX_RADIUS = 10.0F;

    private final Supplier<? extends MenuType<?>> menuTypeSupplier;
    private float bubbleRadius;
    private float lastSyncedRadius = -1.0F;
    private int syncedRadiusTenths;

    public OxygenDistributorBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, Supplier<? extends MenuType<?>> menuType) {
        super(type, pos, state, 2, CAPACITY, 150, 0, OXYGEN_CAPACITY);
        this.menuTypeSupplier = menuType;
    }

    public MenuType<?> getMenuType() {
        return menuTypeSupplier.get();
    }

    public float getBubbleRadius() {
        return bubbleRadius;
    }

    @Override
    protected boolean isItemValid(int slot, ItemStack stack) {
        switch (slot) {
            case 0: return isEnergyItem(stack);
            case 1: return isOxygenSupplyItem(stack);
            default: return false;
        }
    }

    @Override
    protected int getOxygenExtraDataCount() {
        return 1;
    }

    @Override
    protected int getOxygenExtraData(int index) {
        if (index == 0) {
            return level != null && level.isClientSide ? syncedRadiusTenths : Math.round(bubbleRadius * 10.0F);
        }
        return 0;
    }

    @Override
    protected void setOxygenExtraData(int index, int value) {
        if (index == 0) syncedRadiusTenths = value;
    }

    @Override
    public void serverTick() {
        if (level == null) return;
        dischargeBatterySlot(0, 150);
        drainOxygenItemSlot(1, 50);
        boolean active = energyStorage.getEnergyStored() >= ENERGY_PER_TICK && oxygenTank.getFluidAmount() >= OXYGEN_PER_TICK;
        if (active) {
            energyStorage.extractInternal(ENERGY_PER_TICK, false);
            drainOxygenInternal(OXYGEN_PER_TICK);
            bubbleRadius = Math.min(MAX_RADIUS, bubbleRadius + 0.05F);
        } else {
            bubbleRadius = Math.max(0.0F, bubbleRadius - 0.2F);
        }
        OxygenAtmosphereManager.setBubble(level, worldPosition, bubbleRadius);
        setLit(bubbleRadius > 0.0F);
        if (!level.isClientSide && (Math.abs(bubbleRadius - lastSyncedRadius) >= 0.1F
                || (bubbleRadius == 0.0F && lastSyncedRadius > 0.0F))) {
            lastSyncedRadius = bubbleRadius;
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
        }
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider provider) {
        CompoundTag tag = new CompoundTag();
        tag.putFloat("BubbleRadius", bubbleRadius);
        return tag;
    }

    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public void setRemoved() {
        super.setRemoved();
        if (level != null && !level.isClientSide) {
            OxygenAtmosphereManager.removeBubble(level, worldPosition);
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider provider) {
        super.saveAdditional(tag, provider);
        tag.putFloat("BubbleRadius", bubbleRadius);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider provider) {
        super.loadAdditional(tag, provider);
        bubbleRadius = tag.getFloat("BubbleRadius");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new OxygenDistributorMenu(containerId, playerInventory, this);
    }
}