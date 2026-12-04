/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core;

import com.mojang.logging.LogUtils;
import micdoodle8.mods.galacticraft.core.advancement.GCTriggers;
import micdoodle8.mods.galacticraft.core.atmosphere.OxygenAtmosphereManager;
import micdoodle8.mods.galacticraft.core.config.GCConfig;
import micdoodle8.mods.galacticraft.core.dimension.GCDimensions;
import micdoodle8.mods.galacticraft.core.worldgen.GCStructures;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;

@Mod(Constants.MOD_ID_CORE)
public class GalacticraftCore {
    public static final String MOD_ID = Constants.MOD_ID_CORE;
    public static final Logger LOGGER = LogUtils.getLogger();

    public GalacticraftCore(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.COMMON, GCConfig.COMMON_SPEC);
        modContainer.registerConfig(ModConfig.Type.CLIENT, GCConfig.CLIENT_SPEC);
        GCDataComponents.register(modEventBus);
        GCAttachments.register(modEventBus);
        GCArmorMaterials.register(modEventBus);
        GCFluids.register(modEventBus);
        GCBlocks.register(modEventBus);
        GCItems.register(modEventBus);
        GCBlockEntities.register(modEventBus);
        GCEntities.register(modEventBus);
        GCMenus.register(modEventBus);
        GCRecipes.register(modEventBus);
        GCSounds.register(modEventBus);
        GCTriggers.register(modEventBus);
        GCChunkGenerators.register(modEventBus);
        GCStructures.register(modEventBus);
        GCCreativeTabs.register(modEventBus);
        OxygenAtmosphereManager.registerVacuumDimension(GCDimensions.MOON);
        OxygenAtmosphereManager.registerVacuumDimension(GCDimensions.OVERWORLD_ORBIT);
        LOGGER.info("Galacticraft Legacy Core (NeoForge 1.21.1) initialized.");
    }
}
