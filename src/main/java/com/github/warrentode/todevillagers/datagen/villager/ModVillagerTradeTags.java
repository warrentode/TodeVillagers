package com.github.warrentode.todevillagers.datagen.villager;

import com.github.warrentode.todevillagers.utils.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.VillagerTradesTagsProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagEntry;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.VillagerTradeTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.trading.VillagerTrade;
import org.jetbrains.annotations.NotNull;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class ModVillagerTradeTags extends VillagerTradesTagsProvider {
    public ModVillagerTradeTags(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        //noinspection deprecation
        super(output, lookupProvider);
    }

    @SafeVarargs
    private void addSellTrades(TagKey<VillagerTrade> tag, String profession, int level, List<Item> @NotNull ... itemLists) {
        Set<Identifier> addedTrades = new HashSet<>();

        for (List<Item> items : itemLists) {
            items.forEach(item -> {
                Identifier itemID = BuiltInRegistries.ITEM.getResourceKey(item).orElseThrow().identifier();

                Identifier tradeID = ModVillagerTrades.getTradeKey(
                        profession,
                        level,
                        "sell_" + itemID.getPath()
                ).identifier();

                if (addedTrades.add(tradeID)) {
                    getOrCreateRawBuilder(tag).add(TagEntry.element(tradeID));
                }
            });
        }
    }

    /**
     * @noinspection SameParameterValue
     */
    @SafeVarargs
    private void addBuyTrades(TagKey<VillagerTrade> tag, String profession, int level, List<Item> @NotNull ... itemLists) {
        Set<Identifier> addedTrades = new HashSet<>();

        for (List<Item> items : itemLists) {
            items.forEach(item -> {
                Identifier itemID = BuiltInRegistries.ITEM.getResourceKey(item).orElseThrow().identifier();

                Identifier tradeID = ModVillagerTrades.getTradeKey(
                        profession,
                        level,
                        "buy_" + itemID.getPath()
                ).identifier();

                if (addedTrades.add(tradeID)) {
                    getOrCreateRawBuilder(tag).add(TagEntry.element(tradeID));
                }
            });
        }
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider registries) {
        getOrCreateRawBuilder(ModTags.Trades.RETIRED_TRADER_LEVEL_1)
                .add(TagEntry.tag(VillagerTradeTags.WANDERING_TRADER_BUYING.location()));
        getOrCreateRawBuilder(ModTags.Trades.RETIRED_TRADER_LEVEL_2)
                .add(TagEntry.tag(VillagerTradeTags.WANDERING_TRADER_COMMON.location()));
        getOrCreateRawBuilder(ModTags.Trades.RETIRED_TRADER_LEVEL_3)
                .add(TagEntry.tag(VillagerTradeTags.WANDERING_TRADER_COMMON.location()));
        getOrCreateRawBuilder(ModTags.Trades.RETIRED_TRADER_LEVEL_4)
                .add(TagEntry.tag(VillagerTradeTags.WANDERING_TRADER_COMMON.location()));
        getOrCreateRawBuilder(ModTags.Trades.RETIRED_TRADER_LEVEL_5)
                .add(TagEntry.tag(VillagerTradeTags.WANDERING_TRADER_UNCOMMON.location()));

        getOrCreateRawBuilder(ModTags.Trades.DISC_JOCKEY_LEVEL_1)
                .add(TagEntry.element(ModVillagerTrades.DISC_JOCKEY_1_BUY_DISC_FRAGMENT.identifier()))
                .add(TagEntry.element(ModVillagerTrades.DISC_JOCKEY_1_BUY_REDSTONE_DUST.identifier()))
                .add(TagEntry.element(ModVillagerTrades.DISC_JOCKEY_1_SELL_AMETHYST_SHARD.identifier()));

        getOrCreateRawBuilder(ModTags.Trades.POTTER_LEVEL_1)
                .add(TagEntry.element(ModVillagerTrades.POTTER_1_BUY_CLAY_BALLS.identifier()))
                .add(TagEntry.element(ModVillagerTrades.POTTER_1_BUY_CLAY_BLOCK.identifier()))
                .add(TagEntry.element(ModVillagerTrades.POTTER_1_SELL_BRICKS.identifier()));
        getOrCreateRawBuilder(ModTags.Trades.POTTER_LEVEL_2)
                .add(TagEntry.element(ModVillagerTrades.POTTER_2_SELL_FLOWERPOT.identifier()))
                .add(TagEntry.element(ModVillagerTrades.POTTER_2_SELL_BRICK_BLOCK.identifier()));
        getOrCreateRawBuilder(ModTags.Trades.POTTER_LEVEL_3)
                .add(TagEntry.element(ModVillagerTrades.POTTER_3_SELL_TERRACOTTA.identifier()));

        getOrCreateRawBuilder(ModTags.Trades.BAKER_LEVEL_1)
                .add(TagEntry.element(ModVillagerTrades.BAKER_1_BUY_MILK_BUCKET.identifier()));
        getOrCreateRawBuilder(ModTags.Trades.BAKER_LEVEL_2)
                .add(TagEntry.element(ModVillagerTrades.BAKER_2_BUY_WHEAT.identifier()))
                .add(TagEntry.element(ModVillagerTrades.BAKER_2_BUY_SUGAR.identifier()))
                .add(TagEntry.element(ModVillagerTrades.BAKER_2_BUY_HONEY_BOTTLES.identifier()));
        getOrCreateRawBuilder(ModTags.Trades.BAKER_LEVEL_3)
                .add(TagEntry.element(ModVillagerTrades.BAKER_3_SELL_COOKIE.identifier()))
                .add(TagEntry.element(ModVillagerTrades.BAKER_3_SELL_BREAD.identifier()));
        getOrCreateRawBuilder(ModTags.Trades.BAKER_LEVEL_4)
                .add(TagEntry.element(ModVillagerTrades.BAKER_4_BUY_COCOA_BEANS.identifier()))
                .add(TagEntry.element(ModVillagerTrades.BAKER_4_BUY_PUMPKIN.identifier()));
        getOrCreateRawBuilder(ModTags.Trades.BAKER_LEVEL_5)
                .add(TagEntry.element(ModVillagerTrades.BAKER_5_SELL_CAKE.identifier()))
                .add(TagEntry.element(ModVillagerTrades.BAKER_5_SELL_PUMPKIN_PIE.identifier()));

        getOrCreateRawBuilder(ModTags.Trades.GLASSBLOWER_LEVEL_1)
                .add(TagEntry.element(ModVillagerTrades.GLASSBLOWER_1_BUY_CRUSHED_GLASS.identifier()))
                .add(TagEntry.element(ModVillagerTrades.GLASSBLOWER_1_BUY_SAND.identifier()))
                .add(TagEntry.element(ModVillagerTrades.GLASSBLOWER_1_BUY_COAL.identifier()));
        getOrCreateRawBuilder(ModTags.Trades.GLASSBLOWER_LEVEL_3)
                .add(TagEntry.element(ModVillagerTrades.GLASSBLOWER_3_SELL_GLASS_BOTTLE.identifier()));

        //region baker dynamic trades
        addBuyTrades(ModTags.Trades.BAKER_LEVEL_1, "baker", 1,
                ModVillagerTrades.EGG_LIST);
        //endregion

        //region potter dynamic trades
        addBuyTrades(ModTags.Trades.POTTER_LEVEL_2, "potter", 2,
                ModVillagerTrades.SHERDS_LIST);
        ModVillagerTrades.SHERDS_LIST.forEach(sherd -> {
            Identifier sherdID = BuiltInRegistries.ITEM.getResourceKey(sherd).orElseThrow().identifier();

            getOrCreateRawBuilder(ModTags.Trades.POTTER_LEVEL_3)
                    .add(TagEntry.element(ModVillagerTrades.getTradeKey(
                            "potter", 3, "sell_decorated_pot_" + sherdID.getPath()
                    ).identifier()));
        });
        addSellTrades(ModTags.Trades.POTTER_LEVEL_4, "potter", 4,
                ModVillagerTrades.DYED_TERRACOTTA_LIST);
        addSellTrades(ModTags.Trades.POTTER_LEVEL_5, "potter", 5,
                ModVillagerTrades.GLAZED_TERRACOTTA_LIST);
        //endregion

        //region glassblower dynamic trades
        addSellTrades(ModTags.Trades.GLASSBLOWER_LEVEL_2, "glassblower", 2,
                ModVillagerTrades.GLASS_BLOCK_LIST,
                ModVillagerTrades.GLASS_PANE_LIST);

        getOrCreateRawBuilder(ModTags.Trades.GLASSBLOWER_LEVEL_3)
                .add(TagEntry.element(ModVillagerTrades.GLASSBLOWER_3_SELL_GLASS_BOTTLE.identifier()));

        addSellTrades(ModTags.Trades.GLASSBLOWER_LEVEL_3, "glassblower", 3,
                ModVillagerTrades.GLASSBLOWING_TOOL_LIST);

        addSellTrades(ModTags.Trades.GLASSBLOWER_LEVEL_4, "glassblower", 4,
                ModVillagerTrades.GLASS_BLOCK_LIST,
                ModVillagerTrades.GLASS_PANE_LIST);

        addSellTrades(ModTags.Trades.GLASSBLOWER_LEVEL_5, "glassblower", 5,
                ModVillagerTrades.GLASS_BLOCK_LIST,
                ModVillagerTrades.GLASS_PANE_LIST);
        //endregion

        //region disc_jockey dynamic trades
        addSellTrades(ModTags.Trades.DISC_JOCKEY_LEVEL_2, "disc_jockey", 2,
                ModVillagerTrades.UNCOMMON_MUSIC_DISC_LIST,
                ModVillagerTrades.RARE_MUSIC_DISC_LIST);

        addSellTrades(ModTags.Trades.DISC_JOCKEY_LEVEL_3, "disc_jockey", 3,
                ModVillagerTrades.UNCOMMON_MUSIC_DISC_LIST,
                ModVillagerTrades.RARE_MUSIC_DISC_LIST);

        addSellTrades(ModTags.Trades.DISC_JOCKEY_LEVEL_4, "disc_jockey", 4,
                ModVillagerTrades.UNCOMMON_MUSIC_DISC_LIST,
                ModVillagerTrades.RARE_MUSIC_DISC_LIST);

        addSellTrades(ModTags.Trades.DISC_JOCKEY_LEVEL_5, "disc_jockey", 5,
                ModVillagerTrades.UNCOMMON_MUSIC_DISC_LIST,
                ModVillagerTrades.RARE_MUSIC_DISC_LIST);
        //endregion

    }
}