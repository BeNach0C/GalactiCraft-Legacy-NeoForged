/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(GalacticraftCore.MOD_ID)
public class GalacticraftCore {
    public static final String MOD_ID = "galacticraftcore";
    public static final Logger LOGGER = LogUtils.getLogger();

    public GalacticraftCore(IEventBus modEventBus, ModContainer modContainer) {
        LOGGER.info("Galacticraft Legacy (NeoForge 1.21.1) skeleton initialized.");
    }
}
