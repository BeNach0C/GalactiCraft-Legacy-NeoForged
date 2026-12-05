/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.items;

import micdoodle8.mods.galacticraft.core.GCFluids;
import micdoodle8.mods.galacticraft.core.GCItems;
import micdoodle8.mods.galacticraft.core.GCTags;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BucketPickup;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandlerItem;

/**
 * Portable 1000 mB fluid canister for Crude Oil and Rocket Fuel.
 * Empty canisters can pick up oil/fuel source blocks like a bucket,
 * while filled canisters cannot be emptied onto the ground.
 */
public class LiquidCanisterItem extends Item {
    public static final int CAPACITY = 1000;

    public enum CanisterType {
        EMPTY,
        OIL,
        FUEL
    }

    private final CanisterType canisterType;

    public LiquidCanisterItem(CanisterType canisterType, Properties properties) {
        super(properties.stacksTo(1));
        this.canisterType = canisterType;
    }

    public CanisterType getCanisterType() {
        return canisterType;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (canisterType != CanisterType.EMPTY) {
            return InteractionResultHolder.pass(stack);
        }

        BlockHitResult hit = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
        if (hit.getType() != HitResult.Type.BLOCK) {
            return InteractionResultHolder.pass(stack);
        }

        BlockPos pos = hit.getBlockPos();
        if (!level.mayInteract(player, pos) || !player.mayUseItemAt(pos, hit.getDirection(), stack)) {
            return InteractionResultHolder.fail(stack);
        }

        BlockState state = level.getBlockState(pos);
        FluidState fluidState = level.getFluidState(pos);
        if (!fluidState.isSource() || !(state.getBlock() instanceof BucketPickup pickup)) {
            return InteractionResultHolder.pass(stack);
        }

        Item filledItem = null;
        if (fluidState.is(GCTags.Fluids.OIL)) {
            filledItem = GCItems.OIL_CANISTER.get();
        } else if (fluidState.is(GCTags.Fluids.FUEL)) {
            filledItem = GCItems.FUEL_CANISTER.get();
        }
        if (filledItem == null) {
            return InteractionResultHolder.pass(stack);
        }

        ItemStack picked = pickup.pickupBlock(player, level, pos, state);
        if (picked.isEmpty()) {
            return InteractionResultHolder.pass(stack);
        }

        level.playSound(player, pos, SoundEvents.BUCKET_FILL, SoundSource.BLOCKS, 1.0F, 1.0F);
        level.gameEvent(player, GameEvent.FLUID_PICKUP, pos);
        player.awardStat(Stats.ITEM_USED.get(this));
        ItemStack result = ItemUtils.createFilledResult(stack, player, new ItemStack(filledItem));
        return InteractionResultHolder.sidedSuccess(result, level.isClientSide());
    }

    public static IFluidHandlerItem createFluidHandler(ItemStack stack) {
        return new FluidHandler(stack);
    }

    private static final class FluidHandler implements IFluidHandlerItem {
        private ItemStack container;

        private FluidHandler(ItemStack container) {
            this.container = container;
        }

        private CanisterType type() {
            return container.getItem() instanceof LiquidCanisterItem item ? item.canisterType : CanisterType.EMPTY;
        }

        private FluidStack currentFluid() {
            return switch (type()) {
                case OIL -> new FluidStack(GCFluids.OIL_STILL.get(), CAPACITY);
                case FUEL -> new FluidStack(GCFluids.FUEL_STILL.get(), CAPACITY);
                case EMPTY -> FluidStack.EMPTY;
            };
        }

        @Override
        public ItemStack getContainer() {
            return container;
        }

        @Override
        public int getTanks() {
            return 1;
        }

        @Override
        public FluidStack getFluidInTank(int tank) {
            return tank == 0 ? currentFluid() : FluidStack.EMPTY;
        }

        @Override
        public int getTankCapacity(int tank) {
            return tank == 0 ? CAPACITY : 0;
        }

        @Override
        public boolean isFluidValid(int tank, FluidStack stack) {
            return tank == 0 && (stack.is(GCTags.Fluids.OIL) || stack.is(GCTags.Fluids.FUEL));
        }

        @Override
        public int fill(FluidStack resource, FluidAction action) {
            if (container.getCount() != 1 || type() != CanisterType.EMPTY || resource.getAmount() < CAPACITY) {
                return 0;
            }
            Item target = null;
            if (resource.is(GCTags.Fluids.OIL)) {
                target = GCItems.OIL_CANISTER.get();
            } else if (resource.is(GCTags.Fluids.FUEL)) {
                target = GCItems.FUEL_CANISTER.get();
            }
            if (target == null) {
                return 0;
            }
            if (action.execute()) {
                container = new ItemStack(target);
            }
            return CAPACITY;
        }

        @Override
        public FluidStack drain(FluidStack resource, FluidAction action) {
            if (container.getCount() != 1 || resource.isEmpty() || resource.getAmount() < CAPACITY) {
                return FluidStack.EMPTY;
            }
            FluidStack current = currentFluid();
            if (current.isEmpty() || !FluidStack.isSameFluidSameComponents(current, resource)) {
                return FluidStack.EMPTY;
            }
            if (action.execute()) {
                container = new ItemStack(GCItems.EMPTY_LIQUID_CANISTER.get());
            }
            return current;
        }

        @Override
        public FluidStack drain(int maxDrain, FluidAction action) {
            if (container.getCount() != 1 || maxDrain < CAPACITY) {
                return FluidStack.EMPTY;
            }
            FluidStack current = currentFluid();
            if (current.isEmpty()) {
                return FluidStack.EMPTY;
            }
            if (action.execute()) {
                container = new ItemStack(GCItems.EMPTY_LIQUID_CANISTER.get());
            }
            return current;
        }
    }
}
