/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client;

import com.mojang.blaze3d.platform.InputConstants;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.GCBlockEntities;
import micdoodle8.mods.galacticraft.core.GCEntities;
import micdoodle8.mods.galacticraft.core.GCFluids;
import micdoodle8.mods.galacticraft.core.GCMenus;
import micdoodle8.mods.galacticraft.core.client.gui.CircuitFabricatorScreen;
import micdoodle8.mods.galacticraft.core.client.gui.CoalGeneratorScreen;
import micdoodle8.mods.galacticraft.core.client.gui.ElectricCompressorScreen;
import micdoodle8.mods.galacticraft.core.client.gui.ElectricFurnaceScreen;
import micdoodle8.mods.galacticraft.core.client.gui.EnergyStorageScreen;
import micdoodle8.mods.galacticraft.core.client.gui.ExtendedInventoryScreen;
import micdoodle8.mods.galacticraft.core.client.gui.FuelLoaderScreen;
import micdoodle8.mods.galacticraft.core.client.gui.IngotCompressorScreen;
import micdoodle8.mods.galacticraft.core.client.gui.NasaWorkbenchScreen;
import micdoodle8.mods.galacticraft.core.client.gui.OxygenCollectorScreen;
import micdoodle8.mods.galacticraft.core.client.gui.OxygenCompressorScreen;
import micdoodle8.mods.galacticraft.core.client.gui.OxygenDecompressorScreen;
import micdoodle8.mods.galacticraft.core.client.gui.OxygenDistributorScreen;
import micdoodle8.mods.galacticraft.core.client.gui.OxygenSealerScreen;
import micdoodle8.mods.galacticraft.core.client.gui.OxygenStorageModuleScreen;
import micdoodle8.mods.galacticraft.core.client.gui.RefineryScreen;
import micdoodle8.mods.galacticraft.core.client.gui.SolarPanelScreen;
import micdoodle8.mods.galacticraft.core.client.render.AlienVillagerRenderer;
import micdoodle8.mods.galacticraft.core.client.render.BuggyRenderer;
import micdoodle8.mods.galacticraft.core.client.render.EvolvedCreeperRenderer;
import micdoodle8.mods.galacticraft.core.client.render.EvolvedEndermanRenderer;
import micdoodle8.mods.galacticraft.core.client.render.OxygenDistributorRenderer;
import micdoodle8.mods.galacticraft.core.client.render.EvolvedSkeletonRenderer;
import micdoodle8.mods.galacticraft.core.client.render.EvolvedSpiderRenderer;
import micdoodle8.mods.galacticraft.core.client.render.EvolvedZombieRenderer;
import micdoodle8.mods.galacticraft.core.client.render.GCModelLayers;
import micdoodle8.mods.galacticraft.core.client.render.LanderRenderer;
import micdoodle8.mods.galacticraft.core.client.render.MeteorRenderer;
import micdoodle8.mods.galacticraft.core.client.render.MoonDimensionEffects;
import micdoodle8.mods.galacticraft.core.client.render.OrbitDimensionEffects;
import micdoodle8.mods.galacticraft.core.client.render.RocketRenderer;
import micdoodle8.mods.galacticraft.core.client.render.SkeletonBossRenderer;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterDimensionSpecialEffectsEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(modid = Constants.MOD_ID_CORE, value = Dist.CLIENT)
public final class GCClientEvents {
    public static final KeyMapping OPEN_EXTENDED_INVENTORY = new KeyMapping(
            "key.galacticraftcore.open_extended_inventory",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_O,
            "key.categories.galacticraftcore");
    public static final KeyMapping OPEN_CELESTIAL_MAP = new KeyMapping(
            "key.galacticraftcore.open_celestial_map",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_M,
            "key.categories.galacticraftcore");

    private GCClientEvents() {
    }

