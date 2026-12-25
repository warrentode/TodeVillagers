package com.github.warrentode.todevillagers.datagen.villager;

import com.github.warrentode.todevillagers.block.ModBlocks;
import com.github.warrentode.todevillagers.item.ModItems;
import com.google.common.collect.Lists;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.TradeCost;
import net.minecraft.world.item.trading.VillagerTrade;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.PotDecorations;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Optional;

import static com.github.warrentode.todevillagers.TodeVillagers.MODID;

public class ModVillagerTrades {
    public static final int COMMON_USES = 16;
    public static final int RARE_USES = 3;
    public static final int BASE_XP = 5;
    public static final float COMMON_MULTIPLIER = 0.05F;
    public static final float RARE_MULTIPLIER = 0.2F;

    static final int novice = 1;
    static final int apprentice = 2;
    static final int journeyman = 3;
    static final int expert = 4;
    static final int master = 5;

    public static final ResourceKey<VillagerTrade> DISC_JOCKEY_1_BUY_REDSTONE_DUST = createKey("disc_jockey/1/buy_redstone_dust");
    public static final ResourceKey<VillagerTrade> DISC_JOCKEY_1_BUY_DISC_FRAGMENT = createKey("disc_jockey/1/buy_disc_fragment");
    public static final ResourceKey<VillagerTrade> DISC_JOCKEY_1_SELL_AMETHYST_SHARD = createKey("disc_jockey/1/sell_amethyst_shard");

    public static final ResourceKey<VillagerTrade> GLASSBLOWER_1_BUY_CRUSHED_GLASS = createKey("glassblower/1/buy_crushed_glass");
    public static final ResourceKey<VillagerTrade> GLASSBLOWER_1_BUY_SAND = createKey("glassblower/1/buy_sand");
    public static final ResourceKey<VillagerTrade> GLASSBLOWER_1_BUY_COAL = createKey("glassblower/1/buy_coal");
    public static final ResourceKey<VillagerTrade> GLASSBLOWER_3_SELL_GLASS_BOTTLE = createKey("glassblower/3/sell_glass_bottle");

    public static final ResourceKey<VillagerTrade> POTTER_1_BUY_CLAY_BALLS = createKey("potter/1/buy_clay_balls");
    public static final ResourceKey<VillagerTrade> POTTER_1_BUY_CLAY_BLOCK = createKey("potter/1/buy_clay_block");
    public static final ResourceKey<VillagerTrade> POTTER_1_SELL_BRICKS = createKey("potter/1/sell_bricks");
    public static final ResourceKey<VillagerTrade> POTTER_2_SELL_FLOWERPOT = createKey("potter/2/sell_flowerpot");
    public static final ResourceKey<VillagerTrade> POTTER_2_SELL_BRICK_BLOCK = createKey("potter/2/sell_brick_block");
    public static final ResourceKey<VillagerTrade> POTTER_3_SELL_TERRACOTTA = createKey("potter/3/sell_terracotta");

    public static final ResourceKey<VillagerTrade> BAKER_1_BUY_MILK_BUCKET = createKey("baker/1/buy_milk_bucket");
    public static final ResourceKey<VillagerTrade> BAKER_2_BUY_SUGAR = createKey("baker/2/buy_sugar");
    public static final ResourceKey<VillagerTrade> BAKER_2_BUY_HONEY_BOTTLES = createKey("baker/2/buy_honey_bottles");
    public static final ResourceKey<VillagerTrade> BAKER_2_BUY_WHEAT = createKey("baker/2/buy_wheat");
    public static final ResourceKey<VillagerTrade> BAKER_3_SELL_BREAD = createKey("baker/3/sell_bread");
    public static final ResourceKey<VillagerTrade> BAKER_3_SELL_COOKIE = createKey("baker/3/sell_cookie");
    public static final ResourceKey<VillagerTrade> BAKER_4_BUY_COCOA_BEANS = createKey("baker/4/buy_cocoa_beans");
    public static final ResourceKey<VillagerTrade> BAKER_4_BUY_PUMPKIN = createKey("baker/4/buy_pumpkin");
    public static final ResourceKey<VillagerTrade> BAKER_5_SELL_CAKE = createKey("baker/5/sell_cake");
    public static final ResourceKey<VillagerTrade> BAKER_5_SELL_PUMPKIN_PIE = createKey("baker/5/sell_pumpkin_pie");

    public static @NotNull ResourceKey<VillagerTrade> getTradeKey(String profession, int level, String tradeName) {
        return createKey(profession + "/" + level + "/" + tradeName);
    }

