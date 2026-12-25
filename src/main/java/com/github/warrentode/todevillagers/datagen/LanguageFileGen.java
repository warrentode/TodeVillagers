package com.github.warrentode.todevillagers.datagen;

import com.github.warrentode.todevillagers.block.ModBlocks;
import com.github.warrentode.todevillagers.item.ModItems;
import com.github.warrentode.todevillagers.utils.ModCreativeModeTab;
import com.github.warrentode.todevillagers.villagers.ModVillagers;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

import java.util.Map;
import java.util.TreeMap;

import static com.github.warrentode.todevillagers.TodeVillagers.MODID;

public class LanguageFileGen extends LanguageProvider {
    /**
     * @noinspection deprecation
     */
    @SuppressWarnings("unused")
    private static final Gson GSON = (new GsonBuilder()).setPrettyPrinting().disableHtmlEscaping().setLenient().create();
    @SuppressWarnings("unused")
    private final Map<String, String> data = new TreeMap<>();
    @SuppressWarnings("unused")
    private final PackOutput packOutput;
    @SuppressWarnings("unused")
    private final String modid;
    @SuppressWarnings("unused")
    private final String locale;

    @SuppressWarnings("unused")
    public LanguageFileGen(PackOutput packOutput, String modid, String locale) {
        super(packOutput, modid, locale);
        this.packOutput = packOutput;
        this.modid = modid;
        this.locale = locale;
    }

    @Override
    protected void addTranslations() {
        addEntities();
        addSubtitles();
        addItems();
        addDescriptions();
        addTooltips();
        addBlocks();
        addContainers();
        addItemGroups();
        addConfig();
    }

    String configPrefix = MODID + ".configuration.";
    String configSuffix = ".tooltip";

    private void addConfig() {

        add(configPrefix + "title", "TodeVillager Configs");
        add(configPrefix + "section." + MODID + ".common.toml", "TodeVillager Configs");
        add(configPrefix + "section." + MODID + ".common.toml.title", "TodeVillager Configs");

        buildConfigLabel("injected_house_weights", "Villager House Spawn Weights");

        buildConfigLabel("baker_house_spawn_weight", "Baker Weight");
        buildConfigComment("baker_house_spawn_weight", "Default 3");

        buildConfigLabel("disc_jockey_house_spawn_weight", "Disc Jockey Weight");
        buildConfigComment("disc_jockey_house_spawn_weight", "Default 1");

        buildConfigLabel("glassblower_house_spawn_weight", "Glassblower Weight");
        buildConfigComment("glassblower_house_spawn_weight", "Default 2");

        buildConfigLabel("potter_house_spawn_weight", "Potter Weight");
        buildConfigComment("potter_house_spawn_weight", "Default 2");

        buildConfigLabel("retired_trader_house_spawn_weight", "Retired Trader Weight");
        buildConfigComment("retired_trader_house_spawn_weight", "Default 1");
    }

    private void buildConfigComment(String key, String translation) {
        add(configPrefix + key + configSuffix, translation);
    }

    private void buildConfigLabel(String key, String translation) {
        add(configPrefix + key, translation);
    }

    private void addItemGroups() {
        add("itemGroup." + ModCreativeModeTab.getKey(ModCreativeModeTab.TODEVILLAGERS_TAB.get()).identifier().getPath(), "TodeVillagers Tab");
        add("itemGroup." + ModCreativeModeTab.getKey(ModCreativeModeTab.TODEVILLAGERS_GLASS_TAB.get()).identifier().getPath(), "Glassblower's Tab");
        add("itemGroup." + ModCreativeModeTab.getKey(ModCreativeModeTab.TODEVILLAGERS_POTTERS_TAB.get()).identifier().getPath(), "Potter's Tab");
    }

