/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.dimension.GCDimensions;
import micdoodle8.mods.galacticraft.core.dimension.GCTravelHelper;
import micdoodle8.mods.galacticraft.core.dimension.SpaceStationData;
import micdoodle8.mods.galacticraft.core.network.GCNetwork;
import micdoodle8.mods.galacticraft.planets.asteroids.dimension.AsteroidsDimensions;
import micdoodle8.mods.galacticraft.planets.mars.dimension.MarsDimensions;
import micdoodle8.mods.galacticraft.planets.venus.dimension.VenusDimensions;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

@EventBusSubscriber(modid = Constants.MOD_ID_CORE)
public final class GCCommands {
    private GCCommands() {
    }

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();
        dispatcher.register(Commands.literal("gcplanet")
                .requires(src -> src.hasPermission(2))
                .then(Commands.literal("moon").executes(ctx -> teleport(ctx.getSource(), GCDimensions.MOON, "Moon")))
                .then(Commands.literal("mars").executes(ctx -> teleport(ctx.getSource(), MarsDimensions.MARS, "Mars")))
                .then(Commands.literal("asteroids").executes(ctx -> teleport(ctx.getSource(), AsteroidsDimensions.ASTEROIDS, "Asteroids")))
                .then(Commands.literal("venus").executes(ctx -> teleport(ctx.getSource(), VenusDimensions.VENUS, "Venus")))
                .then(Commands.literal("overworld").executes(ctx -> teleport(ctx.getSource(), Level.OVERWORLD, "Overworld")))
                .then(Commands.literal("orbit").executes(ctx -> teleportToOrbit(ctx.getSource()))));

        dispatcher.register(Commands.literal("ssinvite")
                .then(Commands.argument("player", StringArgumentType.word())
                        .executes(ctx -> invite(ctx.getSource(), StringArgumentType.getString(ctx, "player")))));

        dispatcher.register(Commands.literal("ssuninvite")
                .then(Commands.argument("player", StringArgumentType.word())
                        .executes(ctx -> uninvite(ctx.getSource(), StringArgumentType.getString(ctx, "player")))));

        dispatcher.register(Commands.literal("ssrename")
                .then(Commands.argument("name", StringArgumentType.greedyString())
                        .executes(ctx -> rename(ctx.getSource(), StringArgumentType.getString(ctx, "name")))));
    }

    private static int teleport(CommandSourceStack source, ResourceKey<Level> target, String name) {
        if (!(source.getEntity() instanceof ServerPlayer player)) {
            source.sendFailure(Component.literal("Must be a player"));
            return 0;
        }
        if (GCTravelHelper.travelPlayer(player, target, false)) {
            source.sendSuccess(() -> Component.literal("Traveled to " + name), true);
            return 1;
        }
        source.sendFailure(Component.literal("Dimension unavailable: " + name));
        return 0;
    }

    private static int teleportToOrbit(CommandSourceStack source) {
        if (!(source.getEntity() instanceof ServerPlayer player) || player.getServer() == null) {
            source.sendFailure(Component.literal("Must be a player"));
            return 0;
        }
        SpaceStationData data = SpaceStationData.get(player.getServer());
        SpaceStationData.StationEntry entry = data.findOwnedStation(player.getUUID());
        if (entry == null) {
            entry = data.createStation(player);
        }
        if (GCTravelHelper.travelToStation(player, entry.id())) {
            String stationName = entry.stationName();
            source.sendSuccess(() -> Component.literal("Traveled to " + stationName), true);
            return 1;
        }
        source.sendFailure(Component.literal("Orbit dimension unavailable"));
        return 0;
    }

    private static int invite(CommandSourceStack source, String targetName) {
        if (!(source.getEntity() instanceof ServerPlayer player) || player.getServer() == null) {
            source.sendFailure(Component.literal("Must be a player"));
            return 0;
        }
        SpaceStationData data = SpaceStationData.get(player.getServer());
        SpaceStationData.StationEntry owned = data.findOwnedStation(player.getUUID());
        if (owned == null) {
            source.sendFailure(Component.literal("You do not own a Space Station."));
            return 0;
        }
        data.invitePlayer(owned.id(), targetName);
        ServerPlayer invited = player.getServer().getPlayerList().getPlayerByName(targetName);
        if (invited != null) {
            GCNetwork.syncStationsToPlayer(invited);
        }
        source.sendSuccess(() -> Component.literal("Invited " + targetName + " to " + owned.stationName()), false);
        return 1;
    }

    private static int uninvite(CommandSourceStack source, String targetName) {
        if (!(source.getEntity() instanceof ServerPlayer player) || player.getServer() == null) {
            source.sendFailure(Component.literal("Must be a player"));
            return 0;
        }
        SpaceStationData data = SpaceStationData.get(player.getServer());
        SpaceStationData.StationEntry owned = data.findOwnedStation(player.getUUID());
        if (owned == null) {
            source.sendFailure(Component.literal("You do not own a Space Station."));
            return 0;
        }
        data.uninvitePlayer(owned.id(), targetName);
        ServerPlayer removed = player.getServer().getPlayerList().getPlayerByName(targetName);
        if (removed != null) {
            GCNetwork.syncStationsToPlayer(removed);
        }
        source.sendSuccess(() -> Component.literal("Removed " + targetName + " from " + owned.stationName()), false);
        return 1;
    }

    private static int rename(CommandSourceStack source, String name) {
        if (!(source.getEntity() instanceof ServerPlayer player) || player.getServer() == null) {
            source.sendFailure(Component.literal("Must be a player"));
            return 0;
        }
        SpaceStationData data = SpaceStationData.get(player.getServer());
        SpaceStationData.StationEntry owned = data.findOwnedStation(player.getUUID());
        if (owned == null) {
            source.sendFailure(Component.literal("You do not own a Space Station."));
            return 0;
        }
        data.renameStation(owned.id(), name);
        GCNetwork.syncStationsToPlayer(player);
        source.sendSuccess(() -> Component.literal("Renamed Space Station to " + name), false);
        return 1;
    }
}
