/*
 * MIT License
 *
 * Copyright (c) 2024 Micdoodle8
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

package micdoodle8.mods.galacticraft.core.tile;

import micdoodle8.mods.galacticraft.core.atmosphere.OxygenAtmosphereManager;
import micdoodle8.mods.galacticraft.core.blocks.OxygenDetectorBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class OxygenDetectorBlockEntity extends BlockEntity {
    private int tickCounter;

    public OxygenDetectorBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, OxygenDetectorBlockEntity be) {
        if (level.isClientSide) return;
        be.tickCounter++;
        if (be.tickCounter < 20) return;
        be.tickCounter = 0;
        boolean detected = OxygenAtmosphereManager.isInOxygenZone(level, pos);
        if (!detected) {
            for (Direction dir : Direction.values()) {
                if (OxygenAtmosphereManager.isInOxygenZone(level, pos.relative(dir))) {
                    detected = true;
                    break;
                }
            }
        }
        if (state.hasProperty(OxygenDetectorBlock.POWERED) && state.getValue(OxygenDetectorBlock.POWERED) != detected) {
            level.setBlock(pos, state.setValue(OxygenDetectorBlock.POWERED, detected), Block.UPDATE_ALL);
            level.updateNeighborsAt(pos, state.getBlock());
        }
    }
}