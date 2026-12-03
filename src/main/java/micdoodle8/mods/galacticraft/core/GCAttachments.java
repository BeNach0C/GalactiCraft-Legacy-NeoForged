/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import micdoodle8.mods.galacticraft.core.attachments.GCPlayerGear;

public final class GCAttachments {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENTS =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, Constants.MOD_ID_CORE);

    public static final DeferredHolder<AttachmentType<?>, AttachmentType<GCPlayerGear>> PLAYER_GEAR =
            ATTACHMENTS.register("player_gear", () -> AttachmentType.serializable(GCPlayerGear::new)
                    .copyOnDeath()
                    .build());

    private GCAttachments() {
    }

    public static void register(IEventBus modEventBus) {
        ATTACHMENTS.register(modEventBus);
    }
}
