/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.dimension;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.network.GCNetwork;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

/**
 * Steps space station spin state each tick in Overworld Orbit and syncs orbit state to players.
 */
@EventBusSubscriber(modid = Constants.MOD_ID_CORE)
public final class OrbitEvents {
    private OrbitEvents() {
    }

    @SubscribeEvent
    public static void onLevelTick(LevelTickEvent.Post event) {
        if (!(event.getLevel() instanceof ServerLevel sl) || !sl.dimension().equals(GCDimensions.OVERWORLD_ORBIT)) {
            return;
        }
        SpaceStationData data = SpaceStationData.get(sl.getServer());
        data.tickAllStations();

        if (sl.getGameTime() % 2 == 0) {
            for (ServerPlayer player : sl.players()) {
                SpaceStationData.StationEntry entry = data.findNearestStation(player.blockPosition());
                if (entry != null) {
                    PacketDistributor.sendToPlayer(
                            player,
                            new GCNetwork.SyncOrbitSpinPayload(
                                    entry.spinAngle(), entry.angularVelocity(), entry.stationName()));
                }
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            GCNetwork.syncStationsToPlayer(player);
        }
    }
}
