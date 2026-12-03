/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.tile;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import micdoodle8.mods.galacticraft.core.blocks.AirLockControllerBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Vec3i;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class AirLockControllerBlockEntity extends BlockEntity {
    private static final int MAX_HALF_SPAN = 6;
    private static final int MIN_INNER = 1;
    private static final int MAX_INNER = 5;

    private static final Vec3i[][] PLANES = {
            {new Vec3i(1, 0, 0), new Vec3i(0, 1, 0)}, // XY
            {new Vec3i(0, 0, 1), new Vec3i(0, 1, 0)}, // ZY
            {new Vec3i(1, 0, 0), new Vec3i(0, 0, 1)}  // XZ
    };

    private final Supplier<? extends Block> frameSupplier;
    private final Supplier<? extends Block> sealSupplier;
    private boolean sealed = false;
    private final List<BlockPos> lastSealedInterior = new ArrayList<>();

    public AirLockControllerBlockEntity(
            BlockEntityType<?> type,
            BlockPos pos,
            BlockState state,
            Supplier<? extends Block> frameSupplier,
            Supplier<? extends Block> sealSupplier) {
        super(type, pos, state);
        this.frameSupplier = frameSupplier;
        this.sealSupplier = sealSupplier;
    }

    public void toggleSeal() {
        setSealed(!sealed);
    }

    public void setSealed(boolean target) {
        if (level == null || level.isClientSide) {
            return;
        }
        if (target) {
            sealFrame();
        } else {
            unsealFrame();
        }
    }

    public boolean isSealed() {
        return sealed;
    }

    private void sealFrame() {
        if (level == null || frameSupplier == null || sealSupplier == null) {
            return;
        }
        List<BlockPos> interior = findValidInterior();
        if (interior.isEmpty()) {
            unsealFrame();
            return;
        }
        unsealBlocksOnly();
        BlockState sealState = sealSupplier.get().defaultBlockState();
        for (BlockPos pos : interior) {
            if (level.getBlockState(pos).isAir()) {
                level.setBlock(pos, sealState, Block.UPDATE_ALL);
                lastSealedInterior.add(pos.immutable());
            }
        }
        sealed = !lastSealedInterior.isEmpty();
        updatePoweredState(sealed);
        setChanged();
    }

    public void unsealFrame() {
        unsealBlocksOnly();
        sealed = false;
        updatePoweredState(false);
        setChanged();
    }

    private void unsealBlocksOnly() {
        if (level == null || sealSupplier == null) {
            lastSealedInterior.clear();
            return;
        }
        Block sealBlock = sealSupplier.get();
        for (BlockPos pos : lastSealedInterior) {
            if (level.getBlockState(pos).is(sealBlock)) {
                level.setBlock(pos, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
            }
        }
        lastSealedInterior.clear();
    }

    private void updatePoweredState(boolean powered) {
        if (level == null) {
            return;
        }
        BlockState state = getBlockState();
        if (state.hasProperty(AirLockControllerBlock.POWERED)
                && state.getValue(AirLockControllerBlock.POWERED) != powered) {
            level.setBlock(worldPosition, state.setValue(AirLockControllerBlock.POWERED, powered), Block.UPDATE_ALL);
        }
    }

    private List<BlockPos> findValidInterior() {
        for (Direction dir : Direction.values()) {
            BlockPos anchor = worldPosition.relative(dir);
            if (!isInteriorPassable(anchor)) {
                continue;
            }
            for (Vec3i[] axes : PLANES) {
                List<BlockPos> found = scanPlaneFromAnchor(anchor, axes[0], axes[1]);
                if (!found.isEmpty()) {
                    return found;
                }
            }
        }
        return List.of();
    }

    private List<BlockPos> scanPlaneFromAnchor(BlockPos anchor, Vec3i uAxis, Vec3i vAxis) {
        int minU = findFrameDistance(anchor, uAxis, -1);
        int maxU = findFrameDistance(anchor, uAxis, 1);
        int minV = findFrameDistance(anchor, vAxis, -1);
        int maxV = findFrameDistance(anchor, vAxis, 1);
        if (minU == 0 || maxU == 0 || minV == 0 || maxV == 0) {
            return List.of();
        }
        int innerW = maxU - minU - 1;
        int innerH = maxV - minV - 1;
        if (innerW < MIN_INNER || innerW > MAX_INNER || innerH < MIN_INNER || innerH > MAX_INNER) {
            return List.of();
        }

        // Verify top, bottom, left, right frame edges
        for (int u = minU + 1; u < maxU; u++) {
            if (!isFrameOrController(offsetUV(anchor, uAxis, vAxis, u, minV))
                    || !isFrameOrController(offsetUV(anchor, uAxis, vAxis, u, maxV))) {
                return List.of();
            }
        }
        for (int v = minV + 1; v < maxV; v++) {
            if (!isFrameOrController(offsetUV(anchor, uAxis, vAxis, minU, v))
                    || !isFrameOrController(offsetUV(anchor, uAxis, vAxis, maxU, v))) {
                return List.of();
            }
        }

        List<BlockPos> interior = new ArrayList<>(innerW * innerH);
        for (int u = minU + 1; u < maxU; u++) {
            for (int v = minV + 1; v < maxV; v++) {
                BlockPos cell = offsetUV(anchor, uAxis, vAxis, u, v);
                if (!isInteriorPassable(cell)) {
                    return List.of();
                }
                interior.add(cell);
            }
        }
        return interior;
    }

    private int findFrameDistance(BlockPos origin, Vec3i axis, int sign) {
        for (int dist = 1; dist <= MAX_HALF_SPAN; dist++) {
            BlockPos candidate = origin.offset(axis.getX() * sign * dist, axis.getY() * sign * dist, axis.getZ() * sign * dist);
            if (isFrameOrController(candidate)) {
                return sign * dist;
            }
            if (!isInteriorPassable(candidate)) {
                return 0;
            }
        }
        return 0;
    }

    private static BlockPos offsetUV(BlockPos origin, Vec3i uAxis, Vec3i vAxis, int u, int v) {
        return origin.offset(
                uAxis.getX() * u + vAxis.getX() * v,
                uAxis.getY() * u + vAxis.getY() * v,
                uAxis.getZ() * u + vAxis.getZ() * v);
    }

    private boolean isFrameOrController(BlockPos pos) {
        if (level == null) {
            return false;
        }
        BlockState s = level.getBlockState(pos);
        return s.is(frameSupplier.get()) || s.getBlock() instanceof AirLockControllerBlock;
    }

    private boolean isInteriorPassable(BlockPos pos) {
        if (level == null) {
            return false;
        }
        BlockState s = level.getBlockState(pos);
        return s.isAir() || (sealSupplier != null && s.is(sealSupplier.get()));
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putBoolean("Sealed", sealed);
        long[] packed = new long[lastSealedInterior.size()];
        for (int i = 0; i < packed.length; i++) {
            packed[i] = lastSealedInterior.get(i).asLong();
        }
        tag.putLongArray("SealedInterior", packed);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        sealed = tag.getBoolean("Sealed");
        lastSealedInterior.clear();
        for (long v : tag.getLongArray("SealedInterior")) {
            lastSealedInterior.add(BlockPos.of(v));
        }
    }
}
