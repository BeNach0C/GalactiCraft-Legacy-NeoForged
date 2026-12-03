/*
 * MIT License
 *
 * Copyright (c) 2024 Galacticraft Legacy
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */

package micdoodle8.mods.galacticraft.core.oxygen;

import micdoodle8.mods.galacticraft.core.atmosphere.OxygenAtmosphereManager;
import micdoodle8.mods.galacticraft.core.atmosphere.SealerFloodFill;
import net.minecraft.SharedConstants;
import net.minecraft.core.BlockPos;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.level.Level;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;
import java.util.function.Predicate;

import static org.junit.jupiter.api.Assertions.*;

public class SealerAndOxygenTest {

    @BeforeAll
    public static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @BeforeEach
    public void setUp() {
        OxygenAtmosphereManager.clearAll();
    }

    @AfterEach
    public void tearDown() {
        OxygenAtmosphereManager.clearAll();
    }

    private static boolean isBoxWall(BlockPos pos) {
        int x = pos.getX();
        int y = pos.getY();
        int z = pos.getZ();
        boolean inBounds = x >= 0 && x <= 4 && y >= 0 && y <= 4 && z >= 0 && z <= 4;
        boolean inside = x >= 1 && x <= 3 && y >= 1 && y <= 3 && z >= 1 && z <= 3;
        return inBounds && !inside;
    }

    @Test
    public void sealerFloodFillSealedBoxReturnsTrueAndExactVolume() {
        SealerFloodFill.Result result = SealerFloodFill.floodFill(new BlockPos(2, 2, 2), SealerAndOxygenTest::isBoxWall, pos -> true);

        assertTrue(result.sealed());
        assertEquals(27, result.sealedPositions().size());

        assertTrue(result.sealedPositions().contains(new BlockPos(1, 1, 1).asLong()));
        assertFalse(result.sealedPositions().contains(new BlockPos(0, 0, 0).asLong()));
    }

    @Test
    public void sealerFloodFillLeakingRoomReturnsFalse() {
        Predicate<BlockPos> isAirtight = pos -> !(pos.getX() == 0 && pos.getY() == 2 && pos.getZ() == 2) && isBoxWall(pos);

        SealerFloodFill.Result result = SealerFloodFill.floodFill(
                new BlockPos(2, 2, 2),
                200,
                isAirtight,
                pos -> Math.abs(pos.getX()) <= 6 && Math.abs(pos.getY()) <= 6 && Math.abs(pos.getZ()) <= 6);

        assertFalse(result.sealed());
        assertTrue(result.sealedPositions().isEmpty());
    }

    @Test
    public void sealerFloodFillOverMaxVolumeReturnsFalse() {
        SealerFloodFill.Result result = SealerFloodFill.floodFill(new BlockPos(2, 2, 2), 10, SealerAndOxygenTest::isBoxWall, pos -> true);

        assertFalse(result.sealed());
    }

    @Test
    public void atmosphereManagerBubblesAndSealedRooms() {
        // Use OxygenAtmosphereManager.clearAll(), then test:
        OxygenAtmosphereManager.clearAll();

        // Register a test vacuum dimension or test isInOxygenZone(Level.OVERWORLD, ...) directly! Also register a dummy ResourceKey<Level> or Level.END via OxygenAtmosphereManager.setBubble(Level.OVERWORLD, new BlockPos(10, 64, 10), 5.0F):
        OxygenAtmosphereManager.setBubble(Level.OVERWORLD, new BlockPos(10, 64, 10), 5.0F);

        // Assert isInOxygenZone(Level.OVERWORLD, new BlockPos(13, 64, 10)) is true (distance 3 <= 5)
        assertTrue(OxygenAtmosphereManager.isInOxygenZone(Level.OVERWORLD, new BlockPos(13, 64, 10)));

        // Assert isInOxygenZone(Level.OVERWORLD, new BlockPos(20, 64, 10)) is false
        assertFalse(OxygenAtmosphereManager.isInOxygenZone(Level.OVERWORLD, new BlockPos(20, 64, 10)));

        // Test setSealedRoom(Level.OVERWORLD, new BlockPos(0, 64, 0), Set.of(new BlockPos(0, 65, 0).asLong())):
        OxygenAtmosphereManager.setSealedRoom(Level.OVERWORLD, new BlockPos(0, 64, 0), Set.of(new BlockPos(0, 65, 0).asLong()));

        // Assert isInOxygenZone(Level.OVERWORLD, new BlockPos(0, 65, 0)) is true
        assertTrue(OxygenAtmosphereManager.isInOxygenZone(Level.OVERWORLD, new BlockPos(0, 65, 0)));

        // Call removeSeal(Level.OVERWORLD, new BlockPos(0, 64, 0)), then assert isInOxygenZone(Level.OVERWORLD, new BlockPos(0, 65, 0)) is false
        OxygenAtmosphereManager.removeSeal(Level.OVERWORLD, new BlockPos(0, 64, 0));
        assertFalse(OxygenAtmosphereManager.isInOxygenZone(Level.OVERWORLD, new BlockPos(0, 65, 0)));

        // Call OxygenAtmosphereManager.clearAll() in @BeforeEach/@AfterEach so state never leaks
        OxygenAtmosphereManager.clearAll();
    }
}