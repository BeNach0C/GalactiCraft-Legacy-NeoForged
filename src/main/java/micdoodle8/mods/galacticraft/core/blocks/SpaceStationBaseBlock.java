/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.blocks;

import com.mojang.serialization.MapCodec;
import java.util.function.Supplier;
import micdoodle8.mods.galacticraft.core.dimension.SpaceStationData;
import micdoodle8.mods.galacticraft.core.tile.SpaceStationBaseBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

public class SpaceStationBaseBlock extends BaseEntityBlock {
    public static final MapCodec<SpaceStationBaseBlock> CODEC =
            simpleCodec(props -> new SpaceStationBaseBlock(props, null));

    private final Supplier<BlockEntityType<SpaceStationBaseBlockEntity>> typeSupplier;

    public SpaceStationBaseBlock(Properties properties, Supplier<BlockEntityType<SpaceStationBaseBlockEntity>> typeSupplier) {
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
        if (!level.isClientSide && level instanceof ServerLevel sl) {
            SpaceStationData.StationEntry entry = SpaceStationData.get(sl.getServer()).findNearestStation(pos);
            if (entry != null) {
                player.displayClientMessage(Component.literal(String.format(
                        "[Space Station] %s | Owner: %s | Spin: %.4f rad/t",
                        entry.stationName(), entry.ownerName(), entry.angularVelocity())), true);
            } else {
                player.displayClientMessage(Component.literal("Unbound Space Station Base"), true);
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new SpaceStationBaseBlockEntity(this.typeSupplier.get(), pos, state);
    }
}
