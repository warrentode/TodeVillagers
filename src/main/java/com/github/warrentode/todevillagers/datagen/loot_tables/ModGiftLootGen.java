package com.github.warrentode.todevillagers.datagen.loot_tables;

import com.github.warrentode.todevillagers.utils.ModTags;
import com.github.warrentode.todevillagers.villagers.ModGiftLootTables;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.data.loot.packs.VanillaGiftLoot;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockItemTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.TagEntry;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.neoforged.neoforge.common.Tags;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;


public class ModGiftLootGen extends VanillaGiftLoot {
    private final LootTableSubProvider.Context output;

    public ModGiftLootGen(LootTableSubProvider.Context output) {
        super(output);
        this.output = output;
    }

    @Contract(value = "_ -> new", pure = true)
    public static @NotNull HolderSet<Item> getItemHolderSet(TagKey<Item> tag) {
        //noinspection deprecation
        return HolderSet.emptyNamed(BuiltInRegistries.ITEM, tag);
    }

    @Override
    public void run() {
        super.run();

        this.output.accept(ResourceKey.create(Registries.LOOT_TABLE, ModGiftLootTables.BAKER_GIFT),
                LootTable.lootTable()
                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(ContextIntProviders.exactly(1))
                                        .add(TagEntry.expandTag(getItemHolderSet(ModTags.Items.COOKIES)))
                                        .add(TagEntry.expandTag(getItemHolderSet(ModTags.Items.CAKES)))
                                        .add(TagEntry.expandTag(getItemHolderSet(ModTags.Items.PIES)))
                        )
        );
        this.output.accept(ResourceKey.create(Registries.LOOT_TABLE, ModGiftLootTables.RETIRED_TRADER_GIFT),
                LootTable.lootTable()
                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(ContextIntProviders.exactly(1))
                                        .add(TagEntry.expandTag(getItemHolderSet(BlockItemTags.FLOWERS.item())))
                                        .add(TagEntry.expandTag(getItemHolderSet(ItemTags.CANDLES)))
                                        .add(TagEntry.expandTag(getItemHolderSet(ItemTags.COALS)))
                        )
        );
        this.output.accept(ResourceKey.create(Registries.LOOT_TABLE, ModGiftLootTables.GLASSBLOWER_GIFT),
                LootTable.lootTable()
                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(ContextIntProviders.exactly(1))
                                        .add(TagEntry.expandTag(getItemHolderSet(ModTags.Items.GLASS_BLOCKS)))
                                        .add(TagEntry.expandTag(getItemHolderSet(BlockItemTags.SMELTS_TO_GLASS.item())))
                        )
        );
        this.output.accept(ResourceKey.create(Registries.LOOT_TABLE, ModGiftLootTables.DISC_JOCKEY_GIFT),
                LootTable.lootTable()
                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(ContextIntProviders.exactly(1))
                                        .add(LootItem.lootTableItem(Items.AMETHYST_SHARD).setWeight(50))
                                        .add(TagEntry.expandTag(getItemHolderSet(Tags.Items.MUSIC_DISCS)).setWeight(1))
                        )
        );
        this.output.accept(ResourceKey.create(Registries.LOOT_TABLE, ModGiftLootTables.POTTER_GIFT),
                LootTable.lootTable()
                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(ContextIntProviders.exactly(1))
                                        .add(LootItem.lootTableItem(Items.CLAY_BALL))
                        )
        );
    }
}