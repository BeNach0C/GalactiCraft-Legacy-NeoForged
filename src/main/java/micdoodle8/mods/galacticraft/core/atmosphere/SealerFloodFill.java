/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.atmosphere;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;
import java.util.function.Predicate;
import micdoodle8.mods.galacticraft.core.GCTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Bounded BFS flood fill used by the Oxygen Sealer to determine whether an enclosed volume is sealed.
 */
public final class SealerFloodFill {
    public static final int MAX_VOLUME = 4096;

    public record Result(boolean sealed, Set<Long> sealedPositions) {
    }

    private SealerFloodFill() {
    }

    public static Result floodFill(BlockPos origin, Predicate<BlockPos> isAirtight, Predicate<BlockPos> isLoaded) {
        return floodFill(origin, MAX_VOLUME, isAirtight, isLoaded);
    }

    public static Result floodFill(
            BlockPos origin,
            int maxVolume,
            Predicate<BlockPos> isAirtight,
            Predicate<BlockPos> isLoaded) {
        if (!isLoaded.test(origin) || isAirtight.test(origin)) {
            return new Result(false, Set.of());
        }

        LongOpenHashSet visited = new LongOpenHashSet();
        Queue<BlockPos> queue = new ArrayDeque<>();
        long originPacked = origin.asLong();
        visited.add(originPacked);
        queue.add(origin.immutable());

        while (!queue.isEmpty()) {
            BlockPos current = queue.poll();
            for (Direction dir : Direction.values()) {
                BlockPos next = current.relative(dir);
                long packed = next.asLong();
                if (visited.contains(packed)) {
                    continue;
                }
                if (!isLoaded.test(next)) {
                    return new Result(false, Set.of());
                }
                if (isAirtight.test(next)) {
                    continue;
                }
                if (visited.size() >= maxVolume) {
                    return new Result(false, Set.of());
                }
                visited.add(packed);
                queue.add(next);
            }
        }

        Set<Long> immutable = new HashSet<>(visited.size());
        for (long v : visited) {
            immutable.add(v);
        }
        return new Result(true, Collections.unmodifiableSet(immutable));
    }

    public static boolean isBlockAirtight(Level level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        if (state.isAir()) {
            return false;
        }
        if (state.is(GCTags.Blocks.AIRTIGHT_SEALABLE)) {
            return true;
        }
        return state.isCollisionShapeFullBlock(level, pos);
    }
}
