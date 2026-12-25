package com.github.warrentode.todevillagers.datagen;

import com.github.warrentode.todevillagers.datagen.loot_tables.BlockLootTablesGen;
import com.github.warrentode.todevillagers.datagen.loot_tables.ModGiftLootGen;
import com.github.warrentode.todevillagers.datagen.models.ModModelGen;
import com.github.warrentode.todevillagers.datagen.recipes.CeramicRecipesGen;
import com.github.warrentode.todevillagers.datagen.recipes.CraftingRecipesGen;
import com.github.warrentode.todevillagers.datagen.recipes.GlassblowingRecipesGen;
import com.github.warrentode.todevillagers.datagen.recipes.StonecutterRecipesGen;
import com.github.warrentode.todevillagers.datagen.sound.ModJukeboxSongGen;
import com.github.warrentode.todevillagers.datagen.sound.ModSoundsGen;
import com.github.warrentode.todevillagers.datagen.tags.ItemTagsGen;
import com.github.warrentode.todevillagers.datagen.villager.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Set;

import static com.github.warrentode.todevillagers.TodeVillagers.MODID;

@EventBusSubscriber(modid = MODID)
public class ModDataGenerators {
    @SubscribeEvent
    public static void gatherDataRegistryEntries(@NotNull GatherDataRegistryEntriesEvent event) {
        event.gatherFor(MODID, Identifier.DEFAULT_NAMESPACE)
                .add(Registries.JUKEBOX_SONG, ModJukeboxSongGen::bootstrap)
                .add(Registries.VILLAGER_TRADE, ModVillagerTrades::bootstrap)
                .add(Registries.TRADE_SET, ModTradeSets::bootstrap)

                .add(Registries.LOOT_TABLE, new LootTableProvider(Set.of(), List.of(
                        new LootTableProvider.SubProviderEntry(ModGiftLootGen::new, LootContextParamSets.GIFT),
                        new LootTableProvider.SubProviderEntry(BlockLootTablesGen::new, LootContextParamSets.BLOCK))
                ))
                .recipe(GlassblowingRecipesGen::new)
                .recipe(CeramicRecipesGen::new)
                .recipe(CraftingRecipesGen::new)
                .recipe(StonecutterRecipesGen::new);
    }

    @SubscribeEvent
    public static void gatherData(@NotNull GatherDataEvent.Client event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        var lookupProvider = event.getReloadableLookupProvider();

        generator.addProvider(true, new ItemTagsGen(packOutput, lookupProvider));

        generator.addProvider(true, new ModModelGen(packOutput, MODID));

        generator.addProvider(true, new ModSoundsGen(packOutput));

        generator.addProvider(true, new LanguageFileGen(packOutput, MODID, "en_us"));

        generator.addProvider(true, new ModGiftDataMapProvider(packOutput, lookupProvider));
        generator.addProvider(true, new ModVillagerTradeTags(packOutput, lookupProvider));
        generator.addProvider(true, new ModPOITags(packOutput, lookupProvider));
    }
}