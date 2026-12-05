/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.asteroids.worldgen;

/**
 * Pure deterministic spherical/ellipsoidal math for Asteroids world generation (client/server independent).
 */
public final class AsteroidFieldMath {
    public static final int CELL_SIZE = 32;
    public static final int MIN_Y = 48;
    public static final int MAX_Y = 208;

    public enum BlockKind {
        AIR,
        ROCK_0,
        ROCK_1,
        ROCK_2,
        DENSE_ICE,
        ORE_ALUMINUM,
        ORE_ILMENITE,
        ORE_IRON,
        ORE_SILICON,
        ORE_DIAMOND,
        GLOWSTONE
    }

    public record AsteroidSpec(
            boolean present,
            int centerX,
            int centerY,
            int centerZ,
            float rx,
            float ry,
            float rz,
            boolean hollow,
            long salt) {
    }

    private AsteroidFieldMath() {
    }

    public static long mixSeed(long worldSeed, int a, int b) {
        long h = worldSeed ^ (a * 341873128712L) ^ (b * 132897987541L);
        h = (h ^ (h >>> 30)) * 0xBF58476D1CE4E5B9L;
        h = (h ^ (h >>> 27)) * 0x94D049BB133111EBL;
        return h ^ (h >>> 31);
    }

    public static AsteroidSpec specForCell(long worldSeed, int cellX, int cellZ) {
        long h = mixSeed(worldSeed, cellX, cellZ);
        boolean present = Math.floorMod(h, 3) != 0;
        if (!present) {
            return new AsteroidSpec(false, 0, 0, 0, 0, 0, 0, false, h);
        }

        int offsetX = (int) Math.floorMod(h >>> 4, 13) - 6;
        int offsetZ = (int) Math.floorMod(h >>> 9, 13) - 6;
        int centerX = cellX * CELL_SIZE + (CELL_SIZE / 2) + offsetX;
        int centerZ = cellZ * CELL_SIZE + (CELL_SIZE / 2) + offsetZ;
        int centerY = MIN_Y + 20 + (int) Math.floorMod(h >>> 14, (MAX_Y - MIN_Y - 40));

        int baseRadius = 5 + (int) Math.floorMod(h >>> 22, 16); // 5..20
        float rx = baseRadius * (0.85F + (Math.floorMod(h >>> 28, 30) / 100.0F));
        float ry = baseRadius * (0.80F + (Math.floorMod(h >>> 34, 30) / 100.0F));
        float rz = baseRadius * (0.85F + (Math.floorMod(h >>> 40, 30) / 100.0F));
        boolean hollow = baseRadius >= 15 && Math.floorMod(h >>> 46, 10) == 0;

        return new AsteroidSpec(true, centerX, centerY, centerZ, rx, ry, rz, hollow, h);
    }

    public static BlockKind classifyInAsteroid(AsteroidSpec spec, int wx, int wy, int wz) {
        if (!spec.present()) {
            return BlockKind.AIR;
        }
        float dx = (wx - spec.centerX()) / spec.rx();
        float dy = (wy - spec.centerY()) / spec.ry();
        float dz = (wz - spec.centerZ()) / spec.rz();
        float normDistSq = dx * dx + dy * dy + dz * dz;
        if (normDistSq > 1.0F) {
            return BlockKind.AIR;
        }

        long vHash = mixSeed(spec.salt(), wx * 73856093 ^ wy * 19349663, wz * 83492791);
        int roll = (int) Math.floorMod(vHash, 100);

        if (spec.hollow() && normDistSq < 0.36F) {
            if (normDistSq > 0.28F && dy > 0.35F && Math.floorMod(vHash >>> 8, 16) == 0) {
                return BlockKind.GLOWSTONE;
            }
            return BlockKind.AIR;
        }

        // Core enriched ores & dark rock
        if (normDistSq < 0.20F) {
            if (roll < 6) {
                return BlockKind.ORE_ILMENITE;
            }
            if (roll < 13) {
                return BlockKind.ORE_ALUMINUM;
            }
            if (roll < 19) {
                return BlockKind.ORE_IRON;
            }
            if (roll < 24) {
                return BlockKind.ORE_SILICON;
            }
            if (roll < 26) {
                return BlockKind.ORE_DIAMOND;
            }
            return BlockKind.ROCK_2;
        }

        // Outer shell with Dense Ice pockets
        if (normDistSq > 0.78F) {
            if (roll < 15) {
                return BlockKind.DENSE_ICE;
            }
            return roll < 58 ? BlockKind.ROCK_0 : BlockKind.ROCK_1;
        }

        // Body ores & mixed asteroid rock
        if (roll == 0) {
            return BlockKind.ORE_ILMENITE;
        }
        if (roll <= 2) {
            return BlockKind.ORE_IRON;
        }
        if (roll <= 4) {
            return BlockKind.ORE_ALUMINUM;
        }
        if (roll < 40) {
            return BlockKind.ROCK_0;
        }
        return roll < 75 ? BlockKind.ROCK_1 : BlockKind.ROCK_2;
    }

    public static BlockKind sampleAt(long worldSeed, int wx, int wy, int wz) {
        if (wy < 16 || wy > 236) {
            return BlockKind.AIR;
        }
        int baseCellX = Math.floorDiv(wx, CELL_SIZE);
        int baseCellZ = Math.floorDiv(wz, CELL_SIZE);
        for (int cx = baseCellX - 1; cx <= baseCellX + 1; cx++) {
            for (int cz = baseCellZ - 1; cz <= baseCellZ + 1; cz++) {
                BlockKind kind = classifyInAsteroid(specForCell(worldSeed, cx, cz), wx, wy, wz);
                if (kind != BlockKind.AIR) {
                    return kind;
                }
            }
        }
        return BlockKind.AIR;
    }
}
