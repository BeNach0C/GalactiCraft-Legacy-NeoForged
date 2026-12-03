/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client;

/**
 * Pure data cache synced from server for rendering the client Oxygen HUD.
 */
public final class ClientOxygenHudState {
    public static volatile int tank1;
    public static volatile int tank1Max;
    public static volatile int tank2;
    public static volatile int tank2Max;
    public static volatile boolean hasGear;
    public static volatile boolean breathable = true;

    private ClientOxygenHudState() {
    }
}
