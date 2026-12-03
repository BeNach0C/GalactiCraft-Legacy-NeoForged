/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client;

import micdoodle8.mods.galacticraft.core.client.gui.CelestialSelectionScreen;
import net.minecraft.client.Minecraft;

/**
 * Isolated client-only screen opener so server packet registration never eagerly loads Screen classes.
 */
public final class ClientScreenOpener {
    private ClientScreenOpener() {
    }

    public static void openCelestialScreen() {
        openCelestialScreen(1);
    }

    public static void openCelestialScreen(int rocketTier) {
        Minecraft.getInstance().setScreen(new CelestialSelectionScreen(rocketTier));
    }

    public static void refreshCelestialScreen() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.screen instanceof CelestialSelectionScreen screen) {
            screen.rebuildStationWidgets();
        }
    }
}
