/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.dimension;

/**
 * Pure orbital spin math shared between SpinThruster blocks, SpaceStationData, and unit tests.
 */
public final class SpinPhysics {
    public static final float MAX_RAD_PER_TICK = 0.05F;
    public static final float TORQUE_PER_THRUSTER = 0.0005F;
    public static final float DAMPING = 0.995F;
    public static final int STATION_SPACING = 1024;
    public static final int STATION_Y = 64;

    private SpinPhysics() {
    }

    public static int stationCenterX(int stationId) {
        return stationId * STATION_SPACING;
    }

    public static float computeTargetVelocity(int thrustersPlus, int thrustersMinus) {
        float net = (thrustersPlus - thrustersMinus) * 0.005F;
        return Math.max(-MAX_RAD_PER_TICK, Math.min(MAX_RAD_PER_TICK, net));
    }

    public static float stepAngularVelocity(float current, float target) {
        if (Math.abs(target) > 1e-6F) {
            float diff = target - current;
            if (Math.abs(diff) <= TORQUE_PER_THRUSTER) {
                return target;
            }
            return current + Math.copySign(TORQUE_PER_THRUSTER, diff);
        }
        float damped = current * DAMPING;
        return Math.abs(damped) < 1e-5F ? 0.0F : damped;
    }

    public static float advanceAngleDeg(float currentDeg, float angularVelRadPerTick) {
        float deg = (currentDeg + (float) Math.toDegrees(angularVelRadPerTick)) % 360.0F;
        return deg < 0.0F ? deg + 360.0F : deg;
    }

    /**
     * Returns +1 for counter-clockwise torque, -1 for clockwise torque, 0 if aligned radially with center.
     */
    public static int computeTorqueSign(int dx, int dz, int thrustDx, int thrustDz) {
        int cross = dx * thrustDz - dz * thrustDx;
        return Integer.compare(cross, 0);
    }
}
