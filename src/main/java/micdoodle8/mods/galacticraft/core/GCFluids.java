/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core;

import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public final class GCFluids {
    public static final DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(NeoForgeRegistries.Keys.FLUID_TYPES, Constants.MOD_ID_CORE);
    public static final DeferredRegister<Fluid> FLUIDS =
            DeferredRegister.create(Registries.FLUID, Constants.MOD_ID_CORE);

    public static final DeferredHolder<FluidType, FluidType> OIL_TYPE = FLUID_TYPES.register("oil",
            () -> new FluidType(FluidType.Properties.create()
                    .descriptionId("fluid_type.galacticraftcore.oil")
                    .density(800)
                    .viscosity(1500)));

    public static final DeferredHolder<FluidType, FluidType> FUEL_TYPE = FLUID_TYPES.register("fuel",
            () -> new FluidType(FluidType.Properties.create()
                    .descriptionId("fluid_type.galacticraftcore.fuel")
                    .density(400)
                    .viscosity(900)));

    public static final DeferredHolder<FluidType, FluidType> OXYGEN_GAS_TYPE = FLUID_TYPES.register("oxygen_gas",
            () -> new FluidType(FluidType.Properties.create()
                    .descriptionId("fluid_type.galacticraftcore.oxygen_gas")
                    .density(-100)
                    .viscosity(13)
                    .temperature(295)
                    .canPushEntity(false)
                    .canSwim(false)
                    .canDrown(false)));

    public static final DeferredHolder<FluidType, FluidType> HYDROGEN_GAS_TYPE = FLUID_TYPES.register("hydrogen_gas",
            () -> new FluidType(FluidType.Properties.create()
                    .descriptionId("fluid_type.galacticraftcore.hydrogen_gas")
                    .density(-100)
                    .viscosity(1)
                    .temperature(295)
                    .canPushEntity(false)
                    .canSwim(false)
                    .canDrown(false)));

    public static final BaseFlowingFluid.Properties OIL_PROPERTIES = new BaseFlowingFluid.Properties(
            OIL_TYPE, () -> GCFluids.OIL_STILL.get(), () -> GCFluids.OIL_FLOWING.get())
            .bucket(() -> GCItems.BUCKET_OIL.get())
            .block(() -> GCBlocks.CRUDE_OIL.get())
            .slopeFindDistance(2)
            .levelDecreasePerBlock(2)
            .tickRate(30);

    public static final BaseFlowingFluid.Properties FUEL_PROPERTIES = new BaseFlowingFluid.Properties(
            FUEL_TYPE, () -> GCFluids.FUEL_STILL.get(), () -> GCFluids.FUEL_FLOWING.get())
            .bucket(() -> GCItems.BUCKET_FUEL.get())
            .block(() -> GCBlocks.FUEL.get())
            .slopeFindDistance(4)
            .levelDecreasePerBlock(1)
            .tickRate(5);

    public static final DeferredHolder<Fluid, FlowingFluid> OIL_STILL =
            FLUIDS.register("oil", () -> new BaseFlowingFluid.Source(OIL_PROPERTIES));
    public static final DeferredHolder<Fluid, FlowingFluid> OIL_FLOWING =
            FLUIDS.register("oil_flowing", () -> new BaseFlowingFluid.Flowing(OIL_PROPERTIES));

    public static final DeferredHolder<Fluid, FlowingFluid> FUEL_STILL =
            FLUIDS.register("fuel", () -> new BaseFlowingFluid.Source(FUEL_PROPERTIES));
    public static final DeferredHolder<Fluid, FlowingFluid> FUEL_FLOWING =
            FLUIDS.register("fuel_flowing", () -> new BaseFlowingFluid.Flowing(FUEL_PROPERTIES));

    public static final DeferredHolder<Fluid, Fluid> OXYGEN_GAS =
            FLUIDS.register("oxygen_gas", () -> new UnplaceableGasFluid(OXYGEN_GAS_TYPE));
    public static final DeferredHolder<Fluid, Fluid> HYDROGEN_GAS =
            FLUIDS.register("hydrogen_gas", () -> new UnplaceableGasFluid(HYDROGEN_GAS_TYPE));

    private GCFluids() {
    }

    public static void register(IEventBus modEventBus) {
        FLUID_TYPES.register(modEventBus);
        FLUIDS.register(modEventBus);
    }

    /** Unplaceable gaseous fluid (used for Oxygen and Hydrogen inside pipes/tanks). */
    public static class UnplaceableGasFluid extends Fluid {
        private final Supplier<? extends FluidType> fluidType;

        public UnplaceableGasFluid(Supplier<? extends FluidType> fluidType) {
            this.fluidType = fluidType;
        }

        @Override
        public FluidType getFluidType() {
            return fluidType.get();
        }

        @Override
        public Item getBucket() {
            return Items.AIR;
        }

        @Override
        protected boolean canBeReplacedWith(FluidState state, BlockGetter level, BlockPos pos, Fluid fluid, Direction direction) {
            return false;
        }

        @Override
        protected Vec3 getFlow(BlockGetter level, BlockPos pos, FluidState state) {
            return Vec3.ZERO;
        }

        @Override
        public int getTickDelay(LevelReader level) {
            return 5;
        }

        @Override
        protected float getExplosionResistance() {
            return 100.0F;
        }

        @Override
        public float getHeight(FluidState state, BlockGetter level, BlockPos pos) {
            return 1.0F;
        }

        @Override
        public float getOwnHeight(FluidState state) {
            return 1.0F;
        }

        @Override
        protected BlockState createLegacyBlock(FluidState state) {
            return Blocks.AIR.defaultBlockState();
        }

        @Override
        public boolean isSource(FluidState state) {
            return true;
        }

        @Override
        public int getAmount(FluidState state) {
            return 0;
        }

        @Override
        public VoxelShape getShape(FluidState state, BlockGetter level, BlockPos pos) {
            return Shapes.block();
        }
    }
}
