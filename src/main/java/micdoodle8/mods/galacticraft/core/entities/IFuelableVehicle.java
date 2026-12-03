/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.entities;

/**
 * Implemented by fuelable Galacticraft vehicles (Rockets, Buggies) docked on pads.
 */
public interface IFuelableVehicle {
    int fillFuel(int maxFill, boolean simulate);

    int getFuelStored();

    int getMaxFuelCapacity();

    default boolean triggerLaunch() {
        return false;
    }

    default boolean canLaunch() {
        return false;
    }
}