    //region music disc lists
    static final ArrayList<Item> UNCOMMON_MUSIC_DISC_LIST = Lists.newArrayList(
            Items.MUSIC_DISC_13,
            Items.MUSIC_DISC_CAT,
            Items.MUSIC_DISC_BLOCKS,
            Items.MUSIC_DISC_BOUNCE,
            Items.MUSIC_DISC_CHIRP,
            Items.MUSIC_DISC_CREATOR_MUSIC_BOX,
            Items.MUSIC_DISC_FAR,
            Items.MUSIC_DISC_MALL,
            Items.MUSIC_DISC_MELLOHI,
            Items.MUSIC_DISC_STAL,
            Items.MUSIC_DISC_STRAD,
            Items.MUSIC_DISC_WARD,
            Items.MUSIC_DISC_11,
            Items.MUSIC_DISC_WAIT,
            Items.MUSIC_DISC_RELIC,
            Items.MUSIC_DISC_5
    );
    static final ArrayList<Item> RARE_MUSIC_DISC_LIST = Lists.newArrayList(
            ModItems.CHAKRA_DREAM_MUSIC_DISC.get(),
            Items.MUSIC_DISC_CREATOR,
            Items.MUSIC_DISC_LAVA_CHICKEN,
            Items.MUSIC_DISC_OTHERSIDE,
            Items.MUSIC_DISC_PIGSTEP,
            Items.MUSIC_DISC_PRECIPICE,
            Items.MUSIC_DISC_TEARS
    );
    //endregion
    //region glass block list
    static final ArrayList<Item> GLASS_BLOCK_LIST = Lists.newArrayList(
            ModBlocks.GLOWING_GLASS.get().asItem(),
            ModBlocks.REINFORCED_GLASS.get().asItem(),
            ModBlocks.REDSTONE_INFUSED_GLASS.get().asItem(),
            ModBlocks.SHIFTING_GLASS.get().asItem(),
            Blocks.GLASS.asItem(),
            Blocks.STAINED_GLASS.gray().asItem(),
            Blocks.STAINED_GLASS.green().asItem(),
            Blocks.STAINED_GLASS.black().asItem(),
            Blocks.STAINED_GLASS.blue().asItem(),
            Blocks.STAINED_GLASS.brown().asItem(),
            Blocks.STAINED_GLASS.cyan().asItem(),
            Blocks.STAINED_GLASS.lightBlue().asItem(),
            Blocks.STAINED_GLASS.lightGray().asItem(),
            Blocks.STAINED_GLASS.lime().asItem(),
            Blocks.STAINED_GLASS.magenta().asItem(),
            Blocks.STAINED_GLASS.orange().asItem(),
            Blocks.STAINED_GLASS.pink().asItem(),
            Blocks.STAINED_GLASS.purple().asItem(),
            Blocks.STAINED_GLASS.red().asItem(),
            Blocks.STAINED_GLASS.white().asItem(),
            Blocks.STAINED_GLASS.yellow().asItem(),
            Blocks.TINTED_GLASS.asItem()
    );
    //endregion
    //region glass pane list
    static final ArrayList<Item> GLASS_PANE_LIST = Lists.newArrayList(
            ModBlocks.GLOWING_GLASS_PANE.get().asItem(),
            ModBlocks.REINFORCED_GLASS_PANE.get().asItem(),
            ModBlocks.SHIFTING_GLASS_PANE.get().asItem(),
            Blocks.GLASS_PANE.asItem(),
            Blocks.STAINED_GLASS_PANE.gray().asItem(),
            Blocks.STAINED_GLASS_PANE.green().asItem(),
            Blocks.STAINED_GLASS_PANE.black().asItem(),
            Blocks.STAINED_GLASS_PANE.blue().asItem(),
            Blocks.STAINED_GLASS_PANE.brown().asItem(),
            Blocks.STAINED_GLASS_PANE.cyan().asItem(),
            Blocks.STAINED_GLASS_PANE.lightBlue().asItem(),
            Blocks.STAINED_GLASS_PANE.lightGray().asItem(),
            Blocks.STAINED_GLASS_PANE.lime().asItem(),
            Blocks.STAINED_GLASS_PANE.magenta().asItem(),
            Blocks.STAINED_GLASS_PANE.orange().asItem(),
            Blocks.STAINED_GLASS_PANE.pink().asItem(),
            Blocks.STAINED_GLASS_PANE.purple().asItem(),
            Blocks.STAINED_GLASS_PANE.red().asItem(),
            Blocks.STAINED_GLASS_PANE.white().asItem(),
            Blocks.STAINED_GLASS_PANE.yellow().asItem(),
            ModBlocks.TINTED_GLASS_PANE.get().asItem()
    );
    //endregion
    //region glassblowing tools list
    static final ArrayList<Item> GLASSBLOWING_TOOL_LIST = Lists.newArrayList(
            ModItems.GLASSBLOWER_SHEARS.get(),
            ModItems.GLASSBLOWING_PIPE.get(),
            ModItems.MARVER.get()
    );
    //endregion
    //region sherds list
    static final ArrayList<Item> SHERDS_LIST = Lists.newArrayList(
            Items.SCRAPE_POTTERY_SHERD,
            Items.SHEAF_POTTERY_SHERD,
            Items.SHELTER_POTTERY_SHERD,
            Items.SKULL_POTTERY_SHERD,
            Items.SNORT_POTTERY_SHERD,
            Items.ANGLER_POTTERY_SHERD,
            Items.ARCHER_POTTERY_SHERD,
            Items.ARMS_UP_POTTERY_SHERD,
            Items.BLADE_POTTERY_SHERD,
            Items.BREWER_POTTERY_SHERD,
            Items.BURN_POTTERY_SHERD,
            Items.DANGER_POTTERY_SHERD,
            Items.EXPLORER_POTTERY_SHERD,
            Items.FLOW_POTTERY_SHERD,
            Items.FRIEND_POTTERY_SHERD,
            Items.GUSTER_POTTERY_SHERD,
            Items.HEART_POTTERY_SHERD,
            Items.HEARTBREAK_POTTERY_SHERD,
            Items.HOWL_POTTERY_SHERD,
            Items.MINER_POTTERY_SHERD,
            Items.MOURNER_POTTERY_SHERD,
            Items.PLENTY_POTTERY_SHERD,
            Items.PRIZE_POTTERY_SHERD
    );
    //endregion
    //region terracotta lists
    static final ArrayList<Item> DYED_TERRACOTTA_LIST = Lists.newArrayList(
            Blocks.DYED_TERRACOTTA.black().asItem(),
            Blocks.DYED_TERRACOTTA.blue().asItem(),
            Blocks.DYED_TERRACOTTA.brown().asItem(),
            Blocks.DYED_TERRACOTTA.cyan().asItem(),
            Blocks.DYED_TERRACOTTA.gray().asItem(),
            Blocks.DYED_TERRACOTTA.green().asItem(),
            Blocks.DYED_TERRACOTTA.lightBlue().asItem(),
            Blocks.DYED_TERRACOTTA.lightGray().asItem(),
            Blocks.DYED_TERRACOTTA.lime().asItem(),
            Blocks.DYED_TERRACOTTA.magenta().asItem(),
            Blocks.DYED_TERRACOTTA.orange().asItem(),
            Blocks.DYED_TERRACOTTA.pink().asItem(),
            Blocks.DYED_TERRACOTTA.purple().asItem(),
            Blocks.DYED_TERRACOTTA.red().asItem(),
            Blocks.DYED_TERRACOTTA.white().asItem(),
            Blocks.DYED_TERRACOTTA.yellow().asItem()
    );
    static final ArrayList<Item> GLAZED_TERRACOTTA_LIST = Lists.newArrayList(
            Blocks.GLAZED_TERRACOTTA.black().asItem(),
            Blocks.GLAZED_TERRACOTTA.blue().asItem(),
            Blocks.GLAZED_TERRACOTTA.brown().asItem(),
            Blocks.GLAZED_TERRACOTTA.cyan().asItem(),
            Blocks.GLAZED_TERRACOTTA.gray().asItem(),
            Blocks.GLAZED_TERRACOTTA.green().asItem(),
            Blocks.GLAZED_TERRACOTTA.lightBlue().asItem(),
            Blocks.GLAZED_TERRACOTTA.lightGray().asItem(),
            Blocks.GLAZED_TERRACOTTA.lime().asItem(),
            Blocks.GLAZED_TERRACOTTA.magenta().asItem(),
            Blocks.GLAZED_TERRACOTTA.orange().asItem(),
            Blocks.GLAZED_TERRACOTTA.pink().asItem(),
            Blocks.GLAZED_TERRACOTTA.purple().asItem(),
            Blocks.GLAZED_TERRACOTTA.red().asItem(),
            Blocks.GLAZED_TERRACOTTA.white().asItem(),
            Blocks.GLAZED_TERRACOTTA.yellow().asItem()
    );
    //endregion
    //region egg list
    static final ArrayList<Item> EGG_LIST = Lists.newArrayList(
            Items.BROWN_EGG,
            Items.BLUE_EGG,
            Items.EGG
    );
    //endregion

