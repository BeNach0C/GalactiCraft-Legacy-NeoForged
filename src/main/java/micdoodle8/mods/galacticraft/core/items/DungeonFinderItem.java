/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.items;

import com.mojang.datafixers.util.Pair;
import micdoodle8.mods.galacticraft.core.dimension.GCDimensions;
import micdoodle8.mods.galacticraft.core.worldgen.GCStructures;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.structure.Structure;

public class DungeonFinderItem extends Item {
    public DungeonFinderItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide && level instanceof ServerLevel sl) {
            if (!sl.dimension().equals(GCDimensions.MOON)) {
                player.displayClientMessage(Component.literal("Use the Dungeon Finder while on the Moon."), true);
                return InteractionResultHolder.fail(stack);
            }
            Registry<Structure> reg = sl.registryAccess().registryOrThrow(Registries.STRUCTURE);
            Holder<Structure> dungeonHolder = reg.getHolder(GCStructures.MOON_DUNGEON_KEY).orElse(null);
            if (dungeonHolder == null) {
                player.displayClientMessage(Component.literal("No Moon Dungeon registered."), true);
                return InteractionResultHolder.fail(stack);
            }
            Pair<BlockPos, Holder<Structure>> found = sl.getChunkSource().getGenerator().findNearestMapStructure(
                    sl, HolderSet.direct(dungeonHolder), player.blockPosition(), 64, false);
            if (found != null) {
                BlockPos target = found.getFirst();
                int dist = (int) Math.hypot(target.getX() - player.getX(), target.getZ() - player.getZ());
                player.displayClientMessage(Component.literal(
                        "Nearest Moon Dungeon: X=" + target.getX() + ", Z=" + target.getZ() + " (" + dist + "m)"), false);
            } else {
                player.displayClientMessage(Component.literal("No Moon Dungeon detected nearby."), true);
            }
            player.getCooldowns().addCooldown(this, 40);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}
