/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.compat.jade;

import micdoodle8.mods.galacticraft.core.blocks.machines.AbstractMachineBlock;
import micdoodle8.mods.galacticraft.core.tile.AbstractMachineBlockEntity;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

/**
 * Jade (WAILA) plugin for Galacticraft Legacy machines.
 * Only loaded by Jade when Jade is installed at runtime.
 */
@WailaPlugin
public class GCJadePlugin implements IWailaPlugin {
    @Override
    public void register(IWailaCommonRegistration registration) {
        registration.registerBlockDataProvider(GCMachineComponentProvider.INSTANCE, AbstractMachineBlockEntity.class);
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerBlockComponent(GCMachineComponentProvider.INSTANCE, AbstractMachineBlock.class);
    }
}
