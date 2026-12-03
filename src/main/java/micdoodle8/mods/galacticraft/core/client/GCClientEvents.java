/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.GCFluids;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

@EventBusSubscriber(modid = Constants.MOD_ID_CORE, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class GCClientEvents {
    private GCClientEvents() {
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
