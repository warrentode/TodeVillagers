package com.github.warrentode.todevillagers.datagen.villager;

import com.github.warrentode.todevillagers.villagers.ModGiftLootTables;
import com.github.warrentode.todevillagers.villagers.ModVillagers;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;
import net.neoforged.neoforge.registries.datamaps.builtin.RaidHeroGift;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class ModGiftDataMapProvider extends DataMapProvider {
    public ModGiftDataMapProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    protected void gather(@NotNull HolderLookup.Provider provider) {
        builder(NeoForgeDataMaps.RAID_HERO_GIFTS)
                .add(ModVillagers.RETIRED_TRADER.key(), new RaidHeroGift(getGiftLootTable(ModGiftLootTables.RETIRED_TRADER_GIFT)), false)
                .add(ModVillagers.GLASSBLOWER.key(), new RaidHeroGift(getGiftLootTable(ModGiftLootTables.GLASSBLOWER_GIFT)), false)
                .add(ModVillagers.DISC_JOCKEY.key(), new RaidHeroGift(getGiftLootTable(ModGiftLootTables.DISC_JOCKEY_GIFT)), false)
                .add(ModVillagers.POTTER.key(), new RaidHeroGift(getGiftLootTable(ModGiftLootTables.POTTER_GIFT)), false)
                .add(ModVillagers.BAKER.key(), new RaidHeroGift(getGiftLootTable(ModGiftLootTables.BAKER_GIFT)), false);
    }

    private static @NotNull ResourceKey<LootTable> getGiftLootTable(@NotNull Identifier name) {
        return ResourceKey.create(Registries.LOOT_TABLE,
                Identifier.fromNamespaceAndPath(name.getNamespace(), "gameplay/hero_of_the_village/" + name.getPath()));
    }
}