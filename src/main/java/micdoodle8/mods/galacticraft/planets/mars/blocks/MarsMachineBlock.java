/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars.blocks;

import com.mojang.serialization.MapCodec;
import java.util.function.Supplier;
import micdoodle8.mods.galacticraft.planets.mars.tile.MarsMachineBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

public class MarsMachineBlock extends BaseEntityBlock {
    public enum MachineKind {
        TERRAFORMER("Terraformer"),
        GAS_LIQUEFIER("Gas Liquefier"),
        METHANE_SYNTHESIZER("Methane Gas Synthesizer"),
        WATER_ELECTROLYZER("Water Electrolyzer");

        private final String label;

        MachineKind(String label) {
            this.label = label;
        }

        public String label() {
            return this.label;
        }
    }

    public static final MapCodec<MarsMachineBlock> CODEC =
            simpleCodec(props -> new MarsMachineBlock(props, MachineKind.TERRAFORMER, null));
    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;

    private final MachineKind kind;
    private final Supplier<BlockEntityType<MarsMachineBlockEntity>> typeSupplier;

    public MarsMachineBlock(
            Properties properties,
            MachineKind kind,
            Supplier<BlockEntityType<MarsMachineBlockEntity>> typeSupplier) {
        super(properties);
        this.kind = kind;
        this.typeSupplier = typeSupplier;
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    public MachineKind getKind() {
        return this.kind;
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    protected InteractionResult useWithoutItem(
            BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide && level.getBlockEntity(pos) instanceof MarsMachineBlockEntity be) {
            be.reportStatus(player, this.kind.label());
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new MarsMachineBlockEntity(this.typeSupplier.get(), pos, state);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(
            Level level, BlockState state, BlockEntityType<T> type) {
        return level.isClientSide ? null
                : createTickerHelper(type, this.typeSupplier.get(), MarsMachineBlockEntity::serverTick);
    }
}
