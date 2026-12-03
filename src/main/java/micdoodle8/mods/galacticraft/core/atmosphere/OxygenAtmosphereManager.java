/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.atmosphere;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

/**
 * Tracks breathable oxygen bubbles, sealed oxygen rooms, and vacuum dimensions per level.
 */
public final class OxygenAtmosphereManager {
    public record BubbleZone(BlockPos center, float radius) {
        public boolean contains(BlockPos pos) {
            if (radius <= 0.0F) {
                return false;
            }
            double dx = pos.getX() - center.getX();
            double dy = pos.getY() - center.getY();
            double dz = pos.getZ() - center.getZ();
            return (dx * dx + dy * dy + dz * dz) <= (radius * radius);
        }
    }

    private static final Set<ResourceKey<Level>> VACUUM_DIMENSIONS = ConcurrentHashMap.newKeySet();
    private static final Map<ResourceKey<Level>, Map<BlockPos, BubbleZone>> BUBBLES = new ConcurrentHashMap<>();
    private static final Map<ResourceKey<Level>, Map<BlockPos, Set<Long>>> SEALED_ROOMS = new ConcurrentHashMap<>();

    private OxygenAtmosphereManager() {
    }

    public static void registerVacuumDimension(ResourceKey<Level> dimension) {
        VACUUM_DIMENSIONS.add(dimension);
    }

    public static boolean isVacuumDimension(ResourceKey<Level> dimension) {
        return VACUUM_DIMENSIONS.contains(dimension);
    }

    public static boolean isVacuumDimension(Level level) {
        return level != null && VACUUM_DIMENSIONS.contains(level.dimension());
    }

    public static void setBubble(ResourceKey<Level> dimension, BlockPos pos, float radius) {
        if (radius <= 0.0F) {
            removeBubble(dimension, pos);
            return;
        }
        BUBBLES.computeIfAbsent(dimension, k -> new ConcurrentHashMap<>())
                .put(pos.immutable(), new BubbleZone(pos.immutable(), radius));
    }

    public static void setBubble(Level level, BlockPos pos, float radius) {
        if (level != null) {
            setBubble(level.dimension(), pos, radius);
        }
    }

    public static void removeBubble(ResourceKey<Level> dimension, BlockPos pos) {
        Map<BlockPos, BubbleZone> map = BUBBLES.get(dimension);
        if (map != null) {
            map.remove(pos);
        }
    }

    public static void removeBubble(Level level, BlockPos pos) {
        if (level != null) {
            removeBubble(level.dimension(), pos);
        }
    }

    public static void setSealedRoom(ResourceKey<Level> dimension, BlockPos sealerPos, Set<Long> sealedBlocks) {
        if (sealedBlocks == null || sealedBlocks.isEmpty()) {
            removeSeal(dimension, sealerPos);
            return;
        }
        SEALED_ROOMS.computeIfAbsent(dimension, k -> new ConcurrentHashMap<>())
                .put(sealerPos.immutable(), Set.copyOf(sealedBlocks));
    }

    public static void setSealedRoom(Level level, BlockPos sealerPos, Set<Long> sealedBlocks) {
        if (level != null) {
            setSealedRoom(level.dimension(), sealerPos, sealedBlocks);
        }
    }

    public static void removeSeal(ResourceKey<Level> dimension, BlockPos sealerPos) {
        Map<BlockPos, Set<Long>> map = SEALED_ROOMS.get(dimension);
        if (map != null) {
            map.remove(sealerPos);
        }
    }

    public static void removeSeal(Level level, BlockPos sealerPos) {
        if (level != null) {
            removeSeal(level.dimension(), sealerPos);
        }
    }

    public static boolean isInOxygenZone(ResourceKey<Level> dimension, BlockPos pos) {
        Map<BlockPos, BubbleZone> bubbles = BUBBLES.get(dimension);
        if (bubbles != null) {
            for (BubbleZone zone : bubbles.values()) {
                if (zone.contains(pos)) {
                    return true;
                }
            }
        }
        Map<BlockPos, Set<Long>> rooms = SEALED_ROOMS.get(dimension);
        if (rooms != null && !rooms.isEmpty()) {
            long packed = pos.asLong();
            for (Set<Long> blocks : rooms.values()) {
                if (blocks.contains(packed)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isInOxygenZone(Level level, BlockPos pos) {
        return level != null && isInOxygenZone(level.dimension(), pos);
    }

    public static boolean isPositionBreathable(Level level, BlockPos pos) {
        if (level == null) {
            return true;
        }
        if (!isVacuumDimension(level)) {
            return true;
        }
        return isInOxygenZone(level.dimension(), pos);
    }

    public static Map<BlockPos, BubbleZone> getBubbles(ResourceKey<Level> dimension) {
        return Collections.unmodifiableMap(BUBBLES.getOrDefault(dimension, Map.of()));
    }

    public static void clearLevel(ResourceKey<Level> dimension) {
        BUBBLES.remove(dimension);
        SEALED_ROOMS.remove(dimension);
    }

    public static void clearAll() {
        BUBBLES.clear();
        SEALED_ROOMS.clear();
    }
}
