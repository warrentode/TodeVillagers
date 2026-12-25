package com.github.warrentode.todevillagers.datagen.sound;

import com.github.warrentode.todevillagers.sounds.ModSounds;
import net.minecraft.core.Holder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Util;
import net.minecraft.world.item.JukeboxSong;
import org.jetbrains.annotations.NotNull;

public class ModJukeboxSongGen {
    public static void bootstrap(BootstrapContext<JukeboxSong> context) {
        register(context, ModSounds.CHAKRA_DREAM_KEY, ((Holder.Reference<SoundEvent>) ModSounds.CHAKRA_DREAM.getDelegate()), 162, 15);

    }

    /**
     * @noinspection SameParameterValue
     */
    private static void register(@NotNull BootstrapContext<JukeboxSong> context, ResourceKey<JukeboxSong> key, Holder.Reference<SoundEvent> soundEvent, int lengthInSeconds, int comparatorOutput) {
        context.register(key, new JukeboxSong(soundEvent,
                Component.translatable(Util.makeDescriptionId("jukebox_song", key.identifier())), lengthInSeconds, comparatorOutput));
    }
}