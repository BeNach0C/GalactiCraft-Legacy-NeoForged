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
import micdoodle8.mods.galacticraft.planets.mars.dimension.MarsDimensions;
import micdoodle8.mods.galacticraft.planets.mars.worldgen.MarsStructures;
import micdoodle8.mods.galacticraft.planets.venus.dimension.VenusDimensions;
import micdoodle8.mods.galacticraft.planets.venus.worldgen.VenusStructures;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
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
            ResourceKey<Structure> targetStructure = resolveDungeonKey(sl.dimension());
            if (targetStructure == null) {
                player.displayClientMessage(Component.literal("Use the Dungeon Finder on Moon, Mars, or Venus."), true);
                return InteractionResultHolder.fail(stack);
            }
            Registry<Structure> reg = sl.registryAccess().registryOrThrow(Registries.STRUCTURE);
            Holder<Structure> dungeonHolder = reg.getHolder(targetStructure).orElse(null);
            if (dungeonHolder == null) {
                player.displayClientMessage(Component.literal("No Dungeon registered for this planet."), true);
                return InteractionResultHolder.fail(stack);
            }
            Pair<BlockPos, Holder<Structure>> found = sl.getChunkSource().getGenerator().findNearestMapStructure(
                    sl, HolderSet.direct(dungeonHolder), player.blockPosition(), 100, false);
            if (found != null) {
                BlockPos target = found.getFirst();
                double dx = target.getX() - player.getX();
                double dz = target.getZ() - player.getZ();
                int dist = (int) Math.hypot(dx, dz);
                String dir = cardinalDirection(dx, dz);
                player.displayClientMessage(Component.literal(
                        "Nearest Dungeon: X=" + target.getX() + ", Z=" + target.getZ()
                                + " (" + dist + "m " + dir + ")"), false);
            } else {
                player.displayClientMessage(Component.literal("No Dungeon detected nearby."), true);
            }
            player.getCooldowns().addCooldown(this, 40);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }

    private static ResourceKey<Structure> resolveDungeonKey(ResourceKey<Level> dimension) {
        if (dimension.equals(GCDimensions.MOON)) {
            return GCStructures.MOON_DUNGEON_KEY;
        }
        if (dimension.equals(MarsDimensions.MARS)) {
            return MarsStructures.MARS_DUNGEON_KEY;
        }
        if (dimension.equals(VenusDimensions.VENUS)) {
            return VenusStructures.VENUS_DUNGEON_KEY;
        }
        return null;
    }

    private static String cardinalDirection(double dx, double dz) {
        double angle = Math.toDegrees(Math.atan2(dz, dx));
        if (angle < 0) angle += 360.0;
        String[] dirs = {"E", "SE", "S", "SW", "W", "NW", "N", "NE"};
        return dirs[(int) Math.round(angle / 45.0) % 8];
    }
}
