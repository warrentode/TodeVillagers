package com.github.warrentode.todevillagers.datagen.sound;

import com.github.warrentode.todevillagers.sounds.ModSounds;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.neoforged.neoforge.common.data.SoundDefinitionsProvider;

import static com.github.warrentode.todevillagers.TodeVillagers.MODID;

public class ModSoundsGen extends SoundDefinitionsProvider {
    public ModSoundsGen(PackOutput output) {
        super(output, MODID);
    }

    @Override
    public void registerSounds() {
        add(ModSounds.VILLAGER_WORK_DISC_JOCKEY.get(),
                definition().subtitle("subtitles.todevillagers.work_dj")
                        .with(sound(SoundEvents.NOTE_BLOCK_BANJO.getRegisteredName()))
                        .with(sound(SoundEvents.NOTE_BLOCK_BASEDRUM.getRegisteredName()))
                        .with(sound(SoundEvents.NOTE_BLOCK_BASS.getRegisteredName()))
                        .with(sound(SoundEvents.NOTE_BLOCK_BELL.getRegisteredName()))
                        .with(sound(SoundEvents.NOTE_BLOCK_BIT.getRegisteredName()))
                        .with(sound(SoundEvents.NOTE_BLOCK_CHIME.getRegisteredName()))
                        .with(sound(SoundEvents.NOTE_BLOCK_COW_BELL.getRegisteredName()))
                        .with(sound(SoundEvents.NOTE_BLOCK_DIDGERIDOO.getRegisteredName()))
                        .with(sound(SoundEvents.NOTE_BLOCK_FLUTE.getRegisteredName()))
                        .with(sound(SoundEvents.NOTE_BLOCK_GUITAR.getRegisteredName()))
                        .with(sound(SoundEvents.NOTE_BLOCK_HARP.getRegisteredName()))
                        .with(sound(SoundEvents.NOTE_BLOCK_HAT.getRegisteredName()))
                        .with(sound(SoundEvents.NOTE_BLOCK_IRON_XYLOPHONE.getRegisteredName()))
                        .with(sound(SoundEvents.NOTE_BLOCK_PLING.getRegisteredName()))
                        .with(sound(SoundEvents.NOTE_BLOCK_SNARE.getRegisteredName()))
                        .with(sound(SoundEvents.NOTE_BLOCK_TRUMPET.getRegisteredName()))
                        .with(sound(SoundEvents.NOTE_BLOCK_TRUMPET_EXPOSED.getRegisteredName()))
                        .with(sound(SoundEvents.NOTE_BLOCK_TRUMPET_OXIDIZED.getRegisteredName()))
                        .with(sound(SoundEvents.NOTE_BLOCK_TRUMPET_WEATHERED.getRegisteredName()))
                        .with(sound(SoundEvents.NOTE_BLOCK_XYLOPHONE.getRegisteredName()))
                        .with(sound(Identifier.fromNamespaceAndPath(MODID, "work_dj"))));
        add(ModSounds.VILLAGER_WORK_GLASSBLOWER.get(),
                definition().subtitle("subtitles.todevillagers.work_glassblower")
                        .with(sound(SoundEvents.BLASTFURNACE_FIRE_CRACKLE.location())));
        add(ModSounds.VILLAGER_WORK_RETIRED_TRADER.get(),
                definition().subtitle("subtitles.todevillagers.work_retired_trader")
                        .with(sound(Identifier.fromNamespaceAndPath(MODID, "work_retired_trader"))));
        add(ModSounds.VILLAGER_WORK_POTTER.get(),
                definition().subtitle("subtitles.todevillagers.work_potter")
                        .with(sound(SoundEvents.GRAVEL_BREAK.location())));
        add(ModSounds.VILLAGER_WORK_BAKER.get(),
                definition().subtitle("subtitles.todevillagers.work_baker")
                        .with(sound(SoundEvents.WOOL_BREAK.location())));

        add(ModSounds.CHAKRA_DREAM.get(), definition().subtitle("sounds.todevillagers.chakra_dream")
                .with(sound(Identifier.fromNamespaceAndPath(MODID, "chakra_dream")).stream()));
    }
}