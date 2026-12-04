/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.compat.jade;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.tile.AbstractMachineBlockEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.IServerDataProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

/**
 * Displays gJ energy stored/capacity on Galacticraft machines in Jade.
 */
public enum GCMachineComponentProvider implements IBlockComponentProvider, IServerDataProvider<BlockAccessor> {
    INSTANCE;

    private static final ResourceLocation UID = Constants.rl("machine_info");
    private static final String TAG_ENERGY = "gc_energy";
    private static final String TAG_MAX_ENERGY = "gc_max_energy";

    @Override
    public void appendServerData(CompoundTag data, BlockAccessor accessor) {
        if (accessor.getBlockEntity() instanceof AbstractMachineBlockEntity machine) {
            data.putInt(TAG_ENERGY, machine.getEnergyStorage().getEnergyStored());
            data.putInt(TAG_MAX_ENERGY, machine.getEnergyStorage().getMaxEnergyStored());
        }
    }

    @Override
    public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
        CompoundTag data = accessor.getServerData();
        if (data.contains(TAG_ENERGY) && data.contains(TAG_MAX_ENERGY)) {
            int energy = data.getInt(TAG_ENERGY);
            int maxEnergy = data.getInt(TAG_MAX_ENERGY);
            if (maxEnergy > 0) {
                tooltip.add(Component.translatable("gui.galacticraftcore.jade.energy", energy, maxEnergy)
                        .withStyle(ChatFormatting.GREEN));
            }
        }
    }

    @Override
    public ResourceLocation getUid() {
        return UID;
    }
}
