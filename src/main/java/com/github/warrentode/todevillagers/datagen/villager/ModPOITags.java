package com.github.warrentode.todevillagers.datagen.villager;

import com.github.warrentode.todevillagers.villagers.ModVillagers;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.PoiTypeTagsProvider;
import net.minecraft.tags.PoiTypeTags;
import net.minecraft.tags.TagEntry;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

import static com.github.warrentode.todevillagers.TodeVillagers.MODID;

public class ModPOITags extends PoiTypeTagsProvider {
    public ModPOITags(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, MODID);
    }

    @Override
    protected void addTags(@NotNull HolderLookup.Provider registries) {
        //noinspection OptionalGetWithoutIsPresent
        getOrCreateRawBuilder(PoiTypeTags.ACQUIRABLE_JOB_SITE)
                .add(TagEntry.element(ModVillagers.DJ_POI.unwrapKey().get().identifier()))
                .add(TagEntry.element(ModVillagers.GLASSBLOWING_POI.unwrapKey().get().identifier()))
                .add(TagEntry.element(ModVillagers.TRADER_POI.unwrapKey().get().identifier()))
                .add(TagEntry.element(ModVillagers.POTTER_POI.unwrapKey().get().identifier()))
                .add(TagEntry.element(ModVillagers.BAKER_POI.unwrapKey().get().identifier()));
    }
}