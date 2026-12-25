package com.github.warrentode.todevillagers.sounds;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.JukeboxSong;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

import static com.github.warrentode.todevillagers.TodeVillagers.MODID;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS =
            DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, MODID);

    public static final DeferredHolder<SoundEvent, @NotNull SoundEvent> CHAKRA_DREAM = registerJukeboxSong("chakra_dream");
    public static final ResourceKey<JukeboxSong> CHAKRA_DREAM_KEY = createSong("chakra_dream");

    public static final Supplier<SoundEvent> VILLAGER_WORK_DISC_JOCKEY = SOUNDS.register("work_dj",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(MODID, "work_dj")));
    public static final Supplier<SoundEvent> VILLAGER_WORK_GLASSBLOWER = SOUNDS.register("work_glassblower",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(MODID, "work_glassblower")));
    public static final Supplier<SoundEvent> VILLAGER_WORK_RETIRED_TRADER = SOUNDS.register("work_retired_trader",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(MODID, "work_retired_trader")));
    public static final Supplier<SoundEvent> VILLAGER_WORK_POTTER = SOUNDS.register("work_potter",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(MODID, "work_potter")));
    public static final Supplier<SoundEvent> VILLAGER_WORK_BAKER = SOUNDS.register("work_baker",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(MODID, "work_baker")));

    /**
     * @noinspection SameParameterValue
     */
    private static @NotNull ResourceKey<JukeboxSong> createSong(String name) {
        return ResourceKey.create(Registries.JUKEBOX_SONG, Identifier.fromNamespaceAndPath(MODID, name));
    }

    /**
     * @noinspection SameParameterValue
     */
    private static @NotNull DeferredHolder<SoundEvent, @NotNull SoundEvent> registerJukeboxSong(String name) {
        return SOUNDS.register(name, () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(MODID, name)));
    }

    public static void register(IEventBus eventBus) {
        SOUNDS.register(eventBus);
    }
}