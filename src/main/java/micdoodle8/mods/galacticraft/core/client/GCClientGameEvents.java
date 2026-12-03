/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client;

import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.client.gui.OxygenHudOverlay;
import micdoodle8.mods.galacticraft.core.entities.IFuelableVehicle;
import micdoodle8.mods.galacticraft.core.entities.LanderEntity;
import micdoodle8.mods.galacticraft.core.network.GCNetwork;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.neoforge.network.PacketDistributor;

@EventBusSubscriber(modid = Constants.MOD_ID_CORE, value = Dist.CLIENT)
public final class GCClientGameEvents {
    private GCClientGameEvents() {
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) {
            return;
        }
        while (GCClientEvents.OPEN_EXTENDED_INVENTORY.consumeClick()) {
            PacketDistributor.sendToServer(new GCNetwork.OpenExtendedInventoryPayload());
        }
        while (GCClientEvents.OPEN_CELESTIAL_MAP.consumeClick()) {
            int tier = mc.player.isCreative() ? 3 : 1;
            ClientScreenOpener.openCelestialScreen(tier);
        }
        if (mc.player.getVehicle() instanceof IFuelableVehicle rocket
                && rocket.canLaunch()
                && mc.options.keyJump.isDown()) {
            PacketDistributor.sendToServer(new GCNetwork.RocketLaunchPayload());
        } else if (mc.player.getVehicle() instanceof LanderEntity lander) {
            boolean wantBrake = mc.options.keyJump.isDown();
            if (wantBrake != lander.isBraking()) {
                PacketDistributor.sendToServer(new GCNetwork.LanderBrakePayload(wantBrake));
            }
        }
    }

    @SubscribeEvent
    public static void onRenderGui(RenderGuiEvent.Post event) {
        OxygenHudOverlay.render(event.getGuiGraphics());
    }
}
