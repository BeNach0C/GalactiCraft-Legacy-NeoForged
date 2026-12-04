/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.venus.tile;

import micdoodle8.mods.galacticraft.core.GCItems;
import micdoodle8.mods.galacticraft.planets.venus.VenusItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.util.RandomSource;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class CrashedProbeBlockEntity extends BlockEntity implements MenuProvider {
    private final SimpleContainer container = new SimpleContainer(27);
    private boolean populated = false;

    public CrashedProbeBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        this.container.addListener(c -> this.setChanged());
    }

    public SimpleContainer getContainer() {
        return this.container;
    }

    public void ensureSalvageGenerated(RandomSource random) {
        if (this.populated) {
            return;
        }
        this.populated = true;
        this.container.setItem(10, new ItemStack(VenusItems.SOLAR_DUST.get(), 2 + random.nextInt(4)));
        this.container.setItem(12, new ItemStack(VenusItems.INGOT_LEAD.get(), 2 + random.nextInt(3)));
        this.container.setItem(14, new ItemStack(GCItems.WAFER_BASIC.get(), 1 + random.nextInt(2)));
        this.container.setItem(16, new ItemStack(VenusItems.SOLAR_ARRAY_WAFER.get(), 1 + random.nextInt(2)));
        this.setChanged();
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.galacticraftplanets.crashed_probe");
    }

    @Override
    public AbstractContainerMenu createMenu(int id, Inventory playerInv, Player player) {
        return new ChestMenu(MenuType.GENERIC_9x3, id, playerInv, this.container, 3);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        ContainerHelper.saveAllItems(tag, this.container.getItems(), registries);
        tag.putBoolean("Populated", this.populated);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        ContainerHelper.loadAllItems(tag, this.container.getItems(), registries);
        this.populated = tag.getBoolean("Populated");
    }
}
