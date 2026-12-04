/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core;

import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Sound events matching {@code assets/galacticraftcore/sounds.json}.
 */
public final class GCSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(Registries.SOUND_EVENT, Constants.MOD_ID_CORE);

    public static final DeferredHolder<SoundEvent, SoundEvent> MUSIC_SPACE = register("galacticraft.music_space");

    public static final DeferredHolder<SoundEvent, SoundEvent> UNLOCK_CHEST = register("player.unlockchest");
    public static final DeferredHolder<SoundEvent, SoundEvent> PARACHUTE = register("player.parachute");
    public static final DeferredHolder<SoundEvent, SoundEvent> OPEN_AIRLOCK = register("player.openairlock");
    public static final DeferredHolder<SoundEvent, SoundEvent> CLOSE_AIRLOCK = register("player.closeairlock");

    public static final DeferredHolder<SoundEvent, SoundEvent> SLIME_DEATH = register("entity.slime_death");
    public static final DeferredHolder<SoundEvent, SoundEvent> ENTITY_OOH = register("entity.ooh");
    public static final DeferredHolder<SoundEvent, SoundEvent> ENTITY_OUCH = register("entity.ouch");
    public static final DeferredHolder<SoundEvent, SoundEvent> BOSS_LAUGH = register("entity.bosslaugh");
    public static final DeferredHolder<SoundEvent, SoundEvent> BOSS_DEATH = register("entity.bossdeath");
    public static final DeferredHolder<SoundEvent, SoundEvent> ASTROMINER = register("entity.astrominer");

    public static final DeferredHolder<SoundEvent, SoundEvent> SINGLE_DRIP = register("ambience.singledrip");
    public static final DeferredHolder<SoundEvent, SoundEvent> SCARY_SCAPE = register("ambience.scaryscape");

    public static final DeferredHolder<SoundEvent, SoundEvent> SHUTTLE = register("shuttle.shuttle");
    public static final DeferredHolder<SoundEvent, SoundEvent> DECONSTRUCTOR = register("block.deconstructor");
    public static final DeferredHolder<SoundEvent, SoundEvent> LASER_CHARGE = register("laser.charge");
    public static final DeferredHolder<SoundEvent, SoundEvent> LASER_SHOOT = register("laser.shoot");

    private GCSounds() {
    }

    private static DeferredHolder<SoundEvent, SoundEvent> register(String path) {
        return SOUND_EVENTS.register(path, () -> SoundEvent.createVariableRangeEvent(Constants.rl(path)));
    }

    public static void register(IEventBus modEventBus) {
        SOUND_EVENTS.register(modEventBus);
    }
}
