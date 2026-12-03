/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.asteroids.blocks;

import com.mojang.serialization.MapCodec;
import java.util.function.Supplier;
import micdoodle8.mods.galacticraft.planets.asteroids.tile.ShortRangeTelepadBlockEntity;
import net.minecraft.core.BlockPos;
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

public class ShortRangeTelepadBlock extends BaseEntityBlock {
    public static final MapCodec<ShortRangeTelepadBlock> CODEC =
            simpleCodec(props -> new ShortRangeTelepadBlock(props, null));

    private final Supplier<BlockEntityType<ShortRangeTelepadBlockEntity>> typeSupplier;

    public ShortRangeTelepadBlock(
            Properties properties, Supplier<BlockEntityType<ShortRangeTelepadBlockEntity>> typeSupplier) {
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
        if (!level.isClientSide && level.getBlockEntity(pos) instanceof ShortRangeTelepadBlockEntity be) {
            if (player.isShiftKeyDown()) {
                be.tryTeleport(player);
            } else {
                be.cycleFrequency(player);
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new ShortRangeTelepadBlockEntity(this.typeSupplier.get(), pos, state);
    }
}
