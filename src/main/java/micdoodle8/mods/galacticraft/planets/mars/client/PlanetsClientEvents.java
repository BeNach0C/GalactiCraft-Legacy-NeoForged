/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars.client;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.planets.asteroids.AsteroidsEntities;
import micdoodle8.mods.galacticraft.planets.asteroids.client.AsteroidsDimensionEffects;
import micdoodle8.mods.galacticraft.planets.asteroids.client.AstroMinerRenderer;
import micdoodle8.mods.galacticraft.planets.asteroids.client.GrappleRenderer;
import micdoodle8.mods.galacticraft.planets.asteroids.client.Tier3RocketRenderer;
import micdoodle8.mods.galacticraft.planets.mars.MarsEntities;
import micdoodle8.mods.galacticraft.planets.mars.MarsFluids;
import micdoodle8.mods.galacticraft.planets.venus.VenusEntities;
import micdoodle8.mods.galacticraft.planets.venus.VenusFluids;
import micdoodle8.mods.galacticraft.planets.venus.client.EntryPodVenusRenderer;
import micdoodle8.mods.galacticraft.planets.venus.client.JuicerRenderer;
import micdoodle8.mods.galacticraft.planets.venus.client.SpiderQueenRenderer;
import micdoodle8.mods.galacticraft.planets.venus.client.VenusDimensionEffects;
import micdoodle8.mods.galacticraft.planets.venus.client.WebShotRenderer;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterDimensionSpecialEffectsEvent;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

@EventBusSubscriber(modid = Constants.MOD_ID_PLANETS, value = Dist.CLIENT)
public final class PlanetsClientEvents {
    private PlanetsClientEvents() {
    }

    @SubscribeEvent
    public static void onRegisterDimensionEffects(RegisterDimensionSpecialEffectsEvent event) {
        event.register(Constants.rl(Constants.MOD_ID_PLANETS, "mars"), new MarsDimensionEffects());
        event.register(Constants.rl(Constants.MOD_ID_PLANETS, "asteroids"), new AsteroidsDimensionEffects());
        event.register(Constants.rl(Constants.MOD_ID_PLANETS, "venus"), new VenusDimensionEffects());
    }

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(MarsEntities.TIER_2_ROCKET.get(), Tier2RocketRenderer::new);
        event.registerEntityRenderer(MarsEntities.CARGO_ROCKET.get(), CargoRocketRenderer::new);
        event.registerEntityRenderer(MarsEntities.CREEPER_BOSS.get(), CreeperBossRenderer::new);
        event.registerEntityRenderer(MarsEntities.SLUDGELING.get(), SludgelingRenderer::new);
        event.registerEntityRenderer(MarsEntities.SLIMELING.get(), SlimelingRenderer::new);

        event.registerEntityRenderer(AsteroidsEntities.TIER_3_ROCKET.get(), Tier3RocketRenderer::new);
        event.registerEntityRenderer(AsteroidsEntities.ASTRO_MINER.get(), AstroMinerRenderer::new);
        event.registerEntityRenderer(AsteroidsEntities.GRAPPLE_HOOK.get(), GrappleRenderer::new);

        event.registerEntityRenderer(VenusEntities.JUICER.get(), JuicerRenderer::new);
        event.registerEntityRenderer(VenusEntities.WEB_SHOT.get(), WebShotRenderer::new);
        event.registerEntityRenderer(VenusEntities.SPIDER_QUEEN.get(), SpiderQueenRenderer::new);
        event.registerEntityRenderer(VenusEntities.ENTRY_POD_VENUS.get(), EntryPodVenusRenderer::new);
    }

    @SubscribeEvent
    public static void onRegisterClientExtensions(RegisterClientExtensionsEvent event) {
        event.registerFluidType(
                fluidTextures(
                        Constants.rl(Constants.MOD_ID_PLANETS, "block/fluids/sludge_still"),
                        Constants.rl(Constants.MOD_ID_PLANETS, "block/fluids/sludge_flow")),
                MarsFluids.SLUDGE_TYPE.get());
        event.registerFluidType(
                fluidTextures(
                        Constants.rl(Constants.MOD_ID_PLANETS, "block/fluids/liquidmethane"),
                        Constants.rl(Constants.MOD_ID_PLANETS, "block/fluids/liquidmethane")),
                MarsFluids.LIQUID_METHANE_TYPE.get());
        event.registerFluidType(
                fluidTextures(
                        Constants.rl(Constants.MOD_ID_PLANETS, "block/fluids/sulphuric_acid_still"),
                        Constants.rl(Constants.MOD_ID_PLANETS, "block/fluids/sulphuric_acid_flow")),
                VenusFluids.SULPHURIC_ACID_TYPE.get());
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
