/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.venus;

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

public final class VenusFluids {
    public static final DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(NeoForgeRegistries.Keys.FLUID_TYPES, Constants.MOD_ID_PLANETS);
    public static final DeferredRegister<Fluid> FLUIDS =
            DeferredRegister.create(Registries.FLUID, Constants.MOD_ID_PLANETS);

    public static final DeferredHolder<FluidType, FluidType> SULPHURIC_ACID_TYPE = FLUID_TYPES.register("sulphuric_acid",
            () -> new FluidType(FluidType.Properties.create()
                    .descriptionId("fluid_type.galacticraftplanets.sulphuric_acid")
                    .density(1840)
                    .viscosity(1600)
                    .temperature(420)));

    public static final BaseFlowingFluid.Properties SULPHURIC_ACID_PROPERTIES = new BaseFlowingFluid.Properties(
            SULPHURIC_ACID_TYPE,
            () -> VenusFluids.SULPHURIC_ACID_STILL.get(),
            () -> VenusFluids.SULPHURIC_ACID_FLOWING.get())
            .bucket(() -> VenusItems.BUCKET_SULPHURIC_ACID.get())
            .block(() -> VenusBlocks.SULPHURIC_ACID_BLOCK.get())
            .slopeFindDistance(3)
            .levelDecreasePerBlock(2)
            .tickRate(12);

    public static final DeferredHolder<Fluid, FlowingFluid> SULPHURIC_ACID_STILL =
            FLUIDS.register("sulphuric_acid", () -> new BaseFlowingFluid.Source(SULPHURIC_ACID_PROPERTIES));
    public static final DeferredHolder<Fluid, FlowingFluid> SULPHURIC_ACID_FLOWING =
            FLUIDS.register("sulphuric_acid_flowing", () -> new BaseFlowingFluid.Flowing(SULPHURIC_ACID_PROPERTIES));

    private VenusFluids() {
    }

    public static void register(IEventBus modEventBus) {
        FLUID_TYPES.register(modEventBus);
        FLUIDS.register(modEventBus);
    }
}
