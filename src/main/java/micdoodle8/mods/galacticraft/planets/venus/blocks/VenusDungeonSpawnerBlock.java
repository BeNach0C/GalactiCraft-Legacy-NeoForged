/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.venus.blocks;

import com.mojang.serialization.MapCodec;
import java.util.function.Supplier;
import micdoodle8.mods.galacticraft.planets.venus.tile.VenusDungeonSpawnerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class VenusDungeonSpawnerBlock extends BaseEntityBlock {
    public static final MapCodec<VenusDungeonSpawnerBlock> CODEC =
            simpleCodec(props -> new VenusDungeonSpawnerBlock(props, null));

    private final Supplier<BlockEntityType<VenusDungeonSpawnerBlockEntity>> typeSupplier;

    public VenusDungeonSpawnerBlock(
            Properties properties, Supplier<BlockEntityType<VenusDungeonSpawnerBlockEntity>> typeSupplier) {
        super(properties);
        this.typeSupplier = typeSupplier;
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new VenusDungeonSpawnerBlockEntity(this.typeSupplier.get(), pos, state);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(
            Level level, BlockState state, BlockEntityType<T> type) {
        return level.isClientSide ? null
                : createTickerHelper(type, this.typeSupplier.get(), VenusDungeonSpawnerBlockEntity::serverTick);
    }
}
