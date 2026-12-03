/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.network;

import io.netty.buffer.ByteBuf;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.client.ClientOxygenHudState;
import micdoodle8.mods.galacticraft.core.inventory.ExtendedInventoryMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.SimpleMenuProvider;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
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
                ByteBufCodecs.BOOL, SyncOxygenHudPayload::hasGear,
                ByteBufCodecs.BOOL, SyncOxygenHudPayload::breathable,
                SyncOxygenHudPayload::new);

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
        registrar.playToClient(
                SyncOxygenHudPayload.TYPE,
                SyncOxygenHudPayload.STREAM_CODEC,
                GCNetwork::handleSyncOxygenHud);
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
}