    @SubscribeEvent
    public static void onRegisterKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(OPEN_EXTENDED_INVENTORY);
        event.register(OPEN_CELESTIAL_MAP);
    }

    @SubscribeEvent
    public static void onRegisterDimensionEffects(RegisterDimensionSpecialEffectsEvent event) {
        event.register(Constants.rl("moon"), new MoonDimensionEffects());
        event.register(Constants.rl("overworld_orbit"), new OrbitDimensionEffects());
    }

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(GCEntities.TIER_1_ROCKET.get(), RocketRenderer::new);
        event.registerEntityRenderer(GCEntities.LANDER.get(), LanderRenderer::new);
        event.registerEntityRenderer(GCEntities.BUGGY.get(), BuggyRenderer::new);
        event.registerEntityRenderer(GCEntities.EVOLVED_ZOMBIE.get(), EvolvedZombieRenderer::new);
        event.registerEntityRenderer(GCEntities.EVOLVED_SKELETON.get(), EvolvedSkeletonRenderer::new);
        event.registerEntityRenderer(GCEntities.EVOLVED_SPIDER.get(), EvolvedSpiderRenderer::new);
        event.registerEntityRenderer(GCEntities.EVOLVED_CREEPER.get(), EvolvedCreeperRenderer::new);
        event.registerEntityRenderer(GCEntities.EVOLVED_ENDERMAN.get(), EvolvedEndermanRenderer::new);
        event.registerEntityRenderer(GCEntities.ALIEN_VILLAGER.get(), AlienVillagerRenderer::new);
        event.registerEntityRenderer(GCEntities.SKELETON_BOSS.get(), SkeletonBossRenderer::new);
        event.registerEntityRenderer(GCEntities.METEOR.get(), MeteorRenderer::new);
        event.registerBlockEntityRenderer(GCBlockEntities.OXYGEN_DISTRIBUTOR.get(), OxygenDistributorRenderer::new);
    }

    @SubscribeEvent
    public static void onRegisterLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(GCModelLayers.EVOLVED_CREEPER, GCModelLayers::createEvolvedCreeperLayer);
        event.registerLayerDefinition(GCModelLayers.EVOLVED_SKELETON, GCModelLayers::createEvolvedSkeletonLayer);
        event.registerLayerDefinition(GCModelLayers.SKELETON_BOSS, GCModelLayers::createSkeletonBossLayer);
        event.registerLayerDefinition(GCModelLayers.EVOLVED_SPIDER, GCModelLayers::createEvolvedSpiderLayer);
        event.registerLayerDefinition(GCModelLayers.EVOLVED_ZOMBIE, GCModelLayers::createEvolvedZombieLayer);
        event.registerLayerDefinition(GCModelLayers.SPIDER_QUEEN, GCModelLayers::createSpiderQueenLayer);
    }

    @SubscribeEvent
    public static void onRegisterMenuScreens(RegisterMenuScreensEvent event) {
        event.register(GCMenus.COAL_GENERATOR.get(), CoalGeneratorScreen::new);
        event.register(GCMenus.COMPRESSOR.get(), IngotCompressorScreen::new);
        event.register(GCMenus.ELECTRIC_COMPRESSOR.get(), ElectricCompressorScreen::new);
        event.register(GCMenus.SOLAR_PANEL.get(), SolarPanelScreen::new);
        event.register(GCMenus.ENERGY_STORAGE.get(), EnergyStorageScreen::new);
        event.register(GCMenus.ELECTRIC_FURNACE.get(), ElectricFurnaceScreen::new);
        event.register(GCMenus.CIRCUIT_FABRICATOR.get(), CircuitFabricatorScreen::new);
        event.register(GCMenus.REFINERY.get(), RefineryScreen::new);
        event.register(GCMenus.FUEL_LOADER.get(), FuelLoaderScreen::new);
        event.register(GCMenus.EXTENDED_INVENTORY.get(), ExtendedInventoryScreen::new);
        event.register(GCMenus.OXYGEN_COLLECTOR.get(), OxygenCollectorScreen::new);
        event.register(GCMenus.OXYGEN_STORAGE_MODULE.get(), OxygenStorageModuleScreen::new);
        event.register(GCMenus.OXYGEN_COMPRESSOR.get(), OxygenCompressorScreen::new);
        event.register(GCMenus.OXYGEN_DECOMPRESSOR.get(), OxygenDecompressorScreen::new);
        event.register(GCMenus.OXYGEN_DISTRIBUTOR.get(), OxygenDistributorScreen::new);
        event.register(GCMenus.OXYGEN_SEALER.get(), OxygenSealerScreen::new);
        event.register(GCMenus.NASA_WORKBENCH.get(), NasaWorkbenchScreen::new);
    }

    @SubscribeEvent
    public static void onRegisterClientExtensions(RegisterClientExtensionsEvent event) {
        event.registerFluidType(
                fluidTextures(Constants.rl("block/fluids/oil_still"), Constants.rl("block/fluids/oil_flow")),
                GCFluids.OIL_TYPE.get());
        event.registerFluidType(
                fluidTextures(Constants.rl("block/fluids/fuel_still"), Constants.rl("block/fluids/fuel_flow")),
                GCFluids.FUEL_TYPE.get());
        event.registerFluidType(
                fluidTextures(Constants.rl("block/fluids/oxygen_gas"), Constants.rl("block/fluids/oxygen_gas")),
                GCFluids.OXYGEN_GAS_TYPE.get());
        event.registerFluidType(
                fluidTextures(Constants.rl("block/fluids/hydrogen_gas"), Constants.rl("block/fluids/hydrogen_gas")),
                GCFluids.HYDROGEN_GAS_TYPE.get());
    }

    private static IClientFluidTypeExtensions fluidTextures(ResourceLocation still, ResourceLocation flowing) {
        return new IClientFluidTypeExtensions() {
            @Override
            public ResourceLocation getStillTexture() {
                return still;
            }

            @Override
            public ResourceLocation getFlowingTexture() {
                return flowing;
            }
        };
    }
}
