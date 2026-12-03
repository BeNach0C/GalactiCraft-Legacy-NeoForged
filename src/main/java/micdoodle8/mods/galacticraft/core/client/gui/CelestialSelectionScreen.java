/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client.gui;

import java.util.List;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.celestial.CelestialBody;
import micdoodle8.mods.galacticraft.core.celestial.CelestialRegistry;
import micdoodle8.mods.galacticraft.core.client.ClientOrbitState;
import micdoodle8.mods.galacticraft.core.network.GCNetwork;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.network.PacketDistributor;

/**
 * Legacy-style Celestial Selection map screen for choosing planetary destinations and Space Stations.
 */
public class CelestialSelectionScreen extends Screen {
    private final int rocketTier;
    private CelestialBody selected = CelestialRegistry.MOON;

    public CelestialSelectionScreen() {
        this(1);
    }

    public CelestialSelectionScreen(int rocketTier) {
        super(Component.literal("Celestial Selection"));
        this.rocketTier = Math.max(1, rocketTier);
    }

    @Override
    protected void init() {
        super.init();
        List<CelestialBody> targets = CelestialRegistry.reachableDestinations(this.rocketTier).stream()
                .filter(body -> !(body instanceof CelestialBody.Satellite))
                .toList();
        int y = 48;
        for (CelestialBody body : targets) {
            addRenderableWidget(Button.builder(Component.literal(body.displayName()), btn -> selected = body)
                    .bounds(24, y, 120, 20)
                    .build());
            y += 26;
        }

        // Right-hand Space Stations panel
        int rightX = this.width - 170;
        int stationY = 48;
        for (ClientOrbitState.StationSummary station : ClientOrbitState.STATIONS) {
            final int id = station.id();
            addRenderableWidget(Button.builder(Component.literal(station.name()), btn -> {
                PacketDistributor.sendToServer(new GCNetwork.TravelToStationPayload(id));
                onClose();
            }).bounds(rightX, stationY, 146, 20).build());
            stationY += 24;
        }

        addRenderableWidget(Button.builder(
                        Component.literal("Create Space Station"),
                        btn -> PacketDistributor.sendToServer(new GCNetwork.CreateSpaceStationPayload()))
                .bounds(rightX, Math.max(stationY + 6, 80), 146, 20)
                .build());

        addRenderableWidget(Button.builder(Component.literal("Launch"), btn -> {
            if (selected != null) {
                PacketDistributor.sendToServer(new GCNetwork.TravelToBodyPayload(selected.id(), this.rocketTier));
                onClose();
            }
        }).bounds(this.width - 130, this.height - 40, 100, 22).build());
    }

    public void rebuildStationWidgets() {
        this.rebuildWidgets();
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        graphics.fill(0, 0, this.width, this.height, 0xFF040714);
        super.render(graphics, mouseX, mouseY, partialTick);

        graphics.drawCenteredString(this.font, "Solar System: Sol (Tier " + this.rocketTier + ")", this.width / 2, 16, 0xFF88CCFF);
        graphics.drawString(this.font, "Space Stations", this.width - 170, 34, 0xFF88FFAA, true);
        graphics.drawString(this.font, "32 Tin, 16 Alum, 24 Iron, 1 Adv. Wafer", this.width - 196, this.height - 62, 0xFFCCCCCC, true);

        // Draw body icons across orbital view
        int centerX = this.width / 2 + 10;
        int centerY = this.height / 2;
        graphics.blit(Constants.rl("textures/gui/celestialbodies/sol.png"), centerX - 16, centerY - 16, 0, 0, 32, 32, 32, 32);
        graphics.blit(Constants.rl("textures/gui/celestialbodies/earth.png"), centerX + 52, centerY - 12, 0, 0, 24, 24, 24, 24);
        graphics.blit(Constants.rl("textures/gui/celestialbodies/moon.png"), centerX + 86, centerY - 6, 0, 0, 12, 12, 12, 12);
        graphics.blit(Constants.rl(Constants.MOD_ID_PLANETS, "textures/gui/planets/mars.png"),
                centerX + 116, centerY - 10, 0, 0, 20, 20, 20, 20);

        if (selected != null) {
            int infoX = 24;
            int infoY = this.height - 70;
            graphics.drawString(this.font, "Destination: " + selected.displayName(), infoX, infoY, 0xFFFFFFFF, true);
            graphics.drawString(this.font, "Rocket Tier Required: " + selected.requiredTier(), infoX, infoY + 12, 0xFFAAAAAA, true);
            graphics.drawString(this.font, "Gravity: " + selected.gravity() + "g | "
                    + (selected.isBreathable() ? "Breathable" : "Vacuum"), infoX, infoY + 24, 0xFF88FFAA, true);
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
