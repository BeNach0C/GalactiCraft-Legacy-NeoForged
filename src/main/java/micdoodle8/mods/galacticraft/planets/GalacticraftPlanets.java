/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets;

import com.mojang.logging.LogUtils;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.atmosphere.OxygenAtmosphereManager;
import micdoodle8.mods.galacticraft.planets.asteroids.AsteroidsArmorMaterials;
import micdoodle8.mods.galacticraft.planets.asteroids.AsteroidsBlockEntities;
import micdoodle8.mods.galacticraft.planets.asteroids.AsteroidsBlocks;
import micdoodle8.mods.galacticraft.planets.asteroids.AsteroidsEntities;
import micdoodle8.mods.galacticraft.planets.asteroids.AsteroidsItems;
import micdoodle8.mods.galacticraft.planets.asteroids.dimension.AsteroidsDimensions;
import micdoodle8.mods.galacticraft.planets.asteroids.worldgen.AsteroidsStructures;
import micdoodle8.mods.galacticraft.planets.asteroids.worldgen.AsteroidsWorldgen;
import micdoodle8.mods.galacticraft.planets.config.PlanetsConfig;
import micdoodle8.mods.galacticraft.planets.mars.MarsArmorMaterials;
import micdoodle8.mods.galacticraft.planets.mars.MarsBlockEntities;
import micdoodle8.mods.galacticraft.planets.mars.MarsBlocks;
import micdoodle8.mods.galacticraft.planets.mars.MarsCreativeTabs;
import micdoodle8.mods.galacticraft.planets.mars.MarsEntities;
import micdoodle8.mods.galacticraft.planets.mars.MarsFluids;
import micdoodle8.mods.galacticraft.planets.mars.MarsItems;
import micdoodle8.mods.galacticraft.planets.mars.dimension.MarsDimensions;
import micdoodle8.mods.galacticraft.planets.mars.worldgen.MarsStructures;
import micdoodle8.mods.galacticraft.planets.venus.VenusArmorMaterials;
import micdoodle8.mods.galacticraft.planets.venus.VenusBlockEntities;
import micdoodle8.mods.galacticraft.planets.venus.VenusBlocks;
import micdoodle8.mods.galacticraft.planets.venus.VenusEntities;
import micdoodle8.mods.galacticraft.planets.venus.VenusFluids;
import micdoodle8.mods.galacticraft.planets.venus.VenusItems;
import micdoodle8.mods.galacticraft.planets.venus.dimension.VenusDimensions;
import micdoodle8.mods.galacticraft.planets.venus.worldgen.VenusStructures;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;

@Mod(Constants.MOD_ID_PLANETS)
public class GalacticraftPlanets {
    public static final String MOD_ID = Constants.MOD_ID_PLANETS;
    public static final Logger LOGGER = LogUtils.getLogger();

    public GalacticraftPlanets(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.COMMON, PlanetsConfig.COMMON_SPEC);
        MarsArmorMaterials.register(modEventBus);
        MarsFluids.register(modEventBus);
        MarsBlocks.register(modEventBus);
        MarsItems.register(modEventBus);
        MarsBlockEntities.register(modEventBus);
        MarsEntities.register(modEventBus);
        MarsStructures.register(modEventBus);

        AsteroidsArmorMaterials.register(modEventBus);
        AsteroidsBlocks.register(modEventBus);
        AsteroidsItems.register(modEventBus);
        AsteroidsBlockEntities.register(modEventBus);
        AsteroidsEntities.register(modEventBus);
        AsteroidsWorldgen.register(modEventBus);
        AsteroidsStructures.register(modEventBus);

        VenusArmorMaterials.register(modEventBus);
        VenusFluids.register(modEventBus);
        VenusBlocks.register(modEventBus);
        VenusItems.register(modEventBus);
        VenusBlockEntities.register(modEventBus);
        VenusEntities.register(modEventBus);
        VenusStructures.register(modEventBus);

        MarsCreativeTabs.register(modEventBus);
        OxygenAtmosphereManager.registerVacuumDimension(MarsDimensions.MARS);
        OxygenAtmosphereManager.registerVacuumDimension(AsteroidsDimensions.ASTEROIDS);
        OxygenAtmosphereManager.registerVacuumDimension(VenusDimensions.VENUS);
        LOGGER.info("Galacticraft Legacy Planets (NeoForge 1.21.1) initialized.");
    }
}