    private void addContainers() {
        add("container." + MODID + "." + ModBlocks.GLASS_KILN_BLOCK.getId().getPath(), "Glass Kiln");
        add("container.recipe_book.glassblowing", "Glassblowing Recipe Book");
        add("container.glass_kiln_block_gui", "Glass Kiln Menu");

        add("container." + MODID + "." + ModBlocks.CERAMICS_TABLE.getId().getPath(), "Ceramic Table");
        add("container.todevillagers.ceramics_kiln", "Ceramic Kiln");
        add("container.recipe_book.ceramic", "Ceramics Recipe Book");
        add("container.ceramic_kiln_block_gui", "Ceramic Kiln Menu");
    }

    private void addBlocks() {
        // plates
        add("block." + MODID + "." + ModBlocks.PLATE_TERRACOTTA.getId().getPath(), "Terracotta Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_WHITE.getId().getPath(), "White Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_ORANGE.getId().getPath(), "Orange Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_MAGENTA.getId().getPath(), "Magenta Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_LIGHT_BLUE.getId().getPath(), "Light Blue Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_YELLOW.getId().getPath(), "Yellow Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_LIME.getId().getPath(), "Lime Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_PINK.getId().getPath(), "Pink Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_GRAY.getId().getPath(), "Gray Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_LIGHT_GRAY.getId().getPath(), "Light Gray Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_CYAN.getId().getPath(), "Cyan Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_PURPLE.getId().getPath(), "Purple Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_BLUE.getId().getPath(), "Blue Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_BROWN.getId().getPath(), "Brown Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_GREEN.getId().getPath(), "Green Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_RED.getId().getPath(), "Red Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_BLACK.getId().getPath(), "Black Plate");
        // glazed plates
        add("block." + MODID + "." + ModBlocks.PLATE_GLAZED_WHITE.getId().getPath(), "White Glazed Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_GLAZED_ORANGE.getId().getPath(), "Orange Glazed Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_GLAZED_MAGENTA.getId().getPath(), "Magenta Glazed Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_GLAZED_LIGHT_BLUE.getId().getPath(), "Light Blue Glazed Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_GLAZED_YELLOW.getId().getPath(), "Yellow Glazed Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_GLAZED_LIME.getId().getPath(), "Lime Glazed Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_GLAZED_PINK.getId().getPath(), "Pink Glazed Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_GLAZED_GRAY.getId().getPath(), "Gray Glazed Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_GLAZED_LIGHT_GRAY.getId().getPath(), "Light Gray Glazed Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_GLAZED_CYAN.getId().getPath(), "Cyan Glazed Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_GLAZED_PURPLE.getId().getPath(), "Purple Glazed Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_GLAZED_BLUE.getId().getPath(), "Blue Glazed Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_GLAZED_BROWN.getId().getPath(), "Brown Glazed Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_GLAZED_GREEN.getId().getPath(), "Green Glazed Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_GLAZED_RED.getId().getPath(), "Red Glazed Plate");
        add("block." + MODID + "." + ModBlocks.PLATE_GLAZED_BLACK.getId().getPath(), "Black Glazed Plate");
        // vases
        add("block." + MODID + "." + ModBlocks.VASE_RAW.getId().getPath(), "Raw Vase");
        add("block." + MODID + "." + ModBlocks.VASE_TERRACOTTA.getId().getPath(), "Terracotta Vase");
        add("block." + MODID + "." + ModBlocks.VASE_WHITE.getId().getPath(), "White Vase");
        add("block." + MODID + "." + ModBlocks.VASE_ORANGE.getId().getPath(), "Orange Vase");
        add("block." + MODID + "." + ModBlocks.VASE_MAGENTA.getId().getPath(), "Magenta Vase");
        add("block." + MODID + "." + ModBlocks.VASE_LIGHT_BLUE.getId().getPath(), "Light Blue Vase");
        add("block." + MODID + "." + ModBlocks.VASE_YELLOW.getId().getPath(), "Yellow Vase");
        add("block." + MODID + "." + ModBlocks.VASE_LIME.getId().getPath(), "Lime Vase");
        add("block." + MODID + "." + ModBlocks.VASE_PINK.getId().getPath(), "Pink Vase");
        add("block." + MODID + "." + ModBlocks.VASE_GRAY.getId().getPath(), "Gray Vase");
        add("block." + MODID + "." + ModBlocks.VASE_LIGHT_GRAY.getId().getPath(), "Light Gray Vase");
        add("block." + MODID + "." + ModBlocks.VASE_CYAN.getId().getPath(), "Cyan Vase");
        add("block." + MODID + "." + ModBlocks.VASE_PURPLE.getId().getPath(), "Purple Vase");
        add("block." + MODID + "." + ModBlocks.VASE_BLUE.getId().getPath(), "Blue Vase");
        add("block." + MODID + "." + ModBlocks.VASE_BROWN.getId().getPath(), "Brown Vase");
        add("block." + MODID + "." + ModBlocks.VASE_GREEN.getId().getPath(), "Green Vase");
        add("block." + MODID + "." + ModBlocks.VASE_RED.getId().getPath(), "Red Vase");
        add("block." + MODID + "." + ModBlocks.VASE_BLACK.getId().getPath(), "Black Vase");
        // glazed vases
        add("block." + MODID + "." + ModBlocks.VASE_GLAZED_WHITE.getId().getPath(), "White Glazed Vase");
        add("block." + MODID + "." + ModBlocks.VASE_GLAZED_ORANGE.getId().getPath(), "Orange Glazed Vase");
        add("block." + MODID + "." + ModBlocks.VASE_GLAZED_MAGENTA.getId().getPath(), "Magenta Glazed Vase");
        add("block." + MODID + "." + ModBlocks.VASE_GLAZED_LIGHT_BLUE.getId().getPath(), "Light Blue Glazed Vase");
        add("block." + MODID + "." + ModBlocks.VASE_GLAZED_YELLOW.getId().getPath(), "Yellow Glazed Vase");
        add("block." + MODID + "." + ModBlocks.VASE_GLAZED_LIME.getId().getPath(), "Lime Glazed Vase");
        add("block." + MODID + "." + ModBlocks.VASE_GLAZED_PINK.getId().getPath(), "Pink Glazed Vase");
        add("block." + MODID + "." + ModBlocks.VASE_GLAZED_GRAY.getId().getPath(), "Gray Glazed Vase");
        add("block." + MODID + "." + ModBlocks.VASE_GLAZED_LIGHT_GRAY.getId().getPath(), "Light Gray Glazed Vase");
        add("block." + MODID + "." + ModBlocks.VASE_GLAZED_CYAN.getId().getPath(), "Cyan Glazed Vase");
        add("block." + MODID + "." + ModBlocks.VASE_GLAZED_PURPLE.getId().getPath(), "Purple Glazed Vase");
        add("block." + MODID + "." + ModBlocks.VASE_GLAZED_BLUE.getId().getPath(), "Blue Glazed Vase");
        add("block." + MODID + "." + ModBlocks.VASE_GLAZED_BROWN.getId().getPath(), "Brown Glazed Vase");
        add("block." + MODID + "." + ModBlocks.VASE_GLAZED_GREEN.getId().getPath(), "Green Glazed Vase");
        add("block." + MODID + "." + ModBlocks.VASE_GLAZED_RED.getId().getPath(), "Red Glazed Vase");
        add("block." + MODID + "." + ModBlocks.VASE_GLAZED_BLACK.getId().getPath(), "Black Glazed Vase");
        // jars
        add("block." + MODID + "." + ModBlocks.JAR_RAW.getId().getPath(), "Raw Jar");
        add("block." + MODID + "." + ModBlocks.JAR_TERRACOTTA.getId().getPath(), "Terracotta Jar");
        add("block." + MODID + "." + ModBlocks.JAR_WHITE.getId().getPath(), "White Jar");
        add("block." + MODID + "." + ModBlocks.JAR_ORANGE.getId().getPath(), "Orange Jar");
        add("block." + MODID + "." + ModBlocks.JAR_MAGENTA.getId().getPath(), "Magenta Jar");
        add("block." + MODID + "." + ModBlocks.JAR_LIGHT_BLUE.getId().getPath(), "Light Blue Jar");
        add("block." + MODID + "." + ModBlocks.JAR_YELLOW.getId().getPath(), "Yellow Jar");
        add("block." + MODID + "." + ModBlocks.JAR_LIME.getId().getPath(), "Lime Jar");
        add("block." + MODID + "." + ModBlocks.JAR_PINK.getId().getPath(), "Pink Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GRAY.getId().getPath(), "Gray Jar");
        add("block." + MODID + "." + ModBlocks.JAR_LIGHT_GRAY.getId().getPath(), "Light Gray Jar");
        add("block." + MODID + "." + ModBlocks.JAR_CYAN.getId().getPath(), "Cyan Jar");
        add("block." + MODID + "." + ModBlocks.JAR_PURPLE.getId().getPath(), "Purple Jar");
        add("block." + MODID + "." + ModBlocks.JAR_BLUE.getId().getPath(), "Blue Jar");
        add("block." + MODID + "." + ModBlocks.JAR_BROWN.getId().getPath(), "Brown Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GREEN.getId().getPath(), "Green Jar");
        add("block." + MODID + "." + ModBlocks.JAR_RED.getId().getPath(), "Red Jar");
        add("block." + MODID + "." + ModBlocks.JAR_BLACK.getId().getPath(), "Black Jar");
        // glazed jars
        add("block." + MODID + "." + ModBlocks.JAR_GLAZED_WHITE.getId().getPath(), "White Glazed Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLAZED_ORANGE.getId().getPath(), "Orange Glazed Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLAZED_MAGENTA.getId().getPath(), "Magenta Glazed Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLAZED_LIGHT_BLUE.getId().getPath(), "Light Blue Glazed Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLAZED_YELLOW.getId().getPath(), "Yellow Glazed Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLAZED_LIME.getId().getPath(), "Lime Glazed Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLAZED_PINK.getId().getPath(), "Pink Glazed Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLAZED_GRAY.getId().getPath(), "Gray Glazed Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLAZED_LIGHT_GRAY.getId().getPath(), "Light Gray Glazed Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLAZED_CYAN.getId().getPath(), "Cyan Glazed Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLAZED_PURPLE.getId().getPath(), "Purple Glazed Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLAZED_BLUE.getId().getPath(), "Blue Glazed Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLAZED_BROWN.getId().getPath(), "Brown Glazed Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLAZED_GREEN.getId().getPath(), "Green Glazed Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLAZED_RED.getId().getPath(), "Red Glazed Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLAZED_BLACK.getId().getPath(), "Black Glazed Jar");
        // glass jars
        add("block." + MODID + "." + ModBlocks.JAR_GLASS.getId().getPath(), "Glass Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLASS_TINTED.getId().getPath(), "Tinted Glass Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLASS_WHITE.getId().getPath(), "White Glass Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLASS_ORANGE.getId().getPath(), "Orange Glass Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLASS_MAGENTA.getId().getPath(), "Magenta Glass Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLASS_LIGHT_BLUE.getId().getPath(), "Light Blue Glass Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLASS_YELLOW.getId().getPath(), "Yellow Glass Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLASS_LIME.getId().getPath(), "Lime Glass Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLASS_PINK.getId().getPath(), "Pink Glass Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLASS_GRAY.getId().getPath(), "Gray Glass Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLASS_LIGHT_GRAY.getId().getPath(), "Light Gray Glass Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLASS_CYAN.getId().getPath(), "Cyan Glass Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLASS_PURPLE.getId().getPath(), "Purple Glass Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLASS_BLUE.getId().getPath(), "Blue Glass Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLASS_BROWN.getId().getPath(), "Brown Glass Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLASS_GREEN.getId().getPath(), "Green Glass Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLASS_RED.getId().getPath(), "Red Glass Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLASS_BLACK.getId().getPath(), "Black Glass Jar");
        // modded glass jars
        add("block." + MODID + "." + ModBlocks.JAR_GLASS_REINFORCED.getId().getPath(), "Reinforced Glass Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLASS_REDSTONE_INFUSED.getId().getPath(), "Redstone Infused Glass Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLASS_SHIFTING.getId().getPath(), "Shifting Glass Jar");
        add("block." + MODID + "." + ModBlocks.JAR_GLASS_GLOWING.getId().getPath(), "Glowing Glass Jar");

        add("block." + MODID + "." + ModBlocks.CERAMICS_TABLE.getId().getPath(), "Ceramics Table");
        add("block." + MODID + "." + ModBlocks.GLASS_KILN_BLOCK.getId().getPath(), "Glass Kiln");
        add("block." + MODID + "." + ModBlocks.WHEEL_CART.getId().getPath(), "Wheel Cart");
        add("block." + MODID + "." + ModBlocks.REDSTONE_INFUSED_GLASS.getId().getPath(), "Redstone Infused Glass");
        add("block." + MODID + "." + ModBlocks.REINFORCED_GLASS.getId().getPath(), "Reinforced Glass");
        add("block." + MODID + "." + ModBlocks.REINFORCED_GLASS_BUTTON.getId().getPath(), "Reinforced Glass Button");
        add("block." + MODID + "." + ModBlocks.REINFORCED_GLASS_DOOR.getId().getPath(), "Reinforced Glass Door");
        add("block." + MODID + "." + ModBlocks.REINFORCED_GLASS_FENCE.getId().getPath(), "Reinforced Glass Fence");
        add("block." + MODID + "." + ModBlocks.REINFORCED_GLASS_FENCE_GATE.getId().getPath(), "Reinforced Glass Fence Gate");
        add("block." + MODID + "." + ModBlocks.REINFORCED_GLASS_PANE.getId().getPath(), "Reinforced Glass Pane");
        add("block." + MODID + "." + ModBlocks.REINFORCED_GLASS_PRESSURE_PLATE.getId().getPath(), "Reinforced Glass Pressure Plate");
        add("block." + MODID + "." + ModBlocks.REINFORCED_GLASS_SLAB.getId().getPath(), "Reinforced Glass Slab");
        add("block." + MODID + "." + ModBlocks.REINFORCED_GLASS_STAIRS.getId().getPath(), "Reinforced Glass Stairs");
        add("block." + MODID + "." + ModBlocks.REINFORCED_GLASS_TRAPDOOR.getId().getPath(), "Reinforced Glass Trapdoor");
        add("block." + MODID + "." + ModBlocks.REINFORCED_GLASS_WALL.getId().getPath(), "Reinforced Glass Wall");
        add("block." + MODID + "." + ModBlocks.GLOWING_GLASS.getId().getPath(), "Glowing Glass");
        add("block." + MODID + "." + ModBlocks.GLOWING_GLASS_BUTTON.getId().getPath(), "Glowing Glass Button");
        add("block." + MODID + "." + ModBlocks.GLOWING_GLASS_DOOR.getId().getPath(), "Glowing Glass Door");
        add("block." + MODID + "." + ModBlocks.GLOWING_GLASS_FENCE.getId().getPath(), "Glowing Glass Fence");
        add("block." + MODID + "." + ModBlocks.GLOWING_GLASS_FENCE_GATE.getId().getPath(), "Glowing Glass Fence Gate");
        add("block." + MODID + "." + ModBlocks.GLOWING_GLASS_PANE.getId().getPath(), "Glowing Glass Pane");
        add("block." + MODID + "." + ModBlocks.GLOWING_GLASS_PRESSURE_PLATE.getId().getPath(), "Glowing Glass Pressure Plate");
        add("block." + MODID + "." + ModBlocks.GLOWING_GLASS_SLAB.getId().getPath(), "Glowing Glass Slab");
        add("block." + MODID + "." + ModBlocks.GLOWING_GLASS_STAIRS.getId().getPath(), "Glowing Glass Stairs");
        add("block." + MODID + "." + ModBlocks.GLOWING_GLASS_TRAPDOOR.getId().getPath(), "Glowing Glass Trapdoor");
        add("block." + MODID + "." + ModBlocks.GLOWING_GLASS_WALL.getId().getPath(), "Glowing Glass Wall");
        add("block." + MODID + "." + ModBlocks.SHIFTING_GLASS.getId().getPath(), "Shifting Glass");
        add("block." + MODID + "." + ModBlocks.SHIFTING_GLASS_BUTTON.getId().getPath(), "Shifting Glass Button");
        add("block." + MODID + "." + ModBlocks.SHIFTING_GLASS_DOOR.getId().getPath(), "Shifting Glass Door");
        add("block." + MODID + "." + ModBlocks.SHIFTING_GLASS_FENCE.getId().getPath(), "Shifting Glass Fence");
        add("block." + MODID + "." + ModBlocks.SHIFTING_GLASS_FENCE_GATE.getId().getPath(), "Shifting Glass Fence Gate");
        add("block." + MODID + "." + ModBlocks.SHIFTING_GLASS_PANE.getId().getPath(), "Shifting Glass Pane");
        add("block." + MODID + "." + ModBlocks.SHIFTING_GLASS_PRESSURE_PLATE.getId().getPath(), "Shifting Glass Pressure Plate");
        add("block." + MODID + "." + ModBlocks.SHIFTING_GLASS_SLAB.getId().getPath(), "Shifting Glass Slab");
        add("block." + MODID + "." + ModBlocks.SHIFTING_GLASS_STAIRS.getId().getPath(), "Shifting Glass Stairs");
        add("block." + MODID + "." + ModBlocks.SHIFTING_GLASS_TRAPDOOR.getId().getPath(), "Shifting Glass Trapdoor");
        add("block." + MODID + "." + ModBlocks.SHIFTING_GLASS_WALL.getId().getPath(), "Shifting Glass Wall");
        add("block." + MODID + "." + ModBlocks.TINTED_GLASS_BUTTON.getId().getPath(), "Tinted Glass Button");
        add("block." + MODID + "." + ModBlocks.TINTED_GLASS_DOOR.getId().getPath(), "Tinted Glass Door");
        add("block." + MODID + "." + ModBlocks.TINTED_GLASS_FENCE.getId().getPath(), "Tinted Glass Fence");
        add("block." + MODID + "." + ModBlocks.TINTED_GLASS_FENCE_GATE.getId().getPath(), "Tinted Glass Fence Gate");
        add("block." + MODID + "." + ModBlocks.TINTED_GLASS_PANE.getId().getPath(), "Tinted Glass Pane");
        add("block." + MODID + "." + ModBlocks.TINTED_GLASS_PRESSURE_PLATE.getId().getPath(), "Tinted Glass Pressure Plate");
        add("block." + MODID + "." + ModBlocks.TINTED_GLASS_SLAB.getId().getPath(), "Tinted Glass Slab");
        add("block." + MODID + "." + ModBlocks.TINTED_GLASS_STAIRS.getId().getPath(), "Tinted Glass Stairs");
        add("block." + MODID + "." + ModBlocks.TINTED_GLASS_TRAPDOOR.getId().getPath(), "Tinted Glass Trapdoor");
        add("block." + MODID + "." + ModBlocks.TINTED_GLASS_WALL.getId().getPath(), "Tinted Glass Wall");
    }

    private void addTooltips() {
        add("tooltips." + MODID + "." + ModItems.CHAKRA_DREAM_MUSIC_DISC.getId().getPath(), "Composed with Muse Score");
        add("tooltips." + MODID + "." + ModItems.MARVER.getId().getPath(), "A glassblowing tool to shape hot glass");
        add("tooltips." + MODID + "." + ModItems.GLASSBLOWING_PIPE.getId().getPath(), "A glassblowing tool to blow hot glass");
        add("tooltips." + MODID + "." + ModItems.GLASSBLOWER_SHEARS.getId().getPath(), "A glassblowing tool to cut hot glass");
        add("tooltips." + MODID + "." + ModItems.CRUSHED_GLASS.getId().getPath(), "Ready for recycling.");
        add("tooltips." + MODID + "." + ModBlocks.WHEEL_CART.getId().getPath(), "Transports goods for someone.");
    }

    private void addDescriptions() {
        add("item." + MODID + "." + ModItems.CHAKRA_DREAM_MUSIC_DISC.getId().getPath() + ".desc", "Chakra Dream by Warren Tode © 2019 (CC BY-NC-ND 4.0)");
    }

    private void addItems() {
        add("item." + MODID + "." + ModItems.CHAKRA_DREAM_MUSIC_DISC.getId().getPath(), "Chakra Dream Music Disc");
        add("item." + MODID + "." + ModItems.MARVER.getId().getPath(), "Glassblowing Marver");
        add("item." + MODID + "." + ModItems.GLASSBLOWING_PIPE.getId().getPath(), "Glassblowing Pipe");
        add("item." + MODID + "." + ModItems.GLASSBLOWER_SHEARS.getId().getPath(), "Glassblowing Shears");
        add("item." + MODID + "." + ModItems.CRUSHED_GLASS.getId().getPath(), "Crushed Glass");
        add("item." + MODID + "." + ModItems.CERAMIC_CHIP.getId().getPath(), "Ceramic Chip");
        add("item." + MODID + "." + ModItems.KNIFE_CERAMIC.getId().getPath(), "Potter's Knife");
        add("item." + MODID + "." + ModItems.CHISEL_IRON.getId().getPath(), "Potter's Iron Chisel");
        add("item." + MODID + "." + ModItems.CERAMIC_BOOTS.getId().getPath(), "Ceramic Scale Boots");
        add("item." + MODID + "." + ModItems.CERAMIC_CHESPLATE.getId().getPath(), "Ceramic Scale Chestplate");
        add("item." + MODID + "." + ModItems.CERAMIC_LEGGINGS.getId().getPath(), "Ceramic Scale Leggings");
        add("item." + MODID + "." + ModItems.CERAMIC_HELMET.getId().getPath(), "Ceramic Scale Helmet");
    }

    private void addSubtitles() {
        add("subtitles." + MODID + ".work_dj", "Disc Jockey Works");
        add("subtitles." + MODID + ".work_glassblower", "Glassblower Works");
        add("subtitles." + MODID + ".work_retired_trader", "Retired Trader Works");
        add("subtitles." + MODID + ".work_potter", "Potter Works");
        add("subtitles." + MODID + ".work_baker", "Baker Works");
    }

    private void addEntities() {
        add("entity." + MODID + ".villager." + ModVillagers.DISC_JOCKEY.key().identifier().getPath(), "Disc Jockey");
        add("entity." + MODID + ".villager." + ModVillagers.GLASSBLOWER.key().identifier().getPath(), "Glassblower");
        add("entity." + MODID + ".villager." + ModVillagers.RETIRED_TRADER.key().identifier().getPath(), "Retired Trader");
        add("entity." + MODID + ".villager." + ModVillagers.POTTER.key().identifier().getPath(), "Potter");
        add("entity." + MODID + ".villager." + ModVillagers.BAKER.key().identifier().getPath(), "Baker");
    }
}