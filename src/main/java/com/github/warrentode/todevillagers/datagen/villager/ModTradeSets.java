package com.github.warrentode.todevillagers.datagen.villager;

import com.github.warrentode.todevillagers.utils.ModTags;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.trading.TradeSet;
import net.minecraft.world.item.trading.VillagerTrade;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

import static com.github.warrentode.todevillagers.TodeVillagers.MODID;

public class ModTradeSets {
    public static final ResourceKey<TradeSet> DISC_JOCKEY_LEVEL_1 = create("disc_jockey/level_1");
    public static final ResourceKey<TradeSet> DISC_JOCKEY_LEVEL_2 = create("disc_jockey/level_2");
    public static final ResourceKey<TradeSet> DISC_JOCKEY_LEVEL_3 = create("disc_jockey/level_3");
    public static final ResourceKey<TradeSet> DISC_JOCKEY_LEVEL_4 = create("disc_jockey/level_4");
    public static final ResourceKey<TradeSet> DISC_JOCKEY_LEVEL_5 = create("disc_jockey/level_5");

    public static final ResourceKey<TradeSet> GLASSBLOWER_LEVEL_1 = create("glassblower/level_1");
    public static final ResourceKey<TradeSet> GLASSBLOWER_LEVEL_2 = create("glassblower/level_2");
    public static final ResourceKey<TradeSet> GLASSBLOWER_LEVEL_3 = create("glassblower/level_3");
    public static final ResourceKey<TradeSet> GLASSBLOWER_LEVEL_4 = create("glassblower/level_4");
    public static final ResourceKey<TradeSet> GLASSBLOWER_LEVEL_5 = create("glassblower/level_5");

    public static final ResourceKey<TradeSet> RETIRED_TRADER_LEVEL_1 = create("retired_trader/level_1");
    public static final ResourceKey<TradeSet> RETIRED_TRADER_LEVEL_2 = create("retired_trader/level_2");
    public static final ResourceKey<TradeSet> RETIRED_TRADER_LEVEL_3 = create("retired_trader/level_3");
    public static final ResourceKey<TradeSet> RETIRED_TRADER_LEVEL_4 = create("retired_trader/level_4");
    public static final ResourceKey<TradeSet> RETIRED_TRADER_LEVEL_5 = create("retired_trader/level_5");

    public static final ResourceKey<TradeSet> POTTER_LEVEL_1 = create("potter/level_1");
    public static final ResourceKey<TradeSet> POTTER_LEVEL_2 = create("potter/level_2");
    public static final ResourceKey<TradeSet> POTTER_LEVEL_3 = create("potter/level_3");
    public static final ResourceKey<TradeSet> POTTER_LEVEL_4 = create("potter/level_4");
    public static final ResourceKey<TradeSet> POTTER_LEVEL_5 = create("potter/level_5");

    public static final ResourceKey<TradeSet> BAKER_LEVEL_1 = create("baker/level_1");
    public static final ResourceKey<TradeSet> BAKER_LEVEL_2 = create("baker/level_2");
    public static final ResourceKey<TradeSet> BAKER_LEVEL_3 = create("baker/level_3");
    public static final ResourceKey<TradeSet> BAKER_LEVEL_4 = create("baker/level_4");
    public static final ResourceKey<TradeSet> BAKER_LEVEL_5 = create("baker/level_5");

    public static void bootstrap(BootstrapContext<TradeSet> context) {
        register(context, DISC_JOCKEY_LEVEL_1, ModTags.Trades.DISC_JOCKEY_LEVEL_1);
        register(context, DISC_JOCKEY_LEVEL_2, ModTags.Trades.DISC_JOCKEY_LEVEL_2);
        register(context, DISC_JOCKEY_LEVEL_3, ModTags.Trades.DISC_JOCKEY_LEVEL_3);
        register(context, DISC_JOCKEY_LEVEL_4, ModTags.Trades.DISC_JOCKEY_LEVEL_4);
        register(context, DISC_JOCKEY_LEVEL_5, ModTags.Trades.DISC_JOCKEY_LEVEL_5);

        register(context, GLASSBLOWER_LEVEL_1, ModTags.Trades.GLASSBLOWER_LEVEL_1);
        register(context, GLASSBLOWER_LEVEL_2, ModTags.Trades.GLASSBLOWER_LEVEL_2);
        register(context, GLASSBLOWER_LEVEL_3, ModTags.Trades.GLASSBLOWER_LEVEL_3);
        register(context, GLASSBLOWER_LEVEL_4, ModTags.Trades.GLASSBLOWER_LEVEL_4);
        register(context, GLASSBLOWER_LEVEL_5, ModTags.Trades.GLASSBLOWER_LEVEL_5);

        register(context, RETIRED_TRADER_LEVEL_1, ModTags.Trades.RETIRED_TRADER_LEVEL_1);
        register(context, RETIRED_TRADER_LEVEL_2, ModTags.Trades.RETIRED_TRADER_LEVEL_2);
        register(context, RETIRED_TRADER_LEVEL_3, ModTags.Trades.RETIRED_TRADER_LEVEL_3);
        register(context, RETIRED_TRADER_LEVEL_4, ModTags.Trades.RETIRED_TRADER_LEVEL_4);
        register(context, RETIRED_TRADER_LEVEL_5, ModTags.Trades.RETIRED_TRADER_LEVEL_5);

        register(context, POTTER_LEVEL_1, ModTags.Trades.POTTER_LEVEL_1);
        register(context, POTTER_LEVEL_2, ModTags.Trades.POTTER_LEVEL_2);
        register(context, POTTER_LEVEL_3, ModTags.Trades.POTTER_LEVEL_3);
        register(context, POTTER_LEVEL_4, ModTags.Trades.POTTER_LEVEL_4);
        register(context, POTTER_LEVEL_5, ModTags.Trades.POTTER_LEVEL_5);

        register(context, BAKER_LEVEL_1, ModTags.Trades.BAKER_LEVEL_1);
        register(context, BAKER_LEVEL_2, ModTags.Trades.BAKER_LEVEL_2);
        register(context, BAKER_LEVEL_3, ModTags.Trades.BAKER_LEVEL_3);
        register(context, BAKER_LEVEL_4, ModTags.Trades.BAKER_LEVEL_4);
        register(context, BAKER_LEVEL_5, ModTags.Trades.BAKER_LEVEL_5);
    }

    private static @NotNull ResourceKey<TradeSet> create(final String id) {
        return ResourceKey.create(Registries.TRADE_SET, Identifier.fromNamespaceAndPath(MODID, id));
    }

    public static void register(final BootstrapContext<TradeSet> context, final ResourceKey<TradeSet> resourceKey, final TagKey<VillagerTrade> tradeTag) {
        register(context, resourceKey, tradeTag, ContextIntProviders.exactly(2));
    }

    public static void register(final @NotNull BootstrapContext<TradeSet> context, final ResourceKey<TradeSet> resourceKey, final TagKey<VillagerTrade> tradeTag, final Holder<ContextIntProvider> numberProvider) {
        context.register(resourceKey, new TradeSet(context.lookup(Registries.VILLAGER_TRADE).getOrThrow(tradeTag), numberProvider, false, Optional.of(resourceKey.identifier().withPrefix("trade_set/"))));
    }
}