/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.network;

import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.List;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.advancement.GCTriggers;
import micdoodle8.mods.galacticraft.core.celestial.CelestialBody;
import micdoodle8.mods.galacticraft.core.celestial.CelestialRegistry;
import micdoodle8.mods.galacticraft.core.client.ClientOrbitState;
import micdoodle8.mods.galacticraft.core.client.ClientOxygenHudState;
import micdoodle8.mods.galacticraft.core.client.ClientScreenOpener;
import micdoodle8.mods.galacticraft.core.dimension.GCTravelHelper;
import micdoodle8.mods.galacticraft.core.dimension.SpaceStationData;
import micdoodle8.mods.galacticraft.core.dimension.SpaceStationRecipe;
import micdoodle8.mods.galacticraft.core.entities.IFuelableVehicle;
import micdoodle8.mods.galacticraft.core.entities.LanderEntity;
import micdoodle8.mods.galacticraft.core.entities.Tier1RocketEntity;
import micdoodle8.mods.galacticraft.core.inventory.ExtendedInventoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.SimpleMenuProvider;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = Constants.MOD_ID_CORE)
public final class GCNetwork {
    private GCNetwork() {
    }

    public record OpenExtendedInventoryPayload() implements CustomPacketPayload {
        public static final Type<OpenExtendedInventoryPayload> TYPE =
                new Type<>(Constants.rl("open_extended_inventory"));
        public static final StreamCodec<ByteBuf, OpenExtendedInventoryPayload> STREAM_CODEC =
                StreamCodec.unit(new OpenExtendedInventoryPayload());

        @Override
        public Type<? extends CustomPacketPayload> type() {
            return TYPE;
        }
    }

    public record OpenRocketInventoryPayload() implements CustomPacketPayload {
        public static final Type<OpenRocketInventoryPayload> TYPE =
                new Type<>(Constants.rl("open_rocket_inventory"));
        public static final StreamCodec<ByteBuf, OpenRocketInventoryPayload> STREAM_CODEC =
                StreamCodec.unit(new OpenRocketInventoryPayload());

        @Override
        public Type<? extends CustomPacketPayload> type() {
            return TYPE;
        }
    }

    public record RocketLaunchPayload() implements CustomPacketPayload {
        public static final Type<RocketLaunchPayload> TYPE =
                new Type<>(Constants.rl("rocket_launch"));
        public static final StreamCodec<ByteBuf, RocketLaunchPayload> STREAM_CODEC =
                StreamCodec.unit(new RocketLaunchPayload());

        @Override
        public Type<? extends CustomPacketPayload> type() {
            return TYPE;
        }
    }

    public record LanderBrakePayload(boolean braking) implements CustomPacketPayload {
        public static final Type<LanderBrakePayload> TYPE =
                new Type<>(Constants.rl("lander_brake"));
        public static final StreamCodec<ByteBuf, LanderBrakePayload> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.BOOL, LanderBrakePayload::braking,
                LanderBrakePayload::new);