    public static void bootstrap(@NotNull BootstrapContext<VillagerTrade> context) {
        var items = context.lookup(Registries.ITEM);
        var enchantments = context.lookup(Registries.ENCHANTMENT);

        //region disc_jockey novice
        context.register(DISC_JOCKEY_1_BUY_REDSTONE_DUST,
                new VillagerTrade.Builder(
                        new TradeCost(Items.REDSTONE, 2),
                        new ItemStackTemplate(Items.EMERALD, 1),
                        ContextIntProviders.exactly(COMMON_USES),
                        ContextIntProviders.exactly(BASE_XP * novice),
                        ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                        .build());
        context.register(DISC_JOCKEY_1_BUY_DISC_FRAGMENT,
                new VillagerTrade.Builder(
                        new TradeCost(Items.DISC_FRAGMENT_5, 1),
                        new ItemStackTemplate(Items.EMERALD, 3),
                        ContextIntProviders.exactly(COMMON_USES),
                        ContextIntProviders.exactly(BASE_XP * novice),
                        ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                        .build());
        context.register(DISC_JOCKEY_1_SELL_AMETHYST_SHARD,
                new VillagerTrade.Builder(
                        new TradeCost(Items.EMERALD, 1),
                        new ItemStackTemplate(Items.AMETHYST_SHARD, 4),
                        ContextIntProviders.exactly(COMMON_USES),
                        ContextIntProviders.exactly(BASE_XP * novice),
                        ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                        .build());
        //endregion
        //region disc_jockey apprentice
        UNCOMMON_MUSIC_DISC_LIST.forEach(disc -> {
                    Identifier discID = BuiltInRegistries.ITEM.getResourceKey(disc).orElseThrow().identifier();
                    context.register(getTradeKey("disc_jockey", apprentice, "sell_" + discID.getPath()),
                            new VillagerTrade.Builder(
                                    new TradeCost(Items.EMERALD, 32),
                                    new ItemStackTemplate(disc, 1),
                                    ContextIntProviders.exactly(RARE_USES),
                                    ContextIntProviders.exactly(BASE_XP * apprentice),
                                    ContextFloatProviders.exactly(RARE_MULTIPLIER))
                                    .build());
                }
        );
        RARE_MUSIC_DISC_LIST.forEach(disc -> {
                    Identifier discID = BuiltInRegistries.ITEM.getResourceKey(disc).orElseThrow().identifier();
                    context.register(getTradeKey("disc_jockey", apprentice, "sell_" + discID.getPath()),
                            new VillagerTrade.Builder(
                                    new TradeCost(Items.EMERALD, 32),
                                    new ItemStackTemplate(disc, 1),
                                    ContextIntProviders.exactly(RARE_USES),
                                    ContextIntProviders.exactly(BASE_XP * apprentice),
                                    ContextFloatProviders.exactly(RARE_MULTIPLIER))
                                    .build());
                }
        );
        //endregion
        //region disc_jockey journeyman
        UNCOMMON_MUSIC_DISC_LIST.forEach(disc -> {
                    Identifier discID = BuiltInRegistries.ITEM.getResourceKey(disc).orElseThrow().identifier();
                    context.register(getTradeKey("disc_jockey", journeyman, "sell_" + discID.getPath()),
                            new VillagerTrade.Builder(
                                    new TradeCost(Items.EMERALD, 32),
                                    new ItemStackTemplate(disc, 1),
                                    ContextIntProviders.exactly(RARE_USES),
                                    ContextIntProviders.exactly(BASE_XP * journeyman),
                                    ContextFloatProviders.exactly(RARE_MULTIPLIER))
                                    .build());
                }
        );
        RARE_MUSIC_DISC_LIST.forEach(disc -> {
                    Identifier discID = BuiltInRegistries.ITEM.getResourceKey(disc).orElseThrow().identifier();
                    context.register(getTradeKey("disc_jockey", journeyman, "sell_" + discID.getPath()),
                            new VillagerTrade.Builder(
                                    new TradeCost(Items.EMERALD, 32),
                                    new ItemStackTemplate(disc, 1),
                                    ContextIntProviders.exactly(RARE_USES),
                                    ContextIntProviders.exactly(BASE_XP * journeyman),
                                    ContextFloatProviders.exactly(RARE_MULTIPLIER))
                                    .build());
                }
        );
        //endregion
        //region disc_jockey expert
        UNCOMMON_MUSIC_DISC_LIST.forEach(disc -> {
                    Identifier discID = BuiltInRegistries.ITEM.getResourceKey(disc).orElseThrow().identifier();
                    context.register(getTradeKey("disc_jockey", expert, "sell_" + discID.getPath()),
                            new VillagerTrade.Builder(
                                    new TradeCost(Items.EMERALD, 32),
                                    new ItemStackTemplate(disc, 1),
                                    ContextIntProviders.exactly(RARE_USES),
                                    ContextIntProviders.exactly(BASE_XP * expert),
                                    ContextFloatProviders.exactly(RARE_MULTIPLIER))
                                    .build());
                }
        );
        RARE_MUSIC_DISC_LIST.forEach(disc -> {
                    Identifier discID = BuiltInRegistries.ITEM.getResourceKey(disc).orElseThrow().identifier();
                    context.register(getTradeKey("disc_jockey", expert, "sell_" + discID.getPath()),
                            new VillagerTrade.Builder(
                                    new TradeCost(Items.EMERALD, 32),
                                    new ItemStackTemplate(disc, 1),
                                    ContextIntProviders.exactly(RARE_USES),
                                    ContextIntProviders.exactly(BASE_XP * expert),
                                    ContextFloatProviders.exactly(RARE_MULTIPLIER))
                                    .build());
                }
        );
        //endregion
        //region disc_jockey master
        UNCOMMON_MUSIC_DISC_LIST.forEach(disc -> {
                    Identifier discID = BuiltInRegistries.ITEM.getResourceKey(disc).orElseThrow().identifier();
                    context.register(getTradeKey("disc_jockey", master, "sell_" + discID.getPath()),
                            new VillagerTrade.Builder(
                                    new TradeCost(Items.EMERALD, 32),
                                    new ItemStackTemplate(disc, 1),
                                    ContextIntProviders.exactly(RARE_USES),
                                    ContextIntProviders.exactly(BASE_XP * master),
                                    ContextFloatProviders.exactly(RARE_MULTIPLIER))
                                    .build());
                }
        );
        RARE_MUSIC_DISC_LIST.forEach(disc -> {
                    Identifier discID = BuiltInRegistries.ITEM.getResourceKey(disc).orElseThrow().identifier();
                    context.register(getTradeKey("disc_jockey", master, "sell_" + discID.getPath()),
                            new VillagerTrade.Builder(
                                    new TradeCost(Items.EMERALD, 32),
                                    new ItemStackTemplate(disc, 1),
                                    ContextIntProviders.exactly(RARE_USES),
                                    ContextIntProviders.exactly(BASE_XP * master),
                                    ContextFloatProviders.exactly(RARE_MULTIPLIER))
                                    .build());
                }
        );
        //endregion

        //region glassblower novice
        context.register(GLASSBLOWER_1_BUY_CRUSHED_GLASS,
                new VillagerTrade.Builder(
                        new TradeCost(ModItems.CRUSHED_GLASS, 4),
                        new ItemStackTemplate(Items.EMERALD, 1),
                        ContextIntProviders.exactly(COMMON_USES),
                        ContextIntProviders.exactly(BASE_XP * novice),
                        ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                        .build());
        context.register(GLASSBLOWER_1_BUY_SAND,
                new VillagerTrade.Builder(
                        new TradeCost(Blocks.SAND, 8),
                        new ItemStackTemplate(Items.EMERALD, 1),
                        ContextIntProviders.exactly(COMMON_USES),
                        ContextIntProviders.exactly(BASE_XP * novice),
                        ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                        .build());
        context.register(GLASSBLOWER_1_BUY_COAL,
                new VillagerTrade.Builder(
                        new TradeCost(Items.COAL, 10),
                        new ItemStackTemplate(Items.EMERALD, 1),
                        ContextIntProviders.exactly(COMMON_USES),
                        ContextIntProviders.exactly(BASE_XP * novice),
                        ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                        .build());
        //endregion
        //region glassblower apprentice
        GLASS_BLOCK_LIST.forEach(item -> {
                    Identifier itemID = BuiltInRegistries.ITEM.getResourceKey(item).orElseThrow().identifier();
                    context.register(getTradeKey("glassblower", apprentice, "sell_" + itemID.getPath()),
                            new VillagerTrade.Builder(
                                    new TradeCost(Items.EMERALD, 1),
                                    new ItemStackTemplate(item, 4),
                                    ContextIntProviders.exactly(COMMON_USES),
                                    ContextIntProviders.exactly(BASE_XP * apprentice),
                                    ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                                    .build());
                }
        );
        GLASS_PANE_LIST.forEach(item -> {
                    Identifier itemID = BuiltInRegistries.ITEM.getResourceKey(item).orElseThrow().identifier();
                    context.register(getTradeKey("glassblower", apprentice, "sell_" + itemID.getPath()),
                            new VillagerTrade.Builder(
                                    new TradeCost(Items.EMERALD, 1),
                                    new ItemStackTemplate(item, 11),
                                    ContextIntProviders.exactly(COMMON_USES),
                                    ContextIntProviders.exactly(BASE_XP * apprentice),
                                    ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                                    .build());
                }
        );
        //endregion
        //region glassblower journeyman
        GLASSBLOWING_TOOL_LIST.forEach(item -> {
                    Identifier itemID = BuiltInRegistries.ITEM.getResourceKey(item).orElseThrow().identifier();
                    context.register(getTradeKey("glassblower", journeyman, "sell_" + itemID.getPath()),
                            new VillagerTrade.Builder(
                                    new TradeCost(Items.EMERALD, 6),
                                    new ItemStackTemplate(item, 1),
                                    ContextIntProviders.exactly(COMMON_USES),
                                    ContextIntProviders.exactly(BASE_XP * journeyman),
                                    ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                                    .build());
                }
        );
        context.register(GLASSBLOWER_3_SELL_GLASS_BOTTLE,
                new VillagerTrade.Builder(
                        new TradeCost(Items.EMERALD, 1),
                        new ItemStackTemplate(Items.GLASS_BOTTLE, 9),
                        ContextIntProviders.exactly(RARE_USES),
                        ContextIntProviders.exactly(BASE_XP * novice),
                        ContextFloatProviders.exactly(RARE_MULTIPLIER))
                        .build());
        //endregion
        //region glassblower expert
        GLASS_BLOCK_LIST.forEach(item -> {
                    Identifier itemID = BuiltInRegistries.ITEM.getResourceKey(item).orElseThrow().identifier();
                    context.register(getTradeKey("glassblower", expert, "sell_" + itemID.getPath()),
                            new VillagerTrade.Builder(
                                    new TradeCost(Items.EMERALD, 1),
                                    new ItemStackTemplate(item, 4),
                                    ContextIntProviders.exactly(COMMON_USES),
                                    ContextIntProviders.exactly(BASE_XP * expert),
                                    ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                                    .build());
                }
        );
        GLASS_PANE_LIST.forEach(item -> {
                    Identifier itemID = BuiltInRegistries.ITEM.getResourceKey(item).orElseThrow().identifier();
                    context.register(getTradeKey("glassblower", expert, "sell_" + itemID.getPath()),
                            new VillagerTrade.Builder(
                                    new TradeCost(Items.EMERALD, 1),
                                    new ItemStackTemplate(item, 11),
                                    ContextIntProviders.exactly(COMMON_USES),
                                    ContextIntProviders.exactly(BASE_XP * expert),
                                    ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                                    .build());
                }
        );
        //endregion
        //region glassblower master
        GLASS_BLOCK_LIST.forEach(item -> {
                    Identifier itemID = BuiltInRegistries.ITEM.getResourceKey(item).orElseThrow().identifier();
                    context.register(getTradeKey("glassblower", master, "sell_" + itemID.getPath()),
                            new VillagerTrade.Builder(
                                    new TradeCost(Items.EMERALD, 1),
                                    new ItemStackTemplate(item, 4),
                                    ContextIntProviders.exactly(COMMON_USES),
                                    ContextIntProviders.exactly(BASE_XP * master),
                                    ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                                    .build());
                }
        );
        GLASS_PANE_LIST.forEach(item -> {
                    Identifier itemID = BuiltInRegistries.ITEM.getResourceKey(item).orElseThrow().identifier();
                    context.register(getTradeKey("glassblower", master, "sell_" + itemID.getPath()),
                            new VillagerTrade.Builder(
                                    new TradeCost(Items.EMERALD, 1),
                                    new ItemStackTemplate(item, 11),
                                    ContextIntProviders.exactly(COMMON_USES),
                                    ContextIntProviders.exactly(BASE_XP * master),
                                    ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                                    .build());
                }
        );
        //endregion

        //region potter novice
        context.register(POTTER_1_BUY_CLAY_BALLS,
                new VillagerTrade.Builder(
                        new TradeCost(Items.CLAY_BALL, 4),
                        new ItemStackTemplate(Items.EMERALD, 1),
                        ContextIntProviders.exactly(COMMON_USES),
                        ContextIntProviders.exactly(BASE_XP * novice),
                        ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                        .build());
        context.register(POTTER_1_BUY_CLAY_BLOCK,
                new VillagerTrade.Builder(
                        new TradeCost(Blocks.CLAY, 1),
                        new ItemStackTemplate(Items.EMERALD, 1),
                        ContextIntProviders.exactly(COMMON_USES),
                        ContextIntProviders.exactly(BASE_XP * novice),
                        ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                        .build());
        context.register(POTTER_1_SELL_BRICKS,
                new VillagerTrade.Builder(
                        new TradeCost(Items.EMERALD, 1),
                        new ItemStackTemplate(Items.BRICK, 4),
                        ContextIntProviders.exactly(COMMON_USES),
                        ContextIntProviders.exactly(BASE_XP * novice),
                        ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                        .build());
        //endregion
        //region potter apprentice
        context.register(POTTER_2_SELL_FLOWERPOT,
                new VillagerTrade.Builder(
                        new TradeCost(Items.EMERALD, 1),
                        new ItemStackTemplate(Items.FLOWER_POT, 1),
                        ContextIntProviders.exactly(COMMON_USES),
                        ContextIntProviders.exactly(BASE_XP * apprentice),
                        ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                        .build());
        context.register(POTTER_2_SELL_BRICK_BLOCK,
                new VillagerTrade.Builder(
                        new TradeCost(Items.EMERALD, 1),
                        new ItemStackTemplate(Blocks.BRICKS.asItem(), 1),
                        ContextIntProviders.exactly(COMMON_USES),
                        ContextIntProviders.exactly(BASE_XP * apprentice),
                        ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                        .build());
        SHERDS_LIST.forEach(item -> {
                    Identifier itemID = BuiltInRegistries.ITEM.getResourceKey(item).orElseThrow().identifier();
                    context.register(getTradeKey("potter", apprentice, "buy_" + itemID.getPath()),
                            new VillagerTrade.Builder(
                                    new TradeCost(item, 1),
                                    new ItemStackTemplate(Items.EMERALD, 5),
                                    ContextIntProviders.exactly(COMMON_USES),
                                    ContextIntProviders.exactly(BASE_XP * apprentice),
                                    ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                                    .build());
                }
        );
        //endregion
        //region potter journeyman
        SHERDS_LIST.forEach(sherd -> {
            Identifier sherdID = BuiltInRegistries.ITEM.getResourceKey(sherd).orElseThrow().identifier();

            ItemStackTemplate decoratedPot = new ItemStackTemplate(
                    Items.DECORATED_POT,
                    1,
                    DataComponentPatch.builder()
                            .set(DataComponents.POT_DECORATIONS,
                                    new PotDecorations(
                                            Optional.of(new ItemStackTemplate(Items.BRICK)),
                                            Optional.of(new ItemStackTemplate(Items.BRICK)),
                                            Optional.of(new ItemStackTemplate(Items.BRICK)),
                                            Optional.of(new ItemStackTemplate(sherd))
                                    ))
                            .build()
            );

            context.register(getTradeKey("potter", journeyman, "sell_decorated_pot_" + sherdID.getPath()),
                    new VillagerTrade.Builder(
                            new TradeCost(Items.EMERALD, 6),
                            decoratedPot,
                            ContextIntProviders.exactly(COMMON_USES),
                            ContextIntProviders.exactly(BASE_XP * journeyman),
                            ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                            .build());
        });
        context.register(POTTER_3_SELL_TERRACOTTA,
                new VillagerTrade.Builder(
                        new TradeCost(Items.EMERALD, 1),
                        new ItemStackTemplate(Items.TERRACOTTA, 1),
                        ContextIntProviders.exactly(COMMON_USES),
                        ContextIntProviders.exactly(BASE_XP * journeyman),
                        ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                        .build());
        //endregion
        //region potter expert
        DYED_TERRACOTTA_LIST.forEach(item -> {
                    Identifier itemID = BuiltInRegistries.ITEM.getResourceKey(item).orElseThrow().identifier();
                    context.register(getTradeKey("potter", expert, "sell_" + itemID.getPath()),
                            new VillagerTrade.Builder(
                                    new TradeCost(Items.EMERALD, 1),
                                    new ItemStackTemplate(item, 1),
                                    ContextIntProviders.exactly(COMMON_USES),
                                    ContextIntProviders.exactly(BASE_XP * expert),
                                    ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                                    .build());
                }
        );
        //endregion
        //region potter master
        GLAZED_TERRACOTTA_LIST.forEach(item -> {
                    Identifier itemID = BuiltInRegistries.ITEM.getResourceKey(item).orElseThrow().identifier();
                    context.register(getTradeKey("potter", master, "sell_" + itemID.getPath()),
                            new VillagerTrade.Builder(
                                    new TradeCost(Items.EMERALD, 1),
                                    new ItemStackTemplate(item, 1),
                                    ContextIntProviders.exactly(COMMON_USES),
                                    ContextIntProviders.exactly(BASE_XP * master),
                                    ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                                    .build());
                }
        );
        //endregion

        //region baker novice
        EGG_LIST.forEach(item -> {
                    Identifier itemID = BuiltInRegistries.ITEM.getResourceKey(item).orElseThrow().identifier();
                    context.register(getTradeKey("baker", novice, "buy_" + itemID.getPath()),
                            new VillagerTrade.Builder(
                                    new TradeCost(item, 16),
                                    new ItemStackTemplate(Items.EMERALD, 1),
                                    ContextIntProviders.exactly(COMMON_USES),
                                    ContextIntProviders.exactly(BASE_XP * novice),
                                    ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                                    .build());
                }
        );
        context.register(BAKER_1_BUY_MILK_BUCKET,
                new VillagerTrade.Builder(
                        new TradeCost(Items.MILK_BUCKET, 1),
                        new ItemStackTemplate(Items.EMERALD, 1),
                        ContextIntProviders.exactly(COMMON_USES),
                        ContextIntProviders.exactly(BASE_XP * novice),
                        ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                        .build());
        //endregion
        //region baker apprentice
        context.register(BAKER_2_BUY_SUGAR,
                new VillagerTrade.Builder(
                        new TradeCost(Items.SUGAR, 12),
                        new ItemStackTemplate(Items.EMERALD, 1),
                        ContextIntProviders.exactly(COMMON_USES),
                        ContextIntProviders.exactly(BASE_XP * apprentice),
                        ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                        .build());
        context.register(BAKER_2_BUY_HONEY_BOTTLES,
                new VillagerTrade.Builder(
                        new TradeCost(Items.HONEY_BOTTLE, 4),
                        new ItemStackTemplate(Items.EMERALD, 1),
                        ContextIntProviders.exactly(COMMON_USES),
                        ContextIntProviders.exactly(BASE_XP * apprentice),
                        ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                        .build());
        context.register(BAKER_2_BUY_WHEAT,
                new VillagerTrade.Builder(
                        new TradeCost(Items.WHEAT_SEEDS, 20),
                        new ItemStackTemplate(Items.EMERALD, 1),
                        ContextIntProviders.exactly(COMMON_USES),
                        ContextIntProviders.exactly(BASE_XP * apprentice),
                        ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                        .build());
        //endregion
        //region baker journeyman
        context.register(BAKER_3_SELL_BREAD,
                new VillagerTrade.Builder(
                        new TradeCost(Items.EMERALD, 1),
                        new ItemStackTemplate(Items.BREAD, 6),
                        ContextIntProviders.exactly(COMMON_USES),
                        ContextIntProviders.exactly(BASE_XP * journeyman),
                        ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                        .build());
        context.register(BAKER_3_SELL_COOKIE,
                new VillagerTrade.Builder(
                        new TradeCost(Items.EMERALD, 3),
                        new ItemStackTemplate(Items.COOKIE, 18),
                        ContextIntProviders.exactly(COMMON_USES),
                        ContextIntProviders.exactly(BASE_XP * journeyman),
                        ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                        .build());
        //endregion
        //region baker expert
        context.register(BAKER_4_BUY_COCOA_BEANS,
                new VillagerTrade.Builder(
                        new TradeCost(Items.COCOA_BEANS, 2),
                        new ItemStackTemplate(Items.EMERALD, 1),
                        ContextIntProviders.exactly(COMMON_USES),
                        ContextIntProviders.exactly(BASE_XP * expert),
                        ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                        .build());
        context.register(BAKER_4_BUY_PUMPKIN,
                new VillagerTrade.Builder(
                        new TradeCost(Blocks.PUMPKIN.asItem(), 6),
                        new ItemStackTemplate(Items.EMERALD, 1),
                        ContextIntProviders.exactly(COMMON_USES),
                        ContextIntProviders.exactly(BASE_XP * expert),
                        ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                        .build());
        //endregion
        //region baker master
        context.register(BAKER_5_SELL_CAKE,
                new VillagerTrade.Builder(
                        new TradeCost(Items.EMERALD, 1),
                        new ItemStackTemplate(Items.CAKE, 1),
                        ContextIntProviders.exactly(COMMON_USES),
                        ContextIntProviders.exactly(BASE_XP * master),
                        ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                        .build());
        context.register(BAKER_5_SELL_PUMPKIN_PIE,
                new VillagerTrade.Builder(
                        new TradeCost(Items.EMERALD, 1),
                        new ItemStackTemplate(Items.PUMPKIN_PIE, 4),
                        ContextIntProviders.exactly(COMMON_USES),
                        ContextIntProviders.exactly(BASE_XP * master),
                        ContextFloatProviders.exactly(COMMON_MULTIPLIER))
                        .build());
        //endregion

    }

    private static @NotNull ResourceKey<VillagerTrade> createKey(String name) {
        return ResourceKey.create(Registries.VILLAGER_TRADE, Identifier.fromNamespaceAndPath(MODID, name));
    }
}