package com.github.warrentode.todevillagers.datagen.models;

import com.github.warrentode.todevillagers.block.ModBlocks;
import com.github.warrentode.todevillagers.item.ModItems;
import com.google.gson.JsonObject;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Holder;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Optional;
import java.util.stream.Stream;

import static com.github.warrentode.todevillagers.TodeVillagers.MODID;

public class ModModelGen extends ModelProvider {
    private BlockModelGenerators blockModels;

    public ModModelGen(PackOutput output, String modid) {
        super(output, modid);
    }

    // translucent item model template
    private static final ModelTemplate TRANSLUCENT_FLAT_ITEM = new ModelTemplate(Optional.of(Identifier.withDefaultNamespace("item/generated")), Optional.empty(), TextureSlot.LAYER0) {
        @Override
        public @NotNull JsonObject createBaseTemplate(@NotNull Identifier target, @NotNull Map<TextureSlot, Material> slots) {
            JsonObject model = super.createBaseTemplate(target, slots);
            model.addProperty("render_type", "translucent");
            return model;
        }
    };

    @Override
    protected void registerModels(@NotNull BlockModelGenerators blockModels, @NotNull ItemModelGenerators itemModels) {
        this.blockModels = blockModels;

        //region blocks
        //region plates
        processPlateVariants(ModBlocks.PLATE_TERRACOTTA.get(), "minecraft", "block/terracotta");
        processPlateVariants(ModBlocks.PLATE_WHITE.get(), "minecraft", "block/white_terracotta");
        processPlateVariants(ModBlocks.PLATE_ORANGE.get(), "minecraft", "block/orange_terracotta");
        processPlateVariants(ModBlocks.PLATE_MAGENTA.get(), "minecraft", "block/magenta_terracotta");
        processPlateVariants(ModBlocks.PLATE_LIGHT_BLUE.get(), "minecraft", "block/light_blue_terracotta");
        processPlateVariants(ModBlocks.PLATE_YELLOW.get(), "minecraft", "block/yellow_terracotta");
        processPlateVariants(ModBlocks.PLATE_LIME.get(), "minecraft", "block/lime_terracotta");
        processPlateVariants(ModBlocks.PLATE_PINK.get(), "minecraft", "block/pink_terracotta");
        processPlateVariants(ModBlocks.PLATE_GRAY.get(), "minecraft", "block/gray_terracotta");
        processPlateVariants(ModBlocks.PLATE_LIGHT_GRAY.get(), "minecraft", "block/light_gray_terracotta");
        processPlateVariants(ModBlocks.PLATE_CYAN.get(), "minecraft", "block/cyan_terracotta");
        processPlateVariants(ModBlocks.PLATE_PURPLE.get(), "minecraft", "block/purple_terracotta");
        processPlateVariants(ModBlocks.PLATE_BLUE.get(), "minecraft", "block/blue_terracotta");
        processPlateVariants(ModBlocks.PLATE_BROWN.get(), "minecraft", "block/brown_terracotta");
        processPlateVariants(ModBlocks.PLATE_GREEN.get(), "minecraft", "block/green_terracotta");
        processPlateVariants(ModBlocks.PLATE_RED.get(), "minecraft", "block/red_terracotta");
        processPlateVariants(ModBlocks.PLATE_BLACK.get(), "minecraft", "block/black_terracotta");
        //endregion
        //region glazed plates
        processPlateVariants(ModBlocks.PLATE_GLAZED_WHITE.get(), MODID, "block/plate_glazed_white");
        processPlateVariants(ModBlocks.PLATE_GLAZED_ORANGE.get(), MODID, "block/plate_glazed_orange");
        processPlateVariants(ModBlocks.PLATE_GLAZED_MAGENTA.get(), MODID, "block/plate_glazed_magenta");
        processPlateVariants(ModBlocks.PLATE_GLAZED_LIGHT_BLUE.get(), MODID, "block/plate_glazed_light_blue");
        processPlateVariants(ModBlocks.PLATE_GLAZED_YELLOW.get(), MODID, "block/plate_glazed_yellow");
        processPlateVariants(ModBlocks.PLATE_GLAZED_LIME.get(), MODID, "block/plate_glazed_lime");
        processPlateVariants(ModBlocks.PLATE_GLAZED_PINK.get(), MODID, "block/plate_glazed_pink");
        processPlateVariants(ModBlocks.PLATE_GLAZED_GRAY.get(), MODID, "block/plate_glazed_gray");
        processPlateVariants(ModBlocks.PLATE_GLAZED_LIGHT_GRAY.get(), MODID, "block/plate_glazed_light_gray");
        processPlateVariants(ModBlocks.PLATE_GLAZED_CYAN.get(), MODID, "block/plate_glazed_cyan");
        processPlateVariants(ModBlocks.PLATE_GLAZED_PURPLE.get(), MODID, "block/plate_glazed_purple");
        processPlateVariants(ModBlocks.PLATE_GLAZED_BLUE.get(), MODID, "block/plate_glazed_blue");
        processPlateVariants(ModBlocks.PLATE_GLAZED_BROWN.get(), MODID, "block/plate_glazed_brown");
        processPlateVariants(ModBlocks.PLATE_GLAZED_GREEN.get(), MODID, "block/plate_glazed_green");
        processPlateVariants(ModBlocks.PLATE_GLAZED_RED.get(), MODID, "block/plate_glazed_red");
        processPlateVariants(ModBlocks.PLATE_GLAZED_BLACK.get(), MODID, "block/plate_glazed_black");
        //endregion
        //region vases
        processVaseVariants(ModBlocks.VASE_RAW.get(), "minecraft", "block/clay");
        processVaseVariants(ModBlocks.VASE_TERRACOTTA.get(), "minecraft", "block/terracotta");
        processVaseVariants(ModBlocks.VASE_WHITE.get(), "minecraft", "block/white_terracotta");
        processVaseVariants(ModBlocks.VASE_ORANGE.get(), "minecraft", "block/orange_terracotta");
        processVaseVariants(ModBlocks.VASE_MAGENTA.get(), "minecraft", "block/magenta_terracotta");
        processVaseVariants(ModBlocks.VASE_LIGHT_BLUE.get(), "minecraft", "block/light_blue_terracotta");
        processVaseVariants(ModBlocks.VASE_YELLOW.get(), "minecraft", "block/yellow_terracotta");
        processVaseVariants(ModBlocks.VASE_LIME.get(), "minecraft", "block/lime_terracotta");
        processVaseVariants(ModBlocks.VASE_PINK.get(), "minecraft", "block/pink_terracotta");
        processVaseVariants(ModBlocks.VASE_GRAY.get(), "minecraft", "block/gray_terracotta");
        processVaseVariants(ModBlocks.VASE_LIGHT_GRAY.get(), "minecraft", "block/light_gray_terracotta");
        processVaseVariants(ModBlocks.VASE_CYAN.get(), "minecraft", "block/cyan_terracotta");
        processVaseVariants(ModBlocks.VASE_PURPLE.get(), "minecraft", "block/purple_terracotta");
        processVaseVariants(ModBlocks.VASE_BLUE.get(), "minecraft", "block/blue_terracotta");
        processVaseVariants(ModBlocks.VASE_BROWN.get(), "minecraft", "block/brown_terracotta");
        processVaseVariants(ModBlocks.VASE_GREEN.get(), "minecraft", "block/green_terracotta");
        processVaseVariants(ModBlocks.VASE_RED.get(), "minecraft", "block/red_terracotta");
        processVaseVariants(ModBlocks.VASE_BLACK.get(), "minecraft", "block/black_terracotta");
        //endregion
        //region glazed vases
        processVaseVariants(ModBlocks.VASE_GLAZED_WHITE.get(), MODID, "block/plate_glazed_white");
        processVaseVariants(ModBlocks.VASE_GLAZED_ORANGE.get(), MODID, "block/plate_glazed_orange");
        processVaseVariants(ModBlocks.VASE_GLAZED_MAGENTA.get(), MODID, "block/plate_glazed_magenta");
        processVaseVariants(ModBlocks.VASE_GLAZED_LIGHT_BLUE.get(), MODID, "block/plate_glazed_light_blue");
        processVaseVariants(ModBlocks.VASE_GLAZED_YELLOW.get(), MODID, "block/plate_glazed_yellow");
        processVaseVariants(ModBlocks.VASE_GLAZED_LIME.get(), MODID, "block/plate_glazed_lime");
        processVaseVariants(ModBlocks.VASE_GLAZED_PINK.get(), MODID, "block/plate_glazed_pink");
        processVaseVariants(ModBlocks.VASE_GLAZED_GRAY.get(), MODID, "block/plate_glazed_gray");
        processVaseVariants(ModBlocks.VASE_GLAZED_LIGHT_GRAY.get(), MODID, "block/plate_glazed_light_gray");
        processVaseVariants(ModBlocks.VASE_GLAZED_CYAN.get(), MODID, "block/plate_glazed_cyan");
        processVaseVariants(ModBlocks.VASE_GLAZED_PURPLE.get(), MODID, "block/plate_glazed_purple");
        processVaseVariants(ModBlocks.VASE_GLAZED_BLUE.get(), MODID, "block/plate_glazed_blue");
        processVaseVariants(ModBlocks.VASE_GLAZED_BROWN.get(), MODID, "block/plate_glazed_brown");
        processVaseVariants(ModBlocks.VASE_GLAZED_GREEN.get(), MODID, "block/plate_glazed_green");
        processVaseVariants(ModBlocks.VASE_GLAZED_RED.get(), MODID, "block/plate_glazed_red");
        processVaseVariants(ModBlocks.VASE_GLAZED_BLACK.get(), MODID, "block/plate_glazed_black");
        //endregion
        //region jars
        processJarVariants(ModBlocks.JAR_RAW.get(), "minecraft", "block/clay");
        processJarVariants(ModBlocks.JAR_TERRACOTTA.get(), "minecraft", "block/terracotta");
        processJarVariants(ModBlocks.JAR_WHITE.get(), "minecraft", "block/white_terracotta");
        processJarVariants(ModBlocks.JAR_ORANGE.get(), "minecraft", "block/orange_terracotta");
        processJarVariants(ModBlocks.JAR_MAGENTA.get(), "minecraft", "block/magenta_terracotta");
        processJarVariants(ModBlocks.JAR_LIGHT_BLUE.get(), "minecraft", "block/light_blue_terracotta");
        processJarVariants(ModBlocks.JAR_YELLOW.get(), "minecraft", "block/yellow_terracotta");
        processJarVariants(ModBlocks.JAR_LIME.get(), "minecraft", "block/lime_terracotta");
        processJarVariants(ModBlocks.JAR_PINK.get(), "minecraft", "block/pink_terracotta");
        processJarVariants(ModBlocks.JAR_GRAY.get(), "minecraft", "block/gray_terracotta");
        processJarVariants(ModBlocks.JAR_LIGHT_GRAY.get(), "minecraft", "block/light_gray_terracotta");
        processJarVariants(ModBlocks.JAR_CYAN.get(), "minecraft", "block/cyan_terracotta");
        processJarVariants(ModBlocks.JAR_PURPLE.get(), "minecraft", "block/purple_terracotta");
        processJarVariants(ModBlocks.JAR_BLUE.get(), "minecraft", "block/blue_terracotta");
        processJarVariants(ModBlocks.JAR_BROWN.get(), "minecraft", "block/brown_terracotta");
        processJarVariants(ModBlocks.JAR_GREEN.get(), "minecraft", "block/green_terracotta");
        processJarVariants(ModBlocks.JAR_RED.get(), "minecraft", "block/red_terracotta");
        processJarVariants(ModBlocks.JAR_BLACK.get(), "minecraft", "block/black_terracotta");
        //endregion
        //region glazed jars
        processJarVariants(ModBlocks.JAR_GLAZED_WHITE.get(), MODID, "block/plate_glazed_white");
        processJarVariants(ModBlocks.JAR_GLAZED_ORANGE.get(), MODID, "block/plate_glazed_orange");
        processJarVariants(ModBlocks.JAR_GLAZED_MAGENTA.get(), MODID, "block/plate_glazed_magenta");
        processJarVariants(ModBlocks.JAR_GLAZED_LIGHT_BLUE.get(), MODID, "block/plate_glazed_light_blue");
        processJarVariants(ModBlocks.JAR_GLAZED_YELLOW.get(), MODID, "block/plate_glazed_yellow");
        processJarVariants(ModBlocks.JAR_GLAZED_LIME.get(), MODID, "block/plate_glazed_lime");
        processJarVariants(ModBlocks.JAR_GLAZED_PINK.get(), MODID, "block/plate_glazed_pink");
        processJarVariants(ModBlocks.JAR_GLAZED_GRAY.get(), MODID, "block/plate_glazed_gray");
        processJarVariants(ModBlocks.JAR_GLAZED_LIGHT_GRAY.get(), MODID, "block/plate_glazed_light_gray");
        processJarVariants(ModBlocks.JAR_GLAZED_CYAN.get(), MODID, "block/plate_glazed_cyan");
        processJarVariants(ModBlocks.JAR_GLAZED_PURPLE.get(), MODID, "block/plate_glazed_purple");
        processJarVariants(ModBlocks.JAR_GLAZED_BLUE.get(), MODID, "block/plate_glazed_blue");
        processJarVariants(ModBlocks.JAR_GLAZED_BROWN.get(), MODID, "block/plate_glazed_brown");
        processJarVariants(ModBlocks.JAR_GLAZED_GREEN.get(), MODID, "block/plate_glazed_green");
        processJarVariants(ModBlocks.JAR_GLAZED_RED.get(), MODID, "block/plate_glazed_red");
        processJarVariants(ModBlocks.JAR_GLAZED_BLACK.get(), MODID, "block/plate_glazed_black");
        //endregion
        //region glass jars
        processJarVariants(ModBlocks.JAR_GLASS.get(), "minecraft", "block/glass");
        //endregion
        //region stained glass jars
        processJarVariants(ModBlocks.JAR_GLASS_WHITE.get(), "minecraft", "block/white_stained_glass");
        processJarVariants(ModBlocks.JAR_GLASS_ORANGE.get(), "minecraft", "block/orange_stained_glass");
        processJarVariants(ModBlocks.JAR_GLASS_MAGENTA.get(), "minecraft", "block/magenta_stained_glass");
        processJarVariants(ModBlocks.JAR_GLASS_LIGHT_BLUE.get(), "minecraft", "block/light_blue_stained_glass");
        processJarVariants(ModBlocks.JAR_GLASS_YELLOW.get(), "minecraft", "block/yellow_stained_glass");
        processJarVariants(ModBlocks.JAR_GLASS_LIME.get(), "minecraft", "block/lime_stained_glass");
        processJarVariants(ModBlocks.JAR_GLASS_PINK.get(), "minecraft", "block/pink_stained_glass");
        processJarVariants(ModBlocks.JAR_GLASS_GRAY.get(), "minecraft", "block/gray_stained_glass");
        processJarVariants(ModBlocks.JAR_GLASS_LIGHT_GRAY.get(), "minecraft", "block/light_gray_stained_glass");
        processJarVariants(ModBlocks.JAR_GLASS_CYAN.get(), "minecraft", "block/cyan_stained_glass");
        processJarVariants(ModBlocks.JAR_GLASS_PURPLE.get(), "minecraft", "block/purple_stained_glass");
        processJarVariants(ModBlocks.JAR_GLASS_BLUE.get(), "minecraft", "block/blue_stained_glass");
        processJarVariants(ModBlocks.JAR_GLASS_BROWN.get(), "minecraft", "block/brown_stained_glass");
        processJarVariants(ModBlocks.JAR_GLASS_GREEN.get(), "minecraft", "block/green_stained_glass");
        processJarVariants(ModBlocks.JAR_GLASS_RED.get(), "minecraft", "block/red_stained_glass");
        processJarVariants(ModBlocks.JAR_GLASS_BLACK.get(), "minecraft", "block/black_stained_glass");
        processJarVariants(ModBlocks.JAR_GLASS_TINTED.get(), "minecraft", "block/tinted_glass");
        //endregion
        //region mod glass jars
        processJarVariants(ModBlocks.JAR_GLASS_REINFORCED.get(), MODID, "block/reinforced_glass");
        processJarVariants(ModBlocks.JAR_GLASS_REDSTONE_INFUSED.get(), MODID, "block/redstone_infused_glass");
        processJarVariants(ModBlocks.JAR_GLASS_GLOWING.get(), MODID, "block/glowing_glass");
        processJarVariants(ModBlocks.JAR_GLASS_SHIFTING.get(), MODID, "block/shifting_glass");
        //endregion
        //endregion
        //region items
        //region flat models
        itemModels.generateFlatItem(ModItems.CERAMIC_CHIP.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CERAMIC_HELMET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CERAMIC_CHESPLATE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CERAMIC_LEGGINGS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CERAMIC_BOOTS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CHAKRA_DREAM_MUSIC_DISC.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CHISEL_IRON.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CRUSHED_GLASS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.GLASSBLOWER_SHEARS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.KNIFE_CERAMIC.get(), ModelTemplates.FLAT_ITEM);

        itemModels.generateFlatItem(ModBlocks.GLOWING_GLASS_DOOR.asItem(), TRANSLUCENT_FLAT_ITEM);
        itemModels.generateFlatItem(ModBlocks.REINFORCED_GLASS_DOOR.asItem(), TRANSLUCENT_FLAT_ITEM);
        itemModels.generateFlatItem(ModBlocks.SHIFTING_GLASS_DOOR.asItem(), TRANSLUCENT_FLAT_ITEM);
        itemModels.generateFlatItem(ModBlocks.TINTED_GLASS_DOOR.asItem(), TRANSLUCENT_FLAT_ITEM);
        //endregion
        //region glass pane item models
        blockModels.registerSimpleItemModel(
                ModBlocks.GLOWING_GLASS_PANE.asItem(),
                blockModels.createFlatItemModelWithBlockTexture(
                        ModBlocks.GLOWING_GLASS_PANE.asItem(),
                        ModBlocks.GLOWING_GLASS.get()
                )
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.REINFORCED_GLASS_PANE.asItem(),
                blockModels.createFlatItemModelWithBlockTexture(
                        ModBlocks.REINFORCED_GLASS_PANE.asItem(),
                        ModBlocks.REINFORCED_GLASS.get()
                )
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.SHIFTING_GLASS_PANE.asItem(),
                blockModels.createFlatItemModelWithBlockTexture(
                        ModBlocks.SHIFTING_GLASS_PANE.asItem(),
                        ModBlocks.SHIFTING_GLASS.get()
                )
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.TINTED_GLASS_PANE.asItem(),
                blockModels.createFlatItemModelWithBlockTexture(
                        ModBlocks.TINTED_GLASS_PANE.asItem(),
                        Blocks.TINTED_GLASS
                )
        );
        //endregion
        //region block item models
        blockModels.registerSimpleItemModel(
                ModBlocks.CERAMICS_TABLE.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.CERAMICS_TABLE.get(), "_off")
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.GLASS_KILN_BLOCK.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.GLASS_KILN_BLOCK.get(), "_on")
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.GLOWING_GLASS.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.GLOWING_GLASS.get())
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.GLOWING_GLASS_BUTTON.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.GLOWING_GLASS_BUTTON.get(), "_inventory")
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.GLOWING_GLASS_FENCE.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.GLOWING_GLASS_FENCE.get(), "_inventory")
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.GLOWING_GLASS_FENCE_GATE.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.GLOWING_GLASS_FENCE_GATE.get())
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.GLOWING_GLASS_PRESSURE_PLATE.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.GLOWING_GLASS_PRESSURE_PLATE.get())
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.GLOWING_GLASS_SLAB.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.GLOWING_GLASS_SLAB.get())
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.GLOWING_GLASS_STAIRS.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.GLOWING_GLASS_STAIRS.get())
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.GLOWING_GLASS_TRAPDOOR.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.GLOWING_GLASS_TRAPDOOR.get(), "_bottom")
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.GLOWING_GLASS_WALL.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.GLOWING_GLASS_WALL.get(), "_inventory")
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.REDSTONE_INFUSED_GLASS.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.REDSTONE_INFUSED_GLASS.get())
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.REINFORCED_GLASS.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.REINFORCED_GLASS.get())
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.REINFORCED_GLASS_BUTTON.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.REINFORCED_GLASS_BUTTON.get(), "_inventory")
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.REINFORCED_GLASS_FENCE.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.REINFORCED_GLASS_FENCE.get(), "_inventory")
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.REINFORCED_GLASS_FENCE_GATE.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.REINFORCED_GLASS_FENCE_GATE.get())
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.REINFORCED_GLASS_PRESSURE_PLATE.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.REINFORCED_GLASS_PRESSURE_PLATE.get())
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.REINFORCED_GLASS_SLAB.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.REINFORCED_GLASS_SLAB.get())
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.REINFORCED_GLASS_STAIRS.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.REINFORCED_GLASS_STAIRS.get())
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.REINFORCED_GLASS_TRAPDOOR.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.REINFORCED_GLASS_TRAPDOOR.get(), "_bottom")
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.REINFORCED_GLASS_WALL.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.REINFORCED_GLASS_WALL.get(), "_inventory")
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.SHIFTING_GLASS.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.SHIFTING_GLASS.get())
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.SHIFTING_GLASS_BUTTON.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.SHIFTING_GLASS_BUTTON.get(), "_inventory")
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.SHIFTING_GLASS_FENCE.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.SHIFTING_GLASS_FENCE.get(), "_inventory")
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.SHIFTING_GLASS_FENCE_GATE.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.SHIFTING_GLASS_FENCE_GATE.get())
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.SHIFTING_GLASS_PRESSURE_PLATE.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.SHIFTING_GLASS_PRESSURE_PLATE.get())
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.SHIFTING_GLASS_SLAB.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.SHIFTING_GLASS_SLAB.get())
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.SHIFTING_GLASS_STAIRS.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.SHIFTING_GLASS_STAIRS.get())
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.SHIFTING_GLASS_TRAPDOOR.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.SHIFTING_GLASS_TRAPDOOR.get(), "_bottom")
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.SHIFTING_GLASS_WALL.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.SHIFTING_GLASS_WALL.get(), "_inventory")
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.TINTED_GLASS_BUTTON.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.TINTED_GLASS_BUTTON.get(), "_inventory")
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.TINTED_GLASS_FENCE.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.TINTED_GLASS_FENCE.get(), "_inventory")
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.TINTED_GLASS_FENCE_GATE.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.TINTED_GLASS_FENCE_GATE.get())
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.TINTED_GLASS_PRESSURE_PLATE.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.TINTED_GLASS_PRESSURE_PLATE.get())
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.TINTED_GLASS_SLAB.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.TINTED_GLASS_SLAB.get())
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.TINTED_GLASS_STAIRS.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.TINTED_GLASS_STAIRS.get())
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.TINTED_GLASS_TRAPDOOR.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.TINTED_GLASS_TRAPDOOR.get(), "_bottom")
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.TINTED_GLASS_WALL.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.TINTED_GLASS_WALL.get(), "_inventory")
        );
        blockModels.registerSimpleItemModel(
                ModBlocks.WHEEL_CART.get(),
                ModelLocationUtils.getModelLocation(ModBlocks.WHEEL_CART.get())
        );
        //endregion
        //region blockbench models
        itemModels.declareCustomModelItem(ModItems.GLASSBLOWING_PIPE.get());
        itemModels.declareCustomModelItem(ModItems.MARVER.get());
        //endregion
        //endregion
    }

    // process variants
    @SuppressWarnings("SameParameterValue")
    protected void processJarVariants(Block result, String modid, String path) {
        oneTextureVariant(result, MODID + ":" + "block/jar_block", modid, path);
    }

    @SuppressWarnings("SameParameterValue")
    protected void processVaseVariants(Block result, String modid1, String path1) {
        twoTextureVariant(result, MODID + ":" + "block/vase_block", modid1, path1, "minecraft", "block/rooted_dirt");
    }

    @SuppressWarnings("SameParameterValue")
    protected void processPlateVariants(Block result, String modid, String path) {
        oneTextureVariant(result, MODID + ":" + "block/plate_block", modid, path);
    }

    // texture variants
    @SuppressWarnings("SameParameterValue")
    protected void twoTextureVariant(Block result, String parent, String modid1, String path1, String modid2, String path2) {
        ModelTemplate template = new ModelTemplate(
                Optional.of(Identifier.parse(parent)),
                Optional.empty(),
                TEXTURE_1,
                TEXTURE_2,
                TextureSlot.PARTICLE
        );

        Material texture1 = new Material(Identifier.fromNamespaceAndPath(modid1, path1));
        Material texture2 = new Material(Identifier.fromNamespaceAndPath(modid2, path2));

        TexturedModel.Provider model = TexturedModel.createDefault(
                block -> new TextureMapping()
                        .put(TEXTURE_1, texture1)
                        .put(TEXTURE_2, texture2)
                        .put(TextureSlot.PARTICLE, texture1),
                template
        );

        blockModels.createRotatedVariantBlock(result, model);
    }

    @SuppressWarnings("SameParameterValue")
    protected void oneTextureVariant(Block result, String parent, String modid, String path) {
        ModelTemplate template = new ModelTemplate(
                Optional.of(Identifier.parse(parent)),
                Optional.empty(),
                TEXTURE_1,
                TextureSlot.PARTICLE
        );

        Material texture = new Material(Identifier.fromNamespaceAndPath(modid, path));

        TexturedModel.Provider model = TexturedModel.createDefault(
                block -> new TextureMapping()
                        .put(TEXTURE_1, texture)
                        .put(TextureSlot.PARTICLE, texture),
                template
        );

        blockModels.createRotatedVariantBlock(result, model);
    }

    private static final TextureSlot TEXTURE_1 = TextureSlot.create("1");
    private static final TextureSlot TEXTURE_2 = TextureSlot.create("2");

    @Override
    protected @NotNull Stream<? extends Holder<Block>> getKnownBlocks() {
        return Stream.of(
                ModBlocks.PLATE_TERRACOTTA,
                ModBlocks.PLATE_WHITE,
                ModBlocks.PLATE_ORANGE,
                ModBlocks.PLATE_MAGENTA,
                ModBlocks.PLATE_LIGHT_BLUE,
                ModBlocks.PLATE_YELLOW,
                ModBlocks.PLATE_LIME,
                ModBlocks.PLATE_PINK,
                ModBlocks.PLATE_GRAY,
                ModBlocks.PLATE_LIGHT_GRAY,
                ModBlocks.PLATE_CYAN,
                ModBlocks.PLATE_PURPLE,
                ModBlocks.PLATE_BLUE,
                ModBlocks.PLATE_BROWN,
                ModBlocks.PLATE_GREEN,
                ModBlocks.PLATE_RED,
                ModBlocks.PLATE_BLACK,
                ModBlocks.PLATE_GLAZED_WHITE,
                ModBlocks.PLATE_GLAZED_ORANGE,
                ModBlocks.PLATE_GLAZED_MAGENTA,
                ModBlocks.PLATE_GLAZED_LIGHT_BLUE,
                ModBlocks.PLATE_GLAZED_YELLOW,
                ModBlocks.PLATE_GLAZED_LIME,
                ModBlocks.PLATE_GLAZED_PINK,
                ModBlocks.PLATE_GLAZED_GRAY,
                ModBlocks.PLATE_GLAZED_LIGHT_GRAY,
                ModBlocks.PLATE_GLAZED_CYAN,
                ModBlocks.PLATE_GLAZED_PURPLE,
                ModBlocks.PLATE_GLAZED_BLUE,
                ModBlocks.PLATE_GLAZED_BROWN,
                ModBlocks.PLATE_GLAZED_GREEN,
                ModBlocks.PLATE_GLAZED_RED,
                ModBlocks.PLATE_GLAZED_BLACK,
                ModBlocks.VASE_RAW,
                ModBlocks.VASE_TERRACOTTA,
                ModBlocks.VASE_WHITE,
                ModBlocks.VASE_ORANGE,
                ModBlocks.VASE_MAGENTA,
                ModBlocks.VASE_LIGHT_BLUE,
                ModBlocks.VASE_YELLOW,
                ModBlocks.VASE_LIME,
                ModBlocks.VASE_PINK,
                ModBlocks.VASE_GRAY,
                ModBlocks.VASE_LIGHT_GRAY,
                ModBlocks.VASE_CYAN,
                ModBlocks.VASE_PURPLE,
                ModBlocks.VASE_BLUE,
                ModBlocks.VASE_BROWN,
                ModBlocks.VASE_GREEN,
                ModBlocks.VASE_RED,
                ModBlocks.VASE_BLACK,
                ModBlocks.VASE_GLAZED_WHITE,
                ModBlocks.VASE_GLAZED_ORANGE,
                ModBlocks.VASE_GLAZED_MAGENTA,
                ModBlocks.VASE_GLAZED_LIGHT_BLUE,
                ModBlocks.VASE_GLAZED_YELLOW,
                ModBlocks.VASE_GLAZED_LIME,
                ModBlocks.VASE_GLAZED_PINK,
                ModBlocks.VASE_GLAZED_GRAY,
                ModBlocks.VASE_GLAZED_LIGHT_GRAY,
                ModBlocks.VASE_GLAZED_CYAN,
                ModBlocks.VASE_GLAZED_PURPLE,
                ModBlocks.VASE_GLAZED_BLUE,
                ModBlocks.VASE_GLAZED_BROWN,
                ModBlocks.VASE_GLAZED_GREEN,
                ModBlocks.VASE_GLAZED_RED,
                ModBlocks.VASE_GLAZED_BLACK,
                ModBlocks.JAR_RAW,
                ModBlocks.JAR_TERRACOTTA,
                ModBlocks.JAR_WHITE,
                ModBlocks.JAR_ORANGE,
                ModBlocks.JAR_MAGENTA,
                ModBlocks.JAR_LIGHT_BLUE,
                ModBlocks.JAR_YELLOW,
                ModBlocks.JAR_LIME,
                ModBlocks.JAR_PINK,
                ModBlocks.JAR_GRAY,
                ModBlocks.JAR_LIGHT_GRAY,
                ModBlocks.JAR_CYAN,
                ModBlocks.JAR_PURPLE,
                ModBlocks.JAR_BLUE,
                ModBlocks.JAR_BROWN,
                ModBlocks.JAR_GREEN,
                ModBlocks.JAR_RED,
                ModBlocks.JAR_BLACK,
                ModBlocks.JAR_GLAZED_WHITE,
                ModBlocks.JAR_GLAZED_ORANGE,
                ModBlocks.JAR_GLAZED_MAGENTA,
                ModBlocks.JAR_GLAZED_LIGHT_BLUE,
                ModBlocks.JAR_GLAZED_YELLOW,
                ModBlocks.JAR_GLAZED_LIME,
                ModBlocks.JAR_GLAZED_PINK,
                ModBlocks.JAR_GLAZED_GRAY,
                ModBlocks.JAR_GLAZED_LIGHT_GRAY,
                ModBlocks.JAR_GLAZED_CYAN,
                ModBlocks.JAR_GLAZED_PURPLE,
                ModBlocks.JAR_GLAZED_BLUE,
                ModBlocks.JAR_GLAZED_BROWN,
                ModBlocks.JAR_GLAZED_GREEN,
                ModBlocks.JAR_GLAZED_RED,
                ModBlocks.JAR_GLAZED_BLACK,
                ModBlocks.JAR_GLASS,
                ModBlocks.JAR_GLASS_WHITE,
                ModBlocks.JAR_GLASS_ORANGE,
                ModBlocks.JAR_GLASS_MAGENTA,
                ModBlocks.JAR_GLASS_LIGHT_BLUE,
                ModBlocks.JAR_GLASS_YELLOW,
                ModBlocks.JAR_GLASS_LIME,
                ModBlocks.JAR_GLASS_PINK,
                ModBlocks.JAR_GLASS_GRAY,
                ModBlocks.JAR_GLASS_LIGHT_GRAY,
                ModBlocks.JAR_GLASS_CYAN,
                ModBlocks.JAR_GLASS_PURPLE,
                ModBlocks.JAR_GLASS_BLUE,
                ModBlocks.JAR_GLASS_BROWN,
                ModBlocks.JAR_GLASS_GREEN,
                ModBlocks.JAR_GLASS_RED,
                ModBlocks.JAR_GLASS_BLACK,
                ModBlocks.JAR_GLASS_TINTED,
                ModBlocks.JAR_GLASS_REINFORCED,
                ModBlocks.JAR_GLASS_REDSTONE_INFUSED,
                ModBlocks.JAR_GLASS_GLOWING,
                ModBlocks.JAR_GLASS_SHIFTING
        );
    }
}