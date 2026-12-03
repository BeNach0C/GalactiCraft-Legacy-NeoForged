/*
 * MIT License
 *
 * Copyright (c) 2024 Galacticraft Legacy
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */

package micdoodle8.mods.galacticraft.core.celestial;

import micdoodle8.mods.galacticraft.core.Constants;
import net.minecraft.resources.ResourceLocation;
import java.util.*;

public record SchematicRegistry(ResourceLocation id, String displayName, int tier, boolean unlockedByDefault) {
    private static final LinkedHashMap<ResourceLocation, SchematicRegistry> ENTRIES = new LinkedHashMap<>();

    static {
        ENTRIES.put(Constants.rl("rocket_t1"), new SchematicRegistry(Constants.rl("rocket_t1"), "Tier 1 Rocket", 1, true));
        ENTRIES.put(Constants.rl("moon_buggy"), new SchematicRegistry(Constants.rl("moon_buggy"), "Moon Buggy", 1, false));
        ENTRIES.put(Constants.rl("rocket_t2"), new SchematicRegistry(Constants.rl("rocket_t2"), "Tier 2 Rocket", 2, false));
    }

    public static SchematicRegistry register(SchematicRegistry entry) {
        ENTRIES.put(entry.id(), entry);
        return entry;
    }

    public static Optional<SchematicRegistry> get(ResourceLocation id) {
        return Optional.ofNullable(ENTRIES.get(id));
    }

    public static Collection<SchematicRegistry> all() {
        return Collections.unmodifiableCollection(ENTRIES.values());
    }

    public static List<SchematicRegistry> getByTier(int tier) {
        List<SchematicRegistry> result = new ArrayList<>();
        for (SchematicRegistry entry : ENTRIES.values()) {
            if (entry.tier() == tier) {
                result.add(entry);
            }
        }
        return result;
    }
}