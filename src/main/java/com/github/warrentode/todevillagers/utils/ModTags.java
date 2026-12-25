package com.github.warrentode.todevillagers.utils;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.trading.VillagerTrade;
import org.jetbrains.annotations.NotNull;

import static com.github.warrentode.todevillagers.TodeVillagers.MODID;

public class ModTags {

    public static class Trades {
        public static final TagKey<VillagerTrade> DISC_JOCKEY_LEVEL_1 = createTradeTag("disc_jockey/level_1");
        public static final TagKey<VillagerTrade> DISC_JOCKEY_LEVEL_2 = createTradeTag("disc_jockey/level_2");
        public static final TagKey<VillagerTrade> DISC_JOCKEY_LEVEL_3 = createTradeTag("disc_jockey/level_3");
        public static final TagKey<VillagerTrade> DISC_JOCKEY_LEVEL_4 = createTradeTag("disc_jockey/level_4");
        public static final TagKey<VillagerTrade> DISC_JOCKEY_LEVEL_5 = createTradeTag("disc_jockey/level_5");

        public static final TagKey<VillagerTrade> GLASSBLOWER_LEVEL_1 = createTradeTag("glassblower/level_1");
        public static final TagKey<VillagerTrade> GLASSBLOWER_LEVEL_2 = createTradeTag("glassblower/level_2");
        public static final TagKey<VillagerTrade> GLASSBLOWER_LEVEL_3 = createTradeTag("glassblower/level_3");
        public static final TagKey<VillagerTrade> GLASSBLOWER_LEVEL_4 = createTradeTag("glassblower/level_4");
        public static final TagKey<VillagerTrade> GLASSBLOWER_LEVEL_5 = createTradeTag("glassblower/level_5");

        public static final TagKey<VillagerTrade> RETIRED_TRADER_LEVEL_1 = createTradeTag("retired_trader/level_1");
        public static final TagKey<VillagerTrade> RETIRED_TRADER_LEVEL_2 = createTradeTag("retired_trader/level_2");
        public static final TagKey<VillagerTrade> RETIRED_TRADER_LEVEL_3 = createTradeTag("retired_trader/level_3");
        public static final TagKey<VillagerTrade> RETIRED_TRADER_LEVEL_4 = createTradeTag("retired_trader/level_4");
        public static final TagKey<VillagerTrade> RETIRED_TRADER_LEVEL_5 = createTradeTag("retired_trader/level_5");

        public static final TagKey<VillagerTrade> POTTER_LEVEL_1 = createTradeTag("potter/level_1");
        public static final TagKey<VillagerTrade> POTTER_LEVEL_2 = createTradeTag("potter/level_2");
        public static final TagKey<VillagerTrade> POTTER_LEVEL_3 = createTradeTag("potter/level_3");
        public static final TagKey<VillagerTrade> POTTER_LEVEL_4 = createTradeTag("potter/level_4");
        public static final TagKey<VillagerTrade> POTTER_LEVEL_5 = createTradeTag("potter/level_5");

        public static final TagKey<VillagerTrade> BAKER_LEVEL_1 = createTradeTag("baker/level_1");
        public static final TagKey<VillagerTrade> BAKER_LEVEL_2 = createTradeTag("baker/level_2");
        public static final TagKey<VillagerTrade> BAKER_LEVEL_3 = createTradeTag("baker/level_3");
        public static final TagKey<VillagerTrade> BAKER_LEVEL_4 = createTradeTag("baker/level_4");
        public static final TagKey<VillagerTrade> BAKER_LEVEL_5 = createTradeTag("baker/level_5");
    }

    public static class Items {
        public static final TagKey<Item> BUCKET_REMAINDERS = modItemTag("bucket_remainders");
        public static final TagKey<Item> BOWL_REMAINDERS = modItemTag("bowl_remainders");
        public static final TagKey<Item> BOTTLE_REMAINDERS = modItemTag("bottle_remainders");
        public static final TagKey<Item> MATCHING_ITEM_REMAINDERS = modItemTag("matching_item_remainders");

        public static final TagKey<Item> VASE_PLANTS = modItemTag("vase_plants");
        public static final TagKey<Item> JAR_ITEMS = modItemTag("jar_items");
        public static final TagKey<Item> COOKIES = modItemTag("cookies");
        public static final TagKey<Item> CAKES = modItemTag("cakes");
        public static final TagKey<Item> PIES = modItemTag("pies");

        public static final TagKey<Item> TOOLS_KNIVES = modItemTag("tools/knives");
        public static final TagKey<Item> STONE_TIER_KNIVES = modItemTag("tools/stone/knives");
        public static final TagKey<Item> TOOLS_CHISELS = modItemTag("tools/chisels");
        public static final TagKey<Item> IRON_TIER_CHISELS = modItemTag("tools/iron/chisels");
        public static final TagKey<Item> CERAMIC_REPAIRABLE = modItemTag("ceramic_repairable");

        public static final TagKey<Item> GLASSBLOWER_TOOLS = modItemTag("glassblower_tools");

        public static final TagKey<Item> GLASS_BLOCKS = modItemTag("glass");
        public static final TagKey<Item> GLASS_TINTED = modItemTag("glass/tinted");
        public static final TagKey<Item> STAINED_GLASS_BLOCKS = modItemTag("stained_glass");

        public static final TagKey<Item> GLASS_PANES = modItemTag("glass_panes");
        public static final TagKey<Item> GLASS_PANES_TINTED = modItemTag("glass_panes/tinted");
        public static final TagKey<Item> STAINED_GLASS_PANES = modItemTag("stained_glass_panes");

        public static final TagKey<Item> GLASS_BUTTONS = modItemTag("glass_buttons");
        public static final TagKey<Item> GLASS_DOORS = modItemTag("glass_doors");
        public static final TagKey<Item> GLASS_FENCE_GATES = modItemTag("glass_fence_gates");
        public static final TagKey<Item> GLASS_FENCES = modItemTag("glass_fences");
        public static final TagKey<Item> GLASS_PRESSURE_PLATES = modItemTag("glass_pressure_plates");
        public static final TagKey<Item> GLASS_SLABS = modItemTag("glass_slabs");
        public static final TagKey<Item> GLASS_STAIRS = modItemTag("glass_stairs");
        public static final TagKey<Item> GLASS_TRAPDOORS = modItemTag("glass_trapdoors");
        public static final TagKey<Item> GLASS_WALLS = modItemTag("glass_walls");

        // old sand tags removed in favor of the vanilla BlockItemTags.SMELTS_TO_GLASS

        // this is for the bowl remainders tag
        public static final TagKey<Item> SOUPS = modItemTag("soups");
    }

    private static @NotNull TagKey<Item> modItemTag(String path) {
        return ItemTags.create(Identifier.fromNamespaceAndPath(MODID, path));
    }

    private static @NotNull TagKey<VillagerTrade> createTradeTag(String path) {
        return TagKey.create(Registries.VILLAGER_TRADE, Identifier.fromNamespaceAndPath(MODID, path));
    }
}