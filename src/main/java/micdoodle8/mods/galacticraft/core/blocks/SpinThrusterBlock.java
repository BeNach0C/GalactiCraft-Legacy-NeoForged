/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.blocks;

import com.mojang.serialization.MapCodec;
import micdoodle8.mods.galacticraft.core.GCItems;
import micdoodle8.mods.galacticraft.core.dimension.GCDimensions;
import micdoodle8.mods.galacticraft.core.dimension.SpaceStationData;
import micdoodle8.mods.galacticraft.core.dimension.SpinPhysics;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;

/**
 * Orbital Spin Thruster: applies clockwise or counter-clockwise torque to the surrounding Space Station.
 */
public class SpinThrusterBlock extends HorizontalDirectionalBlock {
    public static final MapCodec<SpinThrusterBlock> CODEC = simpleCodec(SpinThrusterBlock::new);
    public static final BooleanProperty REVERSED = BooleanProperty.create("reversed");

    public SpinThrusterBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(FACING, Direction.NORTH)
                .setValue(REVERSED, false));
    }

    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, REVERSED);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState()
                .setValue(FACING, context.getHorizontalDirection().getOpposite())
                .setValue(REVERSED, false);
    }

    @Override
    protected ItemInteractionResult useItemOn(
            ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (stack.is(GCItems.WRENCH.get())) {
            toggleDirection(state, level, pos, player);
            return ItemInteractionResult.sidedSuccess(level.isClientSide);
        }
        return super.useItemOn(stack, state, level, pos, player, hand, hit);
    }

    @Override
    protected InteractionResult useWithoutItem(
            BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (player.isShiftKeyDown()) {
            toggleDirection(state, level, pos, player);
            return InteractionResult.sidedSuccess(level.isClientSide);
        }
        return InteractionResult.PASS;
    }

    private void toggleDirection(BlockState state, Level level, BlockPos pos, Player player) {
        if (!level.isClientSide && level instanceof ServerLevel sl) {
            BlockState next = state.cycle(REVERSED);
            level.setBlock(pos, next, Block.UPDATE_ALL);
            if (sl.dimension().equals(GCDimensions.OVERWORLD_ORBIT)) {
                SpaceStationData data = SpaceStationData.get(sl.getServer());
                data.adjustThruster(pos, computeTorqueSignForState(data, pos, state), -1);
                data.adjustThruster(pos, computeTorqueSignForState(data, pos, next), 1);
            }
            player.displayClientMessage(Component.literal(
                    next.getValue(REVERSED) ? "Thruster Direction: Reversed" : "Thruster Direction: Standard"), true);
        }
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        super.onPlace(state, level, pos, oldState, movedByPiston);
        if (!level.isClientSide && !oldState.is(this)
                && level instanceof ServerLevel sl && sl.dimension().equals(GCDimensions.OVERWORLD_ORBIT)) {
            SpaceStationData data = SpaceStationData.get(sl.getServer());
            data.adjustThruster(pos, computeTorqueSignForState(data, pos, state), 1);
        }
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
        if (!level.isClientSide && !newState.is(this)
                && level instanceof ServerLevel sl && sl.dimension().equals(GCDimensions.OVERWORLD_ORBIT)) {
            SpaceStationData data = SpaceStationData.get(sl.getServer());
            data.adjustThruster(pos, computeTorqueSignForState(data, pos, state), -1);
        }
        super.onRemove(state, level, pos, newState, movedByPiston);
    }

    private static int computeTorqueSignForState(SpaceStationData data, BlockPos pos, BlockState state) {
        SpaceStationData.StationEntry entry = data.findNearestStation(pos);
        if (entry == null) {
            return 0;
        }
        Direction facing = state.getValue(FACING);
        Direction thrustDir = state.getValue(REVERSED) ? facing.getClockWise() : facing.getCounterClockWise();
        int dx = pos.getX() - entry.center().getX();
        int dz = pos.getZ() - entry.center().getZ();
        return SpinPhysics.computeTorqueSign(dx, dz, thrustDir.getStepX(), thrustDir.getStepZ());
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (random.nextInt(3) != 0) {
            return;
        }
        Direction facing = state.getValue(FACING);
        Direction exhaust = state.getValue(REVERSED) ? facing.getCounterClockWise() : facing.getClockWise();
        double x = pos.getX() + 0.5 + exhaust.getStepX() * 0.55;
        double y = pos.getY() + 0.5;
        double z = pos.getZ() + 0.5 + exhaust.getStepZ() * 0.55;
        level.addParticle(ParticleTypes.CLOUD, x, y, z, exhaust.getStepX() * 0.12, 0.0, exhaust.getStepZ() * 0.12);
        level.addParticle(ParticleTypes.FLAME, x, y, z, exhaust.getStepX() * 0.05, 0.0, exhaust.getStepZ() * 0.05);
    }
}
