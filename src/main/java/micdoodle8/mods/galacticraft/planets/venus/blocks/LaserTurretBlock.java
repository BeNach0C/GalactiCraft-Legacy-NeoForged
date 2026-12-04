/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.venus.blocks;

import com.mojang.serialization.MapCodec;
import java.util.function.Supplier;
import micdoodle8.mods.galacticraft.planets.venus.tile.LaserTurretBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

public class LaserTurretBlock extends BaseEntityBlock {
    public static final MapCodec<LaserTurretBlock> CODEC =
            simpleCodec(props -> new LaserTurretBlock(props, null));

    private final Supplier<BlockEntityType<LaserTurretBlockEntity>> typeSupplier;

    public LaserTurretBlock(
            Properties properties, Supplier<BlockEntityType<LaserTurretBlockEntity>> typeSupplier) {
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
    protected InteractionResult useWithoutItem(
            BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide && level.getBlockEntity(pos) instanceof LaserTurretBlockEntity be) {
            be.toggleActive();
            player.displayClientMessage(Component.literal(
                    "Laser Turret: " + (be.isActive() ? "ARMED" : "PAUSED")
                            + " (" + be.getEnergyStorage().getEnergyStored() + "/50000 FE)"), true);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new LaserTurretBlockEntity(this.typeSupplier.get(), pos, state);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(
            Level level, BlockState state, BlockEntityType<T> type) {
        return level.isClientSide ? null
                : createTickerHelper(type, this.typeSupplier.get(), LaserTurretBlockEntity::serverTick);
    }
}
