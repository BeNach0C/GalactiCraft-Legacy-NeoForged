/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.items;

import java.util.List;
import micdoodle8.mods.galacticraft.core.GCDataComponents;
import micdoodle8.mods.galacticraft.core.GCEntities;
import micdoodle8.mods.galacticraft.core.entities.BuggyEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

public class BuggyItem extends Item {
    public BuggyItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        if (!level.isClientSide) {
            BuggyEntity buggy = GCEntities.BUGGY.get().create(level);
            if (buggy == null) {
                return InteractionResult.FAIL;
            }
            buggy.setPos(pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5);
            buggy.setYRot(context.getHorizontalDirection().toYRot());
            ItemStack stack = context.getItemInHand();
            buggy.setFuelStored(stack.getOrDefault(GCDataComponents.FUEL.get(), 0));
            buggy.setChestCount(stack.getOrDefault(GCDataComponents.CHEST_COUNT.get(), 0));
            level.addFreshEntity(buggy);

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
        tooltip.add(Component.literal("Fuel: " + fuel + " / " + BuggyEntity.MAX_FUEL + " mB")
                .withStyle(ChatFormatting.YELLOW));
        tooltip.add(Component.literal("Storage: " + chests + " Boxes")
                .withStyle(ChatFormatting.GRAY));
    }
}