        @Override
        public Type<? extends CustomPacketPayload> type() {
            return TYPE;
        }
    }

    public record SyncOxygenHudPayload(
            int tank1,
            int tank1Max,
            int tank2,
            int tank2Max,
            boolean hasGear,
            boolean breathable) implements CustomPacketPayload {
        public static final Type<SyncOxygenHudPayload> TYPE =
                new Type<>(Constants.rl("sync_oxygen_hud"));
        public static final StreamCodec<ByteBuf, SyncOxygenHudPayload> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, SyncOxygenHudPayload::tank1,
                ByteBufCodecs.VAR_INT, SyncOxygenHudPayload::tank1Max,
                ByteBufCodecs.VAR_INT, SyncOxygenHudPayload::tank2,
                ByteBufCodecs.VAR_INT, SyncOxygenHudPayload::tank2Max,
                ByteBufCodecs.BOOL, SyncOxygenHudStatePayload -> SyncOxygenHudStatePayload.hasGear(),
                ByteBufCodecs.BOOL, SyncOxygenHudPayload::breathable,
                SyncOxygenHudPayload::new);

        @Override
        public Type<? extends CustomPacketPayload> type() {
            return TYPE;
        }
    }

    public record OpenCelestialScreenPayload(int rocketTier) implements CustomPacketPayload {
        public static final Type<OpenCelestialScreenPayload> TYPE =
                new Type<>(Constants.rl("open_celestial_screen"));
        public static final StreamCodec<ByteBuf, OpenCelestialScreenPayload> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, OpenCelestialScreenPayload::rocketTier,
                OpenCelestialScreenPayload::new);

        @Override
        public Type<? extends CustomPacketPayload> type() {
            return TYPE;
        }
    }

    public record TravelToBodyPayload(ResourceLocation bodyId, int rocketTier) implements CustomPacketPayload {
        public static final Type<TravelToBodyPayload> TYPE =
                new Type<>(Constants.rl("travel_to_body"));
        public static final StreamCodec<ByteBuf, TravelToBodyPayload> STREAM_CODEC = StreamCodec.composite(
                ResourceLocation.STREAM_CODEC, TravelToBodyPayload::bodyId,
                ByteBufCodecs.VAR_INT, TravelToBodyPayload::rocketTier,
                TravelToBodyPayload::new);

        @Override
        public Type<? extends CustomPacketPayload> type() {
            return TYPE;
        }
    }

    public record CreateSpaceStationPayload() implements CustomPacketPayload {
        public static final Type<CreateSpaceStationPayload> TYPE =
                new Type<>(Constants.rl("create_space_station"));
        public static final StreamCodec<ByteBuf, CreateSpaceStationPayload> STREAM_CODEC =
                StreamCodec.unit(new CreateSpaceStationPayload());

        @Override
        public Type<? extends CustomPacketPayload> type() {
            return TYPE;
        }
    }

    public record TravelToStationPayload(int stationId) implements CustomPacketPayload {
        public static final Type<TravelToStationPayload> TYPE =
                new Type<>(Constants.rl("travel_to_station"));
        public static final StreamCodec<ByteBuf, TravelToStationPayload> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, TravelToStationPayload::stationId,
                TravelToStationPayload::new);

        @Override
        public Type<? extends CustomPacketPayload> type() {
            return TYPE;
        }
    }

    public record SyncOrbitSpinPayload(float spinAngle, float angularVelocity, String stationName)
            implements CustomPacketPayload {
        public static final Type<SyncOrbitSpinPayload> TYPE =
                new Type<>(Constants.rl("sync_orbit_spin"));
        public static final StreamCodec<ByteBuf, SyncOrbitSpinPayload> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.FLOAT, SyncOrbitSpinPayload::spinAngle,
                ByteBufCodecs.FLOAT, SyncOrbitSpinPayload::angularVelocity,
                ByteBufCodecs.STRING_UTF8, SyncOrbitSpinPayload::stationName,
                SyncOrbitSpinPayload::new);

        @Override
        public Type<? extends CustomPacketPayload> type() {
            return TYPE;
        }
    }

    public record SyncStationsPayload(List<ClientOrbitState.StationSummary> stations) implements CustomPacketPayload {
        public static final Type<SyncStationsPayload> TYPE =
                new Type<>(Constants.rl("sync_stations"));
        public static final StreamCodec<ByteBuf, SyncStationsPayload> STREAM_CODEC = StreamCodec.composite(
                ClientOrbitState.StationSummary.STREAM_CODEC.apply(ByteBufCodecs.list()),
                SyncStationsPayload::stations,
                SyncStationsPayload::new);

        @Override
        public Type<? extends CustomPacketPayload> type() {
            return TYPE;
        }
    }

    @SubscribeEvent
    public static void onRegisterPayloads(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar(Constants.MOD_ID_CORE).versioned("1");
        registrar.playToServer(
                OpenExtendedInventoryPayload.TYPE,
                OpenExtendedInventoryPayload.STREAM_CODEC,
                GCNetwork::handleOpenExtendedInventory);
        registrar.playToServer(
                OpenRocketInventoryPayload.TYPE,
                OpenRocketInventoryPayload.STREAM_CODEC,
                GCNetwork::handleOpenRocketInventory);
        registrar.playToServer(
                TravelToBodyPayload.TYPE,
                TravelToBodyPayload.STREAM_CODEC,
                GCNetwork::handleTravelToBody);
        registrar.playToServer(
                RocketLaunchPayload.TYPE,
                RocketLaunchPayload.STREAM_CODEC,
                GCNetwork::handleRocketLaunch);
        registrar.playToServer(
                LanderBrakePayload.TYPE,
                LanderBrakePayload.STREAM_CODEC,
                GCNetwork::handleLanderBrake);
        registrar.playToServer(
                CreateSpaceStationPayload.TYPE,
                CreateSpaceStationPayload.STREAM_CODEC,
                GCNetwork::handleCreateSpaceStation);
        registrar.playToServer(
                TravelToStationPayload.TYPE,
                TravelToStationPayload.STREAM_CODEC,
                GCNetwork::handleTravelToStation);
        registrar.playToClient(
                SyncOxygenHudPayload.TYPE,
                SyncOxygenHudPayload.STREAM_CODEC,
                GCNetwork::handleSyncOxygenHud);
        registrar.playToClient(
                OpenCelestialScreenPayload.TYPE,
                OpenCelestialScreenPayload.STREAM_CODEC,
                GCNetwork::handleOpenCelestialScreen);
        registrar.playToClient(
                SyncOrbitSpinPayload.TYPE,
                SyncOrbitSpinPayload.STREAM_CODEC,
                GCNetwork::handleSyncOrbitSpin);
        registrar.playToClient(
                SyncStationsPayload.TYPE,
                SyncStationsPayload.STREAM_CODEC,
                GCNetwork::handleSyncStations);
    }

    public static void syncStationsToPlayer(ServerPlayer player) {
        if (player.getServer() == null) {
            return;
        }
        SpaceStationData data = SpaceStationData.get(player.getServer());
        List<ClientOrbitState.StationSummary> list = new ArrayList<>();
        for (SpaceStationData.StationEntry entry : data.findAccessibleStations(player)) {
            list.add(new ClientOrbitState.StationSummary(entry.id(), entry.stationName(), entry.ownerName()));
        }
        PacketDistributor.sendToPlayer(player, new SyncStationsPayload(list));
    }

    private static void handleOpenExtendedInventory(OpenExtendedInventoryPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer serverPlayer) {
                serverPlayer.openMenu(new SimpleMenuProvider(
                        (id, inv, p) -> new ExtendedInventoryMenu(id, inv),
                        Component.translatable("container.galacticraftcore.extended_inventory")));
            }
        });
    }

    private static void handleSyncOxygenHud(SyncOxygenHudPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            ClientOxygenHudState.tank1 = payload.tank1();
            ClientOxygenHudState.tank1Max = payload.tank1Max();
            ClientOxygenHudState.tank2 = payload.tank2();
            ClientOxygenHudState.tank2Max = payload.tank2Max();
            ClientOxygenHudState.hasGear = payload.hasGear();
            ClientOxygenHudState.breathable = payload.breathable();
        });
    }

    private static void handleOpenCelestialScreen(OpenCelestialScreenPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> ClientScreenOpener.openCelestialScreen(payload.rocketTier()));
    }

    private static void handleSyncOrbitSpin(SyncOrbitSpinPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            ClientOrbitState.spinAngle = payload.spinAngle();
            ClientOrbitState.angularVelocity = payload.angularVelocity();
            ClientOrbitState.stationName = payload.stationName();
        });
    }

    private static void handleSyncStations(SyncStationsPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            ClientOrbitState.STATIONS.clear();
            ClientOrbitState.STATIONS.addAll(payload.stations());
            ClientScreenOpener.refreshCelestialScreen();
        });
    }

    private static void handleOpenRocketInventory(OpenRocketInventoryPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer serverPlayer)) {
                return;
            }
            if (serverPlayer.getVehicle() instanceof Tier1RocketEntity rocket) {
                rocket.openInventory(serverPlayer);
            } else if (serverPlayer.getVehicle() instanceof IFuelableVehicle vehicle) {
                serverPlayer.displayClientMessage(
                        Component.literal("Vehicle Fuel: " + vehicle.getFuelStored()
                                + " / " + vehicle.getMaxFuelCapacity() + " mB"),
                        false);
            }
        });
    }

    private static void handleTravelToBody(TravelToBodyPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer serverPlayer)) {
                return;
            }
            CelestialBody body = CelestialRegistry.get(payload.bodyId()).orElse(null);
            if (body != null && body.isReachable(Math.max(1, payload.rocketTier())) && body.targetDimension() != null) {
                GCTravelHelper.travelPlayer(serverPlayer, body.targetDimension(), true);
            }
        });
    }

    private static void handleRocketLaunch(RocketLaunchPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer serverPlayer
                    && serverPlayer.getVehicle() instanceof IFuelableVehicle rocket) {
                rocket.triggerLaunch();
            }
        });
    }

    private static void handleLanderBrake(LanderBrakePayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer serverPlayer
                    && serverPlayer.getVehicle() instanceof LanderEntity lander) {
                lander.setBraking(payload.braking());
            }
        });
    }

    private static void handleCreateSpaceStation(CreateSpaceStationPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer serverPlayer) || serverPlayer.getServer() == null) {
                return;
            }
            SpaceStationData data = SpaceStationData.get(serverPlayer.getServer());
            if (data.findOwnedStation(serverPlayer.getUUID()) != null) {
                serverPlayer.displayClientMessage(Component.literal("You already own an Overworld Space Station."), false);
                syncStationsToPlayer(serverPlayer);
                return;
            }
            if (!SpaceStationRecipe.consumeIngredients(serverPlayer)) {
                serverPlayer.displayClientMessage(
                        Component.literal("Missing Space Station materials (32 Tin, 16 Aluminum, 24 Iron, 1 Adv. Wafer)."),
                        false);
                return;
            }
            SpaceStationData.StationEntry created = data.createStation(serverPlayer);
            GCTriggers.CREATE_SPACE_STATION.get().trigger(serverPlayer);
            syncStationsToPlayer(serverPlayer);
            serverPlayer.displayClientMessage(
                    Component.literal("Created Space Station: " + created.stationName()), false);
        });
    }

    private static void handleTravelToStation(TravelToStationPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer serverPlayer) {
                GCTravelHelper.travelToStation(serverPlayer, payload.stationId());
            }
        });
    }
}
