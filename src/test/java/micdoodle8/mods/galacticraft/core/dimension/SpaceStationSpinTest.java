/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.dimension;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SpaceStationSpinTest {
    @Test
    public void testStationSpacingAndTorqueSigns() {
        assertEquals(0, SpinPhysics.stationCenterX(0));
        assertEquals(1024, SpinPhysics.stationCenterX(1));
        assertEquals(-1024, SpinPhysics.stationCenterX(-1));

        // Radial thruster aligned with offset produces zero torque
        assertEquals(0, SpinPhysics.computeTorqueSign(4, 0, 1, 0));
        // Orthogonal thrusters produce opposing signs
        assertEquals(1, SpinPhysics.computeTorqueSign(4, 0, 0, 1));
        assertEquals(-1, SpinPhysics.computeTorqueSign(4, 0, 0, -1));
    }

    @Test
    public void testVelocityClampingAndDamping() {
        assertEquals(0.0F, SpinPhysics.computeTargetVelocity(3, 3), 1e-6F);
        assertEquals(SpinPhysics.MAX_RAD_PER_TICK, SpinPhysics.computeTargetVelocity(20, 0), 1e-6F);
        assertEquals(-SpinPhysics.MAX_RAD_PER_TICK, SpinPhysics.computeTargetVelocity(0, 20), 1e-6F);

        float v = SpinPhysics.stepAngularVelocity(0.0F, 0.01F);
        assertEquals(SpinPhysics.TORQUE_PER_THRUSTER, v, 1e-6F);

        // Decelerates under damping down to zero cutoff
        float damped = SpinPhysics.stepAngularVelocity(0.02F, 0.0F);
        assertTrue(damped < 0.02F && damped > 0.0F);
        assertEquals(0.0F, SpinPhysics.stepAngularVelocity(5e-6F, 0.0F), 1e-9F);
    }

    @Test
    public void testAngleWrapAround() {
        float high = SpinPhysics.advanceAngleDeg(359.0F, (float) Math.toRadians(5.0));
        assertEquals(4.0F, high, 1e-3F);

        float low = SpinPhysics.advanceAngleDeg(1.0F, (float) Math.toRadians(-5.0));
        assertEquals(356.0F, low, 1e-3F);
    }
}
