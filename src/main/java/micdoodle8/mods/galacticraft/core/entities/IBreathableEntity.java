/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.entities;

/**
 * Marker interface for Galacticraft mobs and species adapted to survive in airless vacuum dimensions.
 */
public interface IBreathableEntity {
    default boolean canBreatheInVacuum() {
        return true;
    }
}
