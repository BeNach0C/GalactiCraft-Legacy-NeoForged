/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars;

import micdoodle8.mods.galacticraft.core.Constants;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public final class MarsFluids {
    public static final DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(NeoForgeRegistries.Keys.FLUID_TYPES, Constants.MOD_ID_PLANETS);
    public static final DeferredRegister<Fluid> FLUIDS =
            DeferredRegister.create(Registries.FLUID, Constants.MOD_ID_PLANETS);

    public static final DeferredHolder<FluidType, FluidType> SLUDGE_TYPE = FLUID_TYPES.register("sludge",
            () -> new FluidType(FluidType.Properties.create()
                    .descriptionId("fluid_type.galacticraftplanets.sludge")
                    .density(1200)
                    .viscosity(2500)));

    public static final DeferredHolder<FluidType, FluidType> LIQUID_METHANE_TYPE = FLUID_TYPES.register("liquid_methane",
            () -> new FluidType(FluidType.Properties.create()
                    .descriptionId("fluid_type.galacticraftplanets.liquid_methane")
                    .density(420)
                    .viscosity(700)));

    public static final BaseFlowingFluid.Properties SLUDGE_PROPERTIES = new BaseFlowingFluid.Properties(
            SLUDGE_TYPE, () -> MarsFluids.SLUDGE_STILL.get(), () -> MarsFluids.SLUDGE_FLOWING.get())
            .bucket(() -> MarsItems.BUCKET_SLUDGE.get())
            .block(() -> MarsBlocks.SLUDGE_BLOCK.get())
            .slopeFindDistance(2)
            .levelDecreasePerBlock(2)
            .tickRate(25);

    public static final BaseFlowingFluid.Properties METHANE_PROPERTIES = new BaseFlowingFluid.Properties(
            LIQUID_METHANE_TYPE, () -> MarsFluids.METHANE_STILL.get(), () -> MarsFluids.METHANE_FLOWING.get())
            .bucket(() -> MarsItems.BUCKET_METHANE.get())
            .slopeFindDistance(4)
            .levelDecreasePerBlock(1)
            .tickRate(6);

    public static final DeferredHolder<Fluid, FlowingFluid> SLUDGE_STILL =
            FLUIDS.register("sludge", () -> new BaseFlowingFluid.Source(SLUDGE_PROPERTIES));
    public static final DeferredHolder<Fluid, FlowingFluid> SLUDGE_FLOWING =
            FLUIDS.register("sludge_flowing", () -> new BaseFlowingFluid.Flowing(SLUDGE_PROPERTIES));

    public static final DeferredHolder<Fluid, FlowingFluid> METHANE_STILL =
            FLUIDS.register("liquid_methane", () -> new BaseFlowingFluid.Source(METHANE_PROPERTIES));
    public static final DeferredHolder<Fluid, FlowingFluid> METHANE_FLOWING =
            FLUIDS.register("liquid_methane_flowing", () -> new BaseFlowingFluid.Flowing(METHANE_PROPERTIES));

    private MarsFluids() {
    }

    public static void register(IEventBus modEventBus) {
        FLUID_TYPES.register(modEventBus);
        FLUIDS.register(modEventBus);
    }
}
