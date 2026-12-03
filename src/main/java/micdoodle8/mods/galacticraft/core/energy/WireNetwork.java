/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.energy;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import micdoodle8.mods.galacticraft.core.blocks.AluminumWireBlock;
import micdoodle8.mods.galacticraft.core.tile.AluminumWireBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;

/**
 * Graph-based energy distribution over connected {@link AluminumWireBlockEntity} grids.
 * Deduplicates work so each connected wire network executes once per server tick via its lowest-pos leader.
 */
public final class WireNetwork {
    private static final int MAX_WIRE_SCAN = 2048;

    private WireNetwork() {
    }

    public static void tickWire(ServerLevel level, BlockPos origin, BlockState originState) {
        if (!isConductive(originState)) {
            return;
        }

        Set<BlockPos> visitedWires = new HashSet<>();
        Queue<BlockPos> queue = new ArrayDeque<>();
        visitedWires.add(origin);
        queue.add(origin);

        BlockPos leader = origin;
        int minCapacity = wireTransferLimit(originState);
        List<IEnergyStorage> sources = new ArrayList<>();
        List<IEnergyStorage> sinks = new ArrayList<>();
        Set<BlockPos> seenEndpoints = new HashSet<>();

        while (!queue.isEmpty() && visitedWires.size() < MAX_WIRE_SCAN) {
            BlockPos current = queue.poll();
            if (current.compareTo(leader) < 0) {
                leader = current;
            }
            BlockState currentState = level.getBlockState(current);
            minCapacity = Math.min(minCapacity, wireTransferLimit(currentState));

            for (Direction dir : Direction.values()) {
                BlockPos neighbor = current.relative(dir);
                if (visitedWires.contains(neighbor)) {
                    continue;
                }
                BlockState neighborState = level.getBlockState(neighbor);
                BlockEntity neighborBe = level.getBlockEntity(neighbor);
                if (neighborBe instanceof AluminumWireBlockEntity) {
                    if (isConductive(neighborState)) {
                        visitedWires.add(neighbor);
                        queue.add(neighbor);
                    }
                    continue;
                }

                IEnergyStorage storage = level.getCapability(Capabilities.EnergyStorage.BLOCK, neighbor, dir.getOpposite());
                if (storage != null && seenEndpoints.add(neighbor)) {
                    if (storage.canExtract() && storage.extractEnergy(1, true) > 0) {
                        sources.add(storage);
                    }
                    if (storage.canReceive() && storage.receiveEnergy(1, true) > 0) {
                        sinks.add(storage);
                    }
                }
            }
        }

        // Only the deterministic leader executes distribution once per tick for the whole network
        if (!origin.equals(leader)) {
            return;
        }

        GCEnergyStorage.distribute(sources, sinks, minCapacity);
    }

    public static boolean isConductive(BlockState state) {
        if (state.getBlock() instanceof AluminumWireBlock wire) {
            return !wire.isSwitchable() || !state.getValue(AluminumWireBlock.POWERED);
        }
        return false;
    }

    private static int wireTransferLimit(BlockState state) {
        if (state.getBlock() instanceof AluminumWireBlock wire) {
            return wire.getMaxTransferPerTick();
        }
        return 200;
    }
}
