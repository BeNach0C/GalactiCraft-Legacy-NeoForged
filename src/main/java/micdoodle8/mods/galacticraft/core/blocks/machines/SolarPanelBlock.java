/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.blocks.machines;

import java.util.function.BiFunction;
import java.util.function.Supplier;
import micdoodle8.mods.galacticraft.core.tile.SolarPanelBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

/**
 * Solar Panel machine block that prevents placing two 3x3 solar arrays overlapping each other.
 */
public class SolarPanelBlock extends AbstractMachineBlock<SolarPanelBlockEntity> {
    public SolarPanelBlock(
            Properties properties,
            BiFunction<BlockPos, BlockState, SolarPanelBlockEntity> beFactory,
            Supplier<BlockEntityType<SolarPanelBlockEntity>> beType) {
        super(properties, beFactory, beType);
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        // Prevent 3x3 solar panel top plates from colliding with nearby solar panels
        for (int dx = -2; dx <= 2; dx++) {
            for (int dz = -2; dz <= 2; dz++) {
                for (int dy = -1; dy <= 1; dy++) {
                    if (dx == 0 && dy == 0 && dz == 0) {
                        continue;
                    }
                    if (level.getBlockState(pos.offset(dx, dy, dz)).getBlock() instanceof SolarPanelBlock) {
                        return null;
                    }
                }
            }
        }
        return super.getStateForPlacement(context);
    }
}
