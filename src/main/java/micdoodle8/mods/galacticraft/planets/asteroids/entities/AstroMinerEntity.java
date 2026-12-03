/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.asteroids.entities;

import micdoodle8.mods.galacticraft.planets.asteroids.AsteroidsItems;
import micdoodle8.mods.galacticraft.planets.asteroids.tile.MinerBaseBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/**
 * Autonomous tunnel-mining vehicle operating from a Miner Base up to 32 blocks out.
 */
public class AstroMinerEntity extends Entity {
    private static final int MAX_RANGE = 32;

    private final SimpleContainer cargo = new SimpleContainer(27);
    private BlockPos homePos = BlockPos.ZERO;
    private boolean hasHome = false;
    private boolean returning = false;
    private int scanStep = 0;

    public AstroMinerEntity(EntityType<?> type, Level level) {
        super(type, level);
        this.blocksBuilding = true;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
    }

    @Override
    public boolean isPickable() {
        return true;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) {
            this.level().addParticle(ParticleTypes.ELECTRIC_SPARK, this.getX(), this.getY() + 0.5, this.getZ(), 0.0, 0.02, 0.0);
            return;
        }
        if (!this.hasHome) {
            this.homePos = this.blockPosition();
            this.hasHome = true;
        }
        if (this.tickCount % 10 != 0) {
            return;
        }

        Direction facing = Direction.fromYRot(this.getYRot());
        if (!this.returning) {
            this.scanStep++;
            Vec3 step = new Vec3(facing.getStepX() * 0.8, 0.0, facing.getStepZ() * 0.8);
            this.move(MoverType.SELF, step);
            this.mineForwardSlice(facing);

            if (this.blockPosition().distManhattan(this.homePos) >= MAX_RANGE || this.isCargoFull()) {
                this.returning = true;
            }
        } else {
            Vec3 toHome = Vec3.atCenterOf(this.homePos.above()).subtract(this.position());
            if (toHome.lengthSqr() <= 4.0) {
                this.depositIntoBase();
                this.returning = false;
                this.scanStep = 0;
            } else {
                Vec3 step = toHome.normalize().scale(0.9);
                this.move(MoverType.SELF, step);
            }
        }
    }

    private void mineForwardSlice(Direction facing) {
        if (!(this.level() instanceof ServerLevel sl)) {
            return;
        }
        BlockPos front = this.blockPosition().relative(facing);
        for (int dy = 0; dy <= 2; dy++) {
            for (int dSide = -1; dSide <= 1; dSide++) {
                BlockPos target = facing.getAxis() == Direction.Axis.Z
                        ? front.offset(dSide, dy, 0)
                        : front.offset(0, dy, dSide);
                if (target.equals(this.homePos)) {
                    continue;
                }
                BlockState state = sl.getBlockState(target);
                if (!state.isAir() && state.getDestroySpeed(sl, target) >= 0.0F && state.getFluidState().isEmpty()) {
                    for (ItemStack drop : Block.getDrops(state, sl, target, sl.getBlockEntity(target))) {
                        this.cargo.addItem(drop);
                    }
                    sl.destroyBlock(target, false);
                }
            }
        }
    }

    private boolean isCargoFull() {
        for (int i = 0; i < this.cargo.getContainerSize(); i++) {
            if (this.cargo.getItem(i).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    private void depositIntoBase() {
        if (this.level().getBlockEntity(this.homePos) instanceof MinerBaseBlockEntity base) {
            for (int i = 0; i < this.cargo.getContainerSize(); i++) {
                ItemStack stack = this.cargo.getItem(i);
                if (!stack.isEmpty()) {
                    ItemStack leftover = base.insertMinedItem(stack.copy());
                    this.cargo.setItem(i, leftover);
                }
            }
        }
    }

    @Override
    public InteractionResult interact(Player player, InteractionHand hand) {
        if (!this.level().isClientSide) {
            player.openMenu(new SimpleMenuProvider(
                    (id, inv, p) -> ChestMenu.threeRows(id, inv, this.cargo),
                    Component.literal("Astro Miner Cargo")));
        }
        return InteractionResult.sidedSuccess(this.level().isClientSide);
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (!this.level().isClientSide && !this.isRemoved()) {
            Containers.dropContents(this.level(), this.blockPosition(), this.cargo);
            this.spawnAtLocation(new ItemStack(AsteroidsItems.ASTRO_MINER.get()));
            this.discard();
            return true;
        }
        return false;
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        ContainerHelper.loadAllItems(tag, this.cargo.getItems(), this.registryAccess());
        if (tag.contains("HomeX")) {
            this.homePos = new BlockPos(tag.getInt("HomeX"), tag.getInt("HomeY"), tag.getInt("HomeZ"));
            this.hasHome = true;
        }
        this.returning = tag.getBoolean("Returning");
        this.scanStep = tag.getInt("ScanStep");
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        ContainerHelper.saveAllItems(tag, this.cargo.getItems(), this.registryAccess());
        tag.putInt("HomeX", this.homePos.getX());
        tag.putInt("HomeY", this.homePos.getY());
        tag.putInt("HomeZ", this.homePos.getZ());
        tag.putBoolean("HasHome", this.hasHome);
        tag.putBoolean("Returning", this.returning);
        tag.putInt("ScanStep", this.scanStep);
    }
}
