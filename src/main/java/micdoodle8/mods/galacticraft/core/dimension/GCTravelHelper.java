/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.dimension;

import micdoodle8.mods.galacticraft.core.GCEntities;
import micdoodle8.mods.galacticraft.core.entities.LanderEntity;
import micdoodle8.mods.galacticraft.core.network.GCNetwork;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.portal.DimensionTransition;
import net.minecraft.world.phys.Vec3;

/**
 * Shared server-side dimension transfer helper used by rockets, Celestial screen, and /gcplanet command.
 */
public final class GCTravelHelper {
    private GCTravelHelper() {
    }

    public static boolean travelPlayer(ServerPlayer player, ResourceKey<Level> targetKey, boolean safeDescent) {
        MinecraftServer server = player.getServer();
        if (server == null) {
            return false;
        }
        ServerLevel targetLevel = server.getLevel(targetKey);
        if (targetLevel == null) {
            return false;
        }
        BlockPos col = BlockPos.containing(player.getX(), 120, player.getZ());
        targetLevel.getChunkAt(col);
        int surfaceY = targetLevel.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, col.getX(), col.getZ());
        double destY = safeDescent ? Math.max(surfaceY + 45.0, 140.0) : Math.max(surfaceY + 2.0, 65.0);

        player.stopRiding();
        player.changeDimension(new DimensionTransition(
                targetLevel,
                new Vec3(player.getX(), destY, player.getZ()),
                Vec3.ZERO,
                player.getYRot(),
                player.getXRot(),
                DimensionTransition.DO_NOTHING));
        if (safeDescent && targetKey.equals(GCDimensions.MOON)) {
            LanderEntity lander = GCEntities.LANDER.get().create(targetLevel);
            if (lander != null) {
                lander.setPos(player.getX(), destY, player.getZ());
                targetLevel.addFreshEntity(lander);
                player.startRiding(lander, true);
            } else {
                player.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 240, 0, false, false));
            }
        } else if (safeDescent) {
            player.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 240, 0, false, false));
        }
        player.resetFallDistance();
        return true;
    }

    public static boolean travelToStation(ServerPlayer player, int stationId) {
        MinecraftServer server = player.getServer();
        if (server == null) {
            return false;
        }
        ServerLevel orbitLevel = server.getLevel(GCDimensions.OVERWORLD_ORBIT);
        if (orbitLevel == null) {
            return false;
        }
        SpaceStationData data = SpaceStationData.get(server);
        SpaceStationData.StationEntry entry = data.getById(stationId);
        if (entry == null || !entry.canAccess(player)) {
            return false;
        }
        SpaceStationGenerator.generateIfNeeded(orbitLevel, data, entry);
        BlockPos dest = entry.center().above(2);
        player.stopRiding();
        player.changeDimension(new DimensionTransition(
                orbitLevel,
                new Vec3(dest.getX() + 0.5, dest.getY(), dest.getZ() + 0.5),
                Vec3.ZERO,
                player.getYRot(),
                player.getXRot(),
                DimensionTransition.DO_NOTHING));
        player.resetFallDistance();
        GCNetwork.syncStationsToPlayer(player);
        return true;
    }
}
