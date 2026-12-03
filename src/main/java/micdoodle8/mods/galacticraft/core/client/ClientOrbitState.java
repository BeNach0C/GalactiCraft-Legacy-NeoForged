/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.client;

import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

/**
 * Client-side cache of Overworld Orbit station spin and accessible station list.
 */
public final class ClientOrbitState {
    public record StationSummary(int id, String name, String ownerName) {
        public static final StreamCodec<ByteBuf, StationSummary> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, StationSummary::id,
                ByteBufCodecs.STRING_UTF8, StationSummary::name,
                ByteBufCodecs.STRING_UTF8, StationSummary::ownerName,
                StationSummary::new);
    }

    public static float spinAngle = 0.0F;
    public static float angularVelocity = 0.0F;
    public static String stationName = "";
    public static final List<StationSummary> STATIONS = new ArrayList<>();

    private ClientOrbitState() {
    }
}
