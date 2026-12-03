/*
 * Copyright (c) 2023-2024, MiC罢dle8 Mods
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 * 1. Redistributions of source code must retain the above copyright notice, this
 *    list of conditions and the following disclaimer.
 *
 * 2. Redistributions in binary form must reproduce the above copyright notice,
 *    this list of conditions and the following disclaimer in the documentation
 *    and/or other materials provided with the distribution.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
 * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
 * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
 * DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDER OR CONTRIBUTORS BE LIABLE
 * FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL
 * DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR
 * SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER
 * CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY,
 * OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE
 * OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */

package micdoodle8.mods.galacticraft.core.tile;

import micdoodle8.mods.galacticraft.core.GCFluids;
import micdoodle8.mods.galacticraft.core.GCTags;
import micdoodle8.mods.galacticraft.core.entities.IFuelableVehicle;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;

import java.util.List;

public class LandingPadBlockEntity extends BlockEntity {
    private final IFluidHandler fuelHandler = new IFluidHandler() {
        @Override
        public int getTanks() {
            return 1;
        }

        @Override
        public FluidStack getFluidInTank(int tank) {
            if (level == null) return FluidStack.EMPTY;
            
            AABB searchBox = new AABB(
                worldPosition.getX() - 1, worldPosition.getY(), worldPosition.getZ() - 1,
                worldPosition.getX() + 2, worldPosition.getY() + 4, worldPosition.getZ() + 2
            );
            
            List<Entity> entities = level.getEntitiesOfClass(Entity.class, searchBox);
            for (Entity entity : entities) {
                if (entity instanceof IFuelableVehicle vehicle) {
                    return new FluidStack(GCFluids.FUEL_STILL.get(), vehicle.getFuelStored());
                }
            }
            
            return FluidStack.EMPTY;
        }

        @Override
        public int getTankCapacity(int tank) {
            if (level == null) return 1000;
            
            AABB searchBox = new AABB(
                worldPosition.getX() - 1, worldPosition.getY(), worldPosition.getZ() - 1,
                worldPosition.getX() + 2, worldPosition.getY() + 4, worldPosition.getZ() + 2
            );
            
            List<Entity> entities = level.getEntitiesOfClass(Entity.class, searchBox);
            for (Entity entity : entities) {
                if (entity instanceof IFuelableVehicle vehicle) {
                    return vehicle.getMaxFuelCapacity();
                }
            }
            
            return 1000;
        }

        @Override
        public boolean isFluidValid(int tank, FluidStack stack) {
            return stack.is(GCTags.Fluids.FUEL);
        }

        @Override
        public int fill(FluidStack resource, IFluidHandler.FluidAction action) {
            if (level == null || resource.isEmpty() || !resource.is(GCTags.Fluids.FUEL)) {
                return 0;
            }
            
            AABB searchBox = new AABB(
                worldPosition.getX() - 1, worldPosition.getY(), worldPosition.getZ() - 1,
                worldPosition.getX() + 2, worldPosition.getY() + 4, worldPosition.getZ() + 2
            );
            
            List<Entity> entities = level.getEntitiesOfClass(Entity.class, searchBox);
            for (Entity entity : entities) {
                if (entity instanceof IFuelableVehicle vehicle) {
                    return vehicle.fillFuel(resource.getAmount(), action.simulate());
                }
            }
            
            return 0;
        }

        @Override
        public FluidStack drain(FluidStack resource, IFluidHandler.FluidAction action) {
            return FluidStack.EMPTY;
        }

        @Override
        public FluidStack drain(int maxDrain, IFluidHandler.FluidAction action) {
            return FluidStack.EMPTY;
        }
    };

    public LandingPadBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public IFluidHandler getFluidHandler() {
        return fuelHandler;
    }
}