/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.mars.items;

import java.util.List;
import micdoodle8.mods.galacticraft.core.GCBlocks;
import micdoodle8.mods.galacticraft.core.GCDataComponents;
import micdoodle8.mods.galacticraft.core.blocks.LandingPadBlock;
import micdoodle8.mods.galacticraft.planets.mars.MarsEntities;
import micdoodle8.mods.galacticraft.planets.mars.entities.Tier2RocketEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

public class Tier2RocketItem extends Item {
    public Tier2RocketItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos clicked = context.getClickedPos();
        BlockPos center = null;

        for (int dx = -1; dx <= 1 && center == null; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                BlockPos candidate = clicked.offset(dx, 0, dz);
                if (LandingPadBlock.isComplete3x3(level, candidate, GCBlocks.LANDING_PAD.get())) {
                    center = candidate;
                    break;
                }
            }
        }

        if (center == null) {
            return InteractionResult.FAIL;
        }

        if (!level.isClientSide) {
            Tier2RocketEntity rocket = MarsEntities.TIER_2_ROCKET.get().create(level);
            if (rocket == null) {
                return InteractionResult.FAIL;
            }
            rocket.setPos(center.getX() + 0.5, center.getY() + 0.2, center.getZ() + 0.5);
            ItemStack stack = context.getItemInHand();
            rocket.setFuelStored(stack.getOrDefault(GCDataComponents.FUEL.get(), 0));
            rocket.setChestCount(stack.getOrDefault(GCDataComponents.CHEST_COUNT.get(), 0));
            level.addFreshEntity(rocket);

            if (context.getPlayer() != null && !context.getPlayer().isCreative()) {
                stack.shrink(1);
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        int fuel = stack.getOrDefault(GCDataComponents.FUEL.get(), 0);
        int chests = stack.getOrDefault(GCDataComponents.CHEST_COUNT.get(), 0);
        tooltip.add(Component.literal("Fuel: " + fuel + " / " + Tier2RocketEntity.MAX_FUEL + " mB")
                .withStyle(ChatFormatting.YELLOW));
        tooltip.add(Component.literal("Storage: " + chests + " Chests")
                .withStyle(ChatFormatting.GRAY));
    }
}
