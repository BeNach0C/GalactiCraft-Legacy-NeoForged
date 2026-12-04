/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.oxygen;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import micdoodle8.mods.galacticraft.core.GCFluids;
import micdoodle8.mods.galacticraft.core.GCTags;
import micdoodle8.mods.galacticraft.core.blocks.OxygenPipeBlock;
import micdoodle8.mods.galacticraft.core.tile.OxygenCollectorBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.OxygenDecompressorBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.OxygenPipeBlockEntity;
import micdoodle8.mods.galacticraft.core.tile.OxygenStorageModuleBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;

/**
 * Graph-based oxygen gas distribution across connected {@link OxygenPipeBlockEntity} networks.
 */
public final class PipeNetwork {
    private static final int MAX_PIPE_SCAN = 2048;

    private PipeNetwork() {
    }

    public static void tickPipe(ServerLevel level, BlockPos origin, BlockState originState) {
        Set<BlockPos> visited = new HashSet<>();
        Queue<BlockPos> queue = new ArrayDeque<>();
        visited.add(origin);
        queue.add(origin);

        BlockPos leader = origin;
        int minCapacity = pipeTransferLimit(originState);
        List<IFluidHandler> pullSources = new ArrayList<>();
        List<IFluidHandler> sinks = new ArrayList<>();
        Set<BlockPos> seenEndpoints = new HashSet<>();

        while (!queue.isEmpty() && visited.size() < MAX_PIPE_SCAN) {
            BlockPos current = queue.poll();
            if (current.compareTo(leader) < 0) {
                leader = current;
            }
            BlockState currentState = level.getBlockState(current);
            boolean currentPull = currentState.getBlock() instanceof OxygenPipeBlock pipe && pipe.isPull();
            minCapacity = Math.min(minCapacity, pipeTransferLimit(currentState));

            for (Direction dir : Direction.values()) {
                BlockPos neighbor = current.relative(dir);
                if (visited.contains(neighbor)) {
                    continue;
                }
                if (level.getBlockEntity(neighbor) instanceof OxygenPipeBlockEntity) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                    continue;
                }

                IFluidHandler handler = level.getCapability(Capabilities.FluidHandler.BLOCK, neighbor, dir.getOpposite());
                if (handler != null && seenEndpoints.add(neighbor)) {
                    var neighborBe = level.getBlockEntity(neighbor);
                    boolean isOxygenProducer = neighborBe instanceof OxygenCollectorBlockEntity
                            || neighborBe instanceof OxygenDecompressorBlockEntity
                            || neighborBe instanceof OxygenStorageModuleBlockEntity;
                    if (currentPull || isOxygenProducer) {
                        FluidStack sim = handler.drain(new FluidStack(GCFluids.OXYGEN_GAS.get(), 1), IFluidHandler.FluidAction.SIMULATE);
                        if (!sim.isEmpty() && sim.is(GCTags.Fluids.OXYGEN)) {
                            pullSources.add(handler);
                        }
                    }
                    if (!(neighborBe instanceof OxygenCollectorBlockEntity || neighborBe instanceof OxygenDecompressorBlockEntity)) {
                        int accepted = handler.fill(new FluidStack(GCFluids.OXYGEN_GAS.get(), 1), IFluidHandler.FluidAction.SIMULATE);
                        if (accepted > 0) {
                            sinks.add(handler);
                        }
                    }
                }
            }
        }

        if (!origin.equals(leader) || pullSources.isEmpty() || sinks.isEmpty()) {
            return;
        }

        distributeOxygen(pullSources, sinks, minCapacity);
    }

    public static int distributeOxygen(List<? extends IFluidHandler> sources, List<? extends IFluidHandler> sinks, int maxTransferPerTick) {
        if (sources.isEmpty() || sinks.isEmpty() || maxTransferPerTick <= 0) {
            return 0;
        }
        int totalBudget = maxTransferPerTick;
        int totalMoved = 0;

        for (IFluidHandler source : sources) {
            if (totalBudget <= 0) {
                break;
            }
            FluidStack simAvail = source.drain(new FluidStack(GCFluids.OXYGEN_GAS.get(), totalBudget), IFluidHandler.FluidAction.SIMULATE);
            int available = simAvail.is(GCTags.Fluids.OXYGEN) ? simAvail.getAmount() : 0;
            if (available <= 0) {
                continue;
            }

            int share = Math.max(1, available / sinks.size());
            for (IFluidHandler sink : sinks) {
                if (totalBudget <= 0 || available <= 0) {
                    break;
                }
                int attempt = Math.min(totalBudget, Math.min(available, share));
                int accepted = sink.fill(new FluidStack(GCFluids.OXYGEN_GAS.get(), attempt), IFluidHandler.FluidAction.EXECUTE);
                if (accepted > 0) {
                    source.drain(new FluidStack(GCFluids.OXYGEN_GAS.get(), accepted), IFluidHandler.FluidAction.EXECUTE);
                    totalMoved += accepted;
                    totalBudget -= accepted;
                    available -= accepted;
                }
            }
        }
        return totalMoved;
    }

    private static int pipeTransferLimit(BlockState state) {
        if (state.getBlock() instanceof OxygenPipeBlock pipe) {
            return pipe.getMaxTransferPerTick();
        }
        return OxygenPipeBlock.DEFAULT_TRANSFER;
    }
}
