package com.github.warrentode.todevillagers.datagen.recipes;

import com.github.warrentode.todevillagers.block.ModBlocks;
import com.github.warrentode.todevillagers.datagen.recipes.builder.GlassblowingRecipesBuilder;
import com.github.warrentode.todevillagers.item.ModItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;

import static com.github.warrentode.todevillagers.TodeVillagers.MODID;

public class GlassblowingRecipesGen extends RecipeProvider {
    public static final float DEFAULT_XP = 0.35F;
    public static final int DEFAULT_TIME = 100;

    public GlassblowingRecipesGen(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput, MODID);
    }

    @Override
    protected void buildRecipes() {
        register(this.output);
    }

    public void register(RecipeOutput output) {
        blowGlassRecipes(output);
        processJarRecipes(output);
    }

    private void blowGlassRecipes(RecipeOutput output) {
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.GLASS_BOTTLE, 1, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("bottle")
                .addIngredient(ModItems.CRUSHED_GLASS.get())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .setFolder("recycling")
                .unlockedBy("has_crushed_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CRUSHED_GLASS.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.GLASS_BOTTLE, 1, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("bottle")
                .addIngredient(Tags.BlockItems.GLASS_BLOCKS.item())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .setFolder("glass_work")
                .unlockedBy("has_glass", has(Tags.BlockItems.GLASS_BLOCKS.item()))
                .build(output);
        // colorless sand + dye for stained-glass
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS.white(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(Tags.BlockItems.SANDS_COLORLESS.item())
                .addIngredient(Items.DYE.white())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .setFolder("glass_work")
                .unlockedBy("has_dye_for_stained_glass", has(Tags.Items.DYES))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS.lightGray(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(Tags.BlockItems.SANDS_COLORLESS.item())
                .addIngredient(Items.DYE.lightGray())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .setFolder("glass_work")
                .unlockedBy("has_dye_for_stained_glass", has(Tags.Items.DYES))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS.gray(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(Tags.BlockItems.SANDS_COLORLESS.item())
                .addIngredient(Items.DYE.gray())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .setFolder("glass_work")
                .unlockedBy("has_dye_for_stained_glass", has(Tags.Items.DYES))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS.black(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(Tags.BlockItems.SANDS_COLORLESS.item())
                .addIngredient(Items.DYE.black())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .setFolder("glass_work")
                .unlockedBy("has_dye_for_stained_glass", has(Tags.Items.DYES))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS.brown(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(Tags.BlockItems.SANDS_COLORLESS.item())
                .addIngredient(Items.DYE.brown())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .setFolder("glass_work")
                .unlockedBy("has_dye_for_stained_glass", has(Tags.Items.DYES))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS.red(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(Tags.BlockItems.SANDS_COLORLESS.item())
                .addIngredient(Items.DYE.red())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .setFolder("glass_work")
                .unlockedBy("has_dye_for_stained_glass", has(Tags.Items.DYES))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS.orange(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(Tags.BlockItems.SANDS_COLORLESS.item())
                .addIngredient(Items.DYE.orange())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .setFolder("glass_work")
                .unlockedBy("has_dye_for_stained_glass", has(Tags.Items.DYES))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS.yellow(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(Tags.BlockItems.SANDS_COLORLESS.item())
                .addIngredient(Items.DYE.yellow())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .setFolder("glass_work")
                .unlockedBy("has_dye_for_stained_glass", has(Tags.Items.DYES))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS.lime(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(Tags.BlockItems.SANDS_COLORLESS.item())
                .addIngredient(Items.DYE.lime())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .setFolder("glass_work")
                .unlockedBy("has_dye_for_stained_glass", has(Tags.Items.DYES))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS.green(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(Tags.BlockItems.SANDS_COLORLESS.item())
                .addIngredient(Items.DYE.green())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .setFolder("glass_work")
                .unlockedBy("has_dye_for_stained_glass", has(Tags.Items.DYES))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS.cyan(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(Tags.BlockItems.SANDS_COLORLESS.item())
                .addIngredient(Items.DYE.cyan())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .setFolder("glass_work")
                .unlockedBy("has_dye_for_stained_glass", has(Tags.Items.DYES))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS.lightBlue(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(Tags.BlockItems.SANDS_COLORLESS.item())
                .addIngredient(Items.DYE.lightBlue())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .setFolder("glass_work")
                .unlockedBy("has_dye_for_stained_glass", has(Tags.Items.DYES))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS.blue(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(Tags.BlockItems.SANDS_COLORLESS.item())
                .addIngredient(Items.DYE.blue())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .setFolder("glass_work")
                .unlockedBy("has_dye_for_stained_glass", has(Tags.Items.DYES))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS.purple(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(Tags.BlockItems.SANDS_COLORLESS.item())
                .addIngredient(Items.DYE.purple())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .setFolder("glass_work")
                .unlockedBy("has_dye_for_stained_glass", has(Tags.Items.DYES))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS.magenta(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(Tags.BlockItems.SANDS_COLORLESS.item())
                .addIngredient(Items.DYE.magenta())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .setFolder("glass_work")
                .unlockedBy("has_dye_for_stained_glass", has(Tags.Items.DYES))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS.pink(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(Tags.BlockItems.SANDS_COLORLESS.item())
                .addIngredient(Items.DYE.pink())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .setFolder("glass_work")
                .unlockedBy("has_dye_for_stained_glass", has(Tags.Items.DYES))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS_PANE.white(), 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_pane")
                .addIngredient(Items.STAINED_GLASS.white())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .setFolder("glass_work")
                .unlockedBy("has_white_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Items.STAINED_GLASS.white()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS_PANE.lightGray(), 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_pane")
                .addIngredient(Items.STAINED_GLASS.lightGray())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .setFolder("glass_work")
                .unlockedBy("has_light_gray_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Items.STAINED_GLASS.lightGray()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS_PANE.gray(), 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_pane")
                .addIngredient(Items.STAINED_GLASS.gray())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .setFolder("glass_work")
                .unlockedBy("has_gray_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Items.STAINED_GLASS.gray()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS_PANE.black(), 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_pane")
                .addIngredient(Items.STAINED_GLASS.black())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .setFolder("glass_work")
                .unlockedBy("has_black_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Items.STAINED_GLASS.black()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS_PANE.brown(), 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_pane")
                .addIngredient(Items.STAINED_GLASS.brown())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .setFolder("glass_work")
                .unlockedBy("has_brown_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Items.STAINED_GLASS.brown()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS_PANE.red(), 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_pane")
                .addIngredient(Items.STAINED_GLASS.red())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .setFolder("glass_work")
                .unlockedBy("has_red_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Items.STAINED_GLASS.red()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS_PANE.orange(), 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_pane")
                .addIngredient(Items.STAINED_GLASS.orange())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .setFolder("glass_work")
                .unlockedBy("has_orange_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Items.STAINED_GLASS.orange()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS_PANE.yellow(), 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_pane")
                .addIngredient(Items.STAINED_GLASS.yellow())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .setFolder("glass_work")
                .unlockedBy("has_yellow_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Items.STAINED_GLASS.yellow()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS_PANE.lime(), 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_pane")
                .addIngredient(Items.STAINED_GLASS.lime())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .setFolder("glass_work")
                .unlockedBy("has_lime_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Items.STAINED_GLASS.lime()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS_PANE.green(), 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_pane")
                .addIngredient(Items.STAINED_GLASS.green())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .setFolder("glass_work")
                .unlockedBy("has_green_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Items.STAINED_GLASS.green()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS_PANE.cyan(), 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_pane")
                .addIngredient(Items.STAINED_GLASS.cyan())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .setFolder("glass_work")
                .unlockedBy("has_cyan_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Items.STAINED_GLASS.cyan()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS_PANE.lightBlue(), 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_pane")
                .addIngredient(Items.STAINED_GLASS.lightBlue())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .setFolder("glass_work")
                .unlockedBy("has_light_blue_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Items.STAINED_GLASS.lightBlue()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS_PANE.blue(), 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_pane")
                .addIngredient(Items.STAINED_GLASS.blue())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .setFolder("glass_work")
                .unlockedBy("has_blue_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Items.STAINED_GLASS.blue()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS_PANE.purple(), 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_pane")
                .addIngredient(Items.STAINED_GLASS.purple())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .setFolder("glass_work")
                .unlockedBy("has_purple_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Items.STAINED_GLASS.purple()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS_PANE.magenta(), 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_pane")
                .addIngredient(Items.STAINED_GLASS.magenta())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .setFolder("glass_work")
                .unlockedBy("has_magenta_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Items.STAINED_GLASS.magenta()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.STAINED_GLASS_PANE.pink(), 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_pane")
                .addIngredient(Items.STAINED_GLASS.pink())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .setFolder("glass_work")
                .unlockedBy("has_pink_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Items.STAINED_GLASS.pink()))
                .build(output);
        // red glass from red sand
        GlassblowingRecipesBuilder.glassblowingRecipe("red_stained_glass_alt", Items.STAINED_GLASS.red(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(Tags.BlockItems.SANDS_RED.item())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .setFolder("glass_work")
                .unlockedBy("has_red_sand_for_glass_block", has(Tags.BlockItems.SANDS_RED.item()))
                .build(output);
        // glass block recipes
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.GLASS, 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(Tags.BlockItems.SANDS_COLORLESS.item())
                .addIngredient(ModItems.MARVER.get())
                .setFolder("glass_work")
                .unlockedBy("has_sand", has(Tags.BlockItems.SANDS_COLORLESS.item()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.GLASS, 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(ModItems.CRUSHED_GLASS.get())
                .addIngredient(ModItems.MARVER.get())
                .setFolder("recycling")
                .unlockedBy("has_crushed_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CRUSHED_GLASS.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe("glass_alt", Items.GLASS, 1, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(Items.GLASS_BOTTLE)
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .setFolder("glass_work")
                .unlockedBy("has_glass_bottle", InventoryChangeTrigger.TriggerInstance.hasItems(Items.GLASS_BOTTLE))
                .build(output);
        // glowing glass block recipes
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.GLOWING_GLASS.get(), 1, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(ModItems.CRUSHED_GLASS.get())
                .addIngredient(Items.QUARTZ)
                .addIngredient(Items.GLOW_INK_SAC)
                .addIngredient(ModItems.MARVER.get())
                .setFolder("recycling")
                .unlockedBy("has_glow_ink", InventoryChangeTrigger.TriggerInstance.hasItems(Items.GLOW_INK_SAC))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe("glowing_glass_alt2", ModBlocks.GLOWING_GLASS.get(), 1, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(ModItems.CRUSHED_GLASS.get())
                .addIngredient(Items.QUARTZ)
                .addIngredient(Items.GLOWSTONE_DUST)
                .addIngredient(ModItems.MARVER.get())
                .setFolder("recycling")
                .unlockedBy("has_glowstone", InventoryChangeTrigger.TriggerInstance.hasItems(Items.GLOWSTONE_DUST))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.GLOWING_GLASS.get(), 1, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(Tags.BlockItems.SANDS_COLORLESS.item())
                .addIngredient(ModItems.MARVER.get())
                .addIngredient(Items.QUARTZ)
                .addIngredient(Items.GLOW_INK_SAC)
                .setFolder("glass_work")
                .unlockedBy("has_glow_ink", has(Items.GLOW_INK_SAC))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe("glowing_glass_alt1", ModBlocks.GLOWING_GLASS.get(), 1, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(Tags.BlockItems.SANDS_COLORLESS.item())
                .addIngredient(ModItems.MARVER.get())
                .addIngredient(Items.QUARTZ)
                .addIngredient(Items.GLOWSTONE_DUST)
                .setFolder("glass_work")
                .unlockedBy("has_glowstone_dust", has(Items.GLOWSTONE_DUST))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe("glowing_glass_alt2", ModBlocks.GLOWING_GLASS.get(), 1, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(ModBlocks.REINFORCED_GLASS.get())
                .addIngredient(Items.GLOW_INK_SAC)
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .addIngredient(ModItems.MARVER.get())
                .setFolder("glass_work")
                .unlockedBy("has_glow_ink", InventoryChangeTrigger.TriggerInstance.hasItems(Items.GLOW_INK_SAC))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe("glowing_glass_alt3", ModBlocks.GLOWING_GLASS.get(), 1, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(ModBlocks.REINFORCED_GLASS.get())
                .addIngredient(Items.GLOWSTONE_DUST)
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .addIngredient(ModItems.MARVER.get())
                .setFolder("glass_work")
                .unlockedBy("has_glowstone", InventoryChangeTrigger.TriggerInstance.hasItems(Items.GLOWSTONE_DUST))
                .build(output);
        // redstone infused glass block recipes
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.REDSTONE_INFUSED_GLASS.get(), 1, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(ModItems.CRUSHED_GLASS.get())
                .addIngredient(ModItems.MARVER.get())
                .addIngredient(Items.QUARTZ)
                .addIngredient(Items.REDSTONE)
                .setFolder("recycling")
                .unlockedBy("has_crushed_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CRUSHED_GLASS.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.REDSTONE_INFUSED_GLASS.get(), 1, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(Tags.BlockItems.SANDS_COLORLESS.item())
                .addIngredient(ModItems.MARVER.get())
                .addIngredient(Items.QUARTZ)
                .addIngredient(Items.REDSTONE)
                .setFolder("glass_work")
                .unlockedBy("has_redstone", has(Items.REDSTONE))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe("redstone_infused_alt", ModBlocks.REDSTONE_INFUSED_GLASS.get(), 1, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(ModBlocks.REINFORCED_GLASS.get())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .addIngredient(ModItems.MARVER.get())
                .addIngredient(Items.REDSTONE)
                .setFolder("glass_work")
                .unlockedBy("has_redstone", InventoryChangeTrigger.TriggerInstance.hasItems(Items.REDSTONE))
                .build(output);
        // tinted glass block recipes
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Blocks.TINTED_GLASS, 1, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(Tags.BlockItems.SANDS_COLORLESS.item())
                .addIngredient(Items.AMETHYST_SHARD)
                .addIngredient(Items.AMETHYST_SHARD)
                .addIngredient(ModItems.MARVER.get())
                .setFolder("glass_work")
                .unlockedBy("has_amethyst", has(Items.AMETHYST_SHARD))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Blocks.TINTED_GLASS, 1, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(ModItems.CRUSHED_GLASS.get())
                .addIngredient(Items.AMETHYST_SHARD)
                .addIngredient(Items.AMETHYST_SHARD)
                .addIngredient(ModItems.MARVER.get())
                .setFolder("recycling")
                .unlockedBy("has_crushed_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CRUSHED_GLASS.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe("tinted_glass_alt", Blocks.TINTED_GLASS, 1, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(ModBlocks.REINFORCED_GLASS.get())
                .addIngredient(Items.AMETHYST_SHARD)
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .setFolder("glass_work")
                .unlockedBy("has_reinforced_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.REINFORCED_GLASS.get()))
                .build(output);
        // shifting glass block recipes
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.SHIFTING_GLASS.get(), 1, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(Tags.BlockItems.SANDS_COLORLESS.item())
                .addIngredient(Items.QUARTZ)
                .addIngredient(Items.PRISMARINE_CRYSTALS)
                .addIngredient(ModItems.MARVER.get())
                .setFolder("glass_work")
                .unlockedBy("has_prismarine_crystals", has(Items.PRISMARINE_CRYSTALS))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.SHIFTING_GLASS.get(), 1, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(ModItems.CRUSHED_GLASS.get())
                .addIngredient(Items.QUARTZ)
                .addIngredient(Items.PRISMARINE_CRYSTALS)
                .addIngredient(ModItems.MARVER.get())
                .setFolder("recycling")
                .unlockedBy("has_crushed_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CRUSHED_GLASS.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe("shifting_glass_alt", ModBlocks.SHIFTING_GLASS.get(), 1, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(ModBlocks.REINFORCED_GLASS.get())
                .addIngredient(Items.PRISMARINE_CRYSTALS)
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .addIngredient(ModItems.MARVER.get())
                .setFolder("glass_work")
                .unlockedBy("has_prismarine_crystals", has(Items.PRISMARINE_CRYSTALS))
                .build(output);
        // reinforced glass block recipes
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.REINFORCED_GLASS.get(), 1, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(Tags.BlockItems.SANDS_COLORLESS.item())
                .addIngredient(Items.QUARTZ)
                .addIngredient(ModItems.MARVER.get())
                .setFolder("glass_work")
                .unlockedBy("has_quartz", has(Items.QUARTZ))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.REINFORCED_GLASS.get(), 1, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_block")
                .addIngredient(ModItems.CRUSHED_GLASS.get())
                .addIngredient(Items.QUARTZ)
                .addIngredient(ModItems.MARVER.get())
                .setFolder("recycling")
                .unlockedBy("has_crushed_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CRUSHED_GLASS.get()))
                .build(output);

        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.GLOWING_GLASS_BUTTON.get(), 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_button")
                .addIngredient(ModBlocks.GLOWING_GLASS_SLAB.get())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .setFolder("glass_work")
                .unlockedBy("has_glowing_glass_slab", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.GLOWING_GLASS_SLAB.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.REINFORCED_GLASS_BUTTON.get(), 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_button")
                .addIngredient(ModBlocks.REINFORCED_GLASS_SLAB.get())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .setFolder("glass_work")
                .unlockedBy("has_reinforced_glass_slab", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.REINFORCED_GLASS_SLAB.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.SHIFTING_GLASS_BUTTON.get(), 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_button")
                .addIngredient(ModBlocks.SHIFTING_GLASS_SLAB.get())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .setFolder("glass_work")
                .unlockedBy("has_shifting_glass_slab", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.SHIFTING_GLASS_SLAB.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.TINTED_GLASS_BUTTON.get(), 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_button")
                .addIngredient(ModBlocks.TINTED_GLASS_SLAB.get())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .setFolder("glass_work")
                .unlockedBy("has_tinted_glass_slab", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.TINTED_GLASS_SLAB.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.GLOWING_GLASS_DOOR.get(), 1, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_door")
                .addIngredient(ModBlocks.GLOWING_GLASS.get())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .addIngredient(ModItems.MARVER.get())
                .setFolder("glass_work")
                .unlockedBy("has_glowing_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.GLOWING_GLASS.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.REINFORCED_GLASS_DOOR.get(), 1, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_door")
                .addIngredient(ModBlocks.REINFORCED_GLASS.get())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .addIngredient(ModItems.MARVER.get())
                .setFolder("glass_work")
                .unlockedBy("has_reinforced_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.REINFORCED_GLASS.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.SHIFTING_GLASS_DOOR.get(), 1, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_door")
                .addIngredient(ModBlocks.SHIFTING_GLASS.get())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .addIngredient(ModItems.MARVER.get())
                .setFolder("glass_work")
                .unlockedBy("has_shifting_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.SHIFTING_GLASS.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.TINTED_GLASS_DOOR.get(), 1, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_door")
                .addIngredient(Blocks.TINTED_GLASS)
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .addIngredient(ModItems.MARVER.get())
                .setFolder("glass_work")
                .unlockedBy("has_tinted_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Blocks.TINTED_GLASS))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.GLOWING_GLASS_STAIRS.get(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_stairs")
                .addIngredient(ModBlocks.GLOWING_GLASS.get())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .addIngredient(ModItems.MARVER.get())
                .setFolder("glass_work")
                .unlockedBy("has_glowing_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.GLOWING_GLASS.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.REINFORCED_GLASS_STAIRS.get(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_stairs")
                .addIngredient(ModBlocks.REINFORCED_GLASS.get())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .addIngredient(ModItems.MARVER.get())
                .setFolder("glass_work")
                .unlockedBy("has_reinforced_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.REINFORCED_GLASS.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.SHIFTING_GLASS_STAIRS.get(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_stairs")
                .addIngredient(ModBlocks.SHIFTING_GLASS.get())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .addIngredient(ModItems.MARVER.get())
                .setFolder("glass_work")
                .unlockedBy("has_shifting_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.SHIFTING_GLASS.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.TINTED_GLASS_STAIRS.get(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_stairs")
                .addIngredient(Blocks.TINTED_GLASS)
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .addIngredient(ModItems.MARVER.get())
                .setFolder("glass_work")
                .unlockedBy("has_tinted_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Blocks.TINTED_GLASS))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.GLOWING_GLASS_WALL.get(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_wall")
                .addIngredient(ModBlocks.GLOWING_GLASS.get())
                .addIngredient(ModBlocks.GLOWING_GLASS.get())
                .addIngredient(ModItems.MARVER.get())
                .setFolder("glass_work")
                .unlockedBy("has_glowing_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.GLOWING_GLASS.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.REINFORCED_GLASS_WALL.get(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_wall")
                .addIngredient(ModBlocks.REINFORCED_GLASS.get())
                .addIngredient(ModBlocks.REINFORCED_GLASS.get())
                .addIngredient(ModItems.MARVER.get())
                .setFolder("glass_work")
                .unlockedBy("has_reinforced_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.REINFORCED_GLASS.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.SHIFTING_GLASS_WALL.get(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_wall")
                .addIngredient(ModBlocks.SHIFTING_GLASS.get())
                .addIngredient(ModBlocks.SHIFTING_GLASS.get())
                .addIngredient(ModItems.MARVER.get())
                .setFolder("glass_work")
                .unlockedBy("has_shifting_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.SHIFTING_GLASS.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.TINTED_GLASS_WALL.get(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_wall")
                .addIngredient(Blocks.TINTED_GLASS)
                .addIngredient(Blocks.TINTED_GLASS)
                .addIngredient(ModItems.MARVER.get())
                .setFolder("glass_work")
                .unlockedBy("has_tinted_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Blocks.TINTED_GLASS))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, Items.GLASS_PANE, 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_pane")
                .addIngredient(Items.GLASS)
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .setFolder("glass_work")
                .unlockedBy("has_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Items.GLASS))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.GLOWING_GLASS_FENCE.get(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_fence")
                .addIngredient(ModBlocks.GLOWING_GLASS.get())
                .addIngredient(ModBlocks.GLOWING_GLASS.get())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .setFolder("glass_work")
                .unlockedBy("has_glowing_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.GLOWING_GLASS.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.GLOWING_GLASS_FENCE_GATE.get(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_fence")
                .addIngredient(ModBlocks.GLOWING_GLASS.get())
                .addIngredient(ModBlocks.GLOWING_GLASS.get())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .addIngredient(ModItems.MARVER.get())
                .setFolder("glass_work")
                .unlockedBy("has_glowing_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.GLOWING_GLASS.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.GLOWING_GLASS_PRESSURE_PLATE.get(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_pressure_plate")
                .addIngredient(ModBlocks.GLOWING_GLASS_SLAB.get())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .addIngredient(ModItems.MARVER.get())
                .setFolder("glass_work")
                .unlockedBy("has_glowing_glass_slab", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.GLOWING_GLASS_SLAB.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.GLOWING_GLASS_SLAB.get(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_slab")
                .addIngredient(ModBlocks.GLOWING_GLASS.get())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .setFolder("glass_work")
                .unlockedBy("has_glowing_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.GLOWING_GLASS.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.GLOWING_GLASS_TRAPDOOR.get(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_trapdoor")
                .addIngredient(ModBlocks.GLOWING_GLASS_DOOR.get())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .setFolder("glass_work")
                .unlockedBy("has_glowing_glass_door", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.GLOWING_GLASS_DOOR.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.GLOWING_GLASS_PANE.get(), 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_pane")
                .addIngredient(ModBlocks.GLOWING_GLASS.get())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .setFolder("glass_work")
                .unlockedBy("has_glowing_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.GLOWING_GLASS.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.REINFORCED_GLASS_FENCE.get(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_fence")
                .addIngredient(ModBlocks.REINFORCED_GLASS.get())
                .addIngredient(ModBlocks.REINFORCED_GLASS.get())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .setFolder("glass_work")
                .unlockedBy("has_reinforced_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.REINFORCED_GLASS.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.REINFORCED_GLASS_FENCE_GATE.get(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_fence")
                .addIngredient(ModBlocks.REINFORCED_GLASS.get())
                .addIngredient(ModBlocks.REINFORCED_GLASS.get())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .addIngredient(ModItems.MARVER.get())
                .setFolder("glass_work")
                .unlockedBy("has_reinforced_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.REINFORCED_GLASS.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.REINFORCED_GLASS_PANE.get(), 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_pane")
                .addIngredient(ModBlocks.REINFORCED_GLASS.get())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .setFolder("glass_work")
                .unlockedBy("has_reinforced_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.REINFORCED_GLASS.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.REINFORCED_GLASS_PRESSURE_PLATE.get(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_pressure_plate")
                .addIngredient(ModBlocks.REINFORCED_GLASS_SLAB.get())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .addIngredient(ModItems.MARVER.get())
                .setFolder("glass_work")
                .unlockedBy("has_reinforced_glass_slab", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.REINFORCED_GLASS_SLAB.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.REINFORCED_GLASS_SLAB.get(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_slab")
                .addIngredient(ModBlocks.REINFORCED_GLASS.get())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .setFolder("glass_work")
                .unlockedBy("has_reinforced_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.REINFORCED_GLASS.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.REINFORCED_GLASS_TRAPDOOR.get(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_trapdoor")
                .addIngredient(ModBlocks.REINFORCED_GLASS_DOOR.get())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .setFolder("glass_work")
                .unlockedBy("has_reinforced_glass_door", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.REINFORCED_GLASS_DOOR.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.SHIFTING_GLASS_FENCE.get(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_fence")
                .addIngredient(ModBlocks.SHIFTING_GLASS.get())
                .addIngredient(ModBlocks.SHIFTING_GLASS.get())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .setFolder("glass_work")
                .unlockedBy("has_shifting_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.SHIFTING_GLASS.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.SHIFTING_GLASS_FENCE_GATE.get(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_fence")
                .addIngredient(ModBlocks.SHIFTING_GLASS.get())
                .addIngredient(ModBlocks.SHIFTING_GLASS.get())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .addIngredient(ModItems.MARVER.get())
                .setFolder("glass_work")
                .unlockedBy("has_shifting_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.SHIFTING_GLASS.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.SHIFTING_GLASS_PANE.get(), 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_pane")
                .addIngredient(ModBlocks.SHIFTING_GLASS.get())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .setFolder("glass_work")
                .unlockedBy("has_shifting_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.SHIFTING_GLASS.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.SHIFTING_GLASS_PRESSURE_PLATE.get(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_pressure_plate")
                .addIngredient(ModBlocks.SHIFTING_GLASS_SLAB.get())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .addIngredient(ModItems.MARVER.get())
                .setFolder("glass_work")
                .unlockedBy("has_shifting_glass_slab", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.SHIFTING_GLASS_SLAB.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.SHIFTING_GLASS_SLAB.get(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_slab")
                .addIngredient(ModBlocks.SHIFTING_GLASS.get())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .setFolder("glass_work")
                .unlockedBy("has_shifting_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.SHIFTING_GLASS.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.SHIFTING_GLASS_TRAPDOOR.get(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_trapdoor")
                .addIngredient(ModBlocks.SHIFTING_GLASS_DOOR.get())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .setFolder("glass_work")
                .unlockedBy("has_shifting_glass_door", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.SHIFTING_GLASS_DOOR.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.TINTED_GLASS_FENCE.get(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_fence")
                .addIngredient(Blocks.TINTED_GLASS)
                .addIngredient(Blocks.TINTED_GLASS)
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .setFolder("glass_work")
                .unlockedBy("has_tinted_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Blocks.TINTED_GLASS))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.TINTED_GLASS_FENCE_GATE.get(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_fence")
                .addIngredient(Blocks.TINTED_GLASS)
                .addIngredient(Blocks.TINTED_GLASS)
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .addIngredient(ModItems.MARVER.get())
                .setFolder("glass_work")
                .unlockedBy("has_tinted_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Blocks.TINTED_GLASS))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.TINTED_GLASS_PANE.get(), 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_pane")
                .addIngredient(Blocks.TINTED_GLASS)
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .setFolder("glass_work")
                .unlockedBy("has_tinted_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Blocks.TINTED_GLASS))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.TINTED_GLASS_PRESSURE_PLATE.get(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_pressure_plate")
                .addIngredient(ModBlocks.TINTED_GLASS_SLAB.get())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .addIngredient(ModItems.MARVER.get())
                .setFolder("glass_work")
                .unlockedBy("has_tinted_glass_slab", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.TINTED_GLASS_SLAB.get()))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.TINTED_GLASS_SLAB.get(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_slab")
                .addIngredient(Blocks.TINTED_GLASS)
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .setFolder("glass_work")
                .unlockedBy("has_tinted_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Blocks.TINTED_GLASS))
                .build(output);
        GlassblowingRecipesBuilder.glassblowingRecipe(null, ModBlocks.TINTED_GLASS_TRAPDOOR.get(), 2, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glass_trapdoor")
                .addIngredient(ModBlocks.TINTED_GLASS_DOOR.get())
                .addIngredient(ModItems.GLASSBLOWER_SHEARS.get())
                .setFolder("glass_work")
                .unlockedBy("has_tinted_glass_door", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.TINTED_GLASS_DOOR.get()))
                .build(output);
        glassJarRecipes(output, Items.GLASS, ModBlocks.JAR_GLASS.get().asItem());
    }

    private void processJarRecipes(RecipeOutput output) {
        glassJarRecipes(output, Items.STAINED_GLASS.black(), ModBlocks.JAR_GLASS_BLACK.get().asItem());
        glassJarRecipes(output, Items.STAINED_GLASS.blue(), ModBlocks.JAR_GLASS_BLUE.get().asItem());
        glassJarRecipes(output, Items.STAINED_GLASS.brown(), ModBlocks.JAR_GLASS_BROWN.get().asItem());
        glassJarRecipes(output, Items.STAINED_GLASS.cyan(), ModBlocks.JAR_GLASS_CYAN.get().asItem());
        glassJarRecipes(output, Items.STAINED_GLASS.gray(), ModBlocks.JAR_GLASS_GRAY.get().asItem());
        glassJarRecipes(output, Items.STAINED_GLASS.green(), ModBlocks.JAR_GLASS_GREEN.get().asItem());
        glassJarRecipes(output, Items.STAINED_GLASS.lightBlue(), ModBlocks.JAR_GLASS_LIGHT_BLUE.get().asItem());
        glassJarRecipes(output, Items.STAINED_GLASS.lightGray(), ModBlocks.JAR_GLASS_LIGHT_GRAY.get().asItem());
        glassJarRecipes(output, Items.STAINED_GLASS.lime(), ModBlocks.JAR_GLASS_LIME.get().asItem());
        glassJarRecipes(output, Items.STAINED_GLASS.magenta(), ModBlocks.JAR_GLASS_MAGENTA.get().asItem());
        glassJarRecipes(output, Items.STAINED_GLASS.orange(), ModBlocks.JAR_GLASS_ORANGE.get().asItem());
        glassJarRecipes(output, Items.STAINED_GLASS.pink(), ModBlocks.JAR_GLASS_PINK.get().asItem());
        glassJarRecipes(output, Items.STAINED_GLASS.purple(), ModBlocks.JAR_GLASS_PURPLE.get().asItem());
        glassJarRecipes(output, Items.STAINED_GLASS.red(), ModBlocks.JAR_GLASS_RED.get().asItem());
        glassJarRecipes(output, Items.STAINED_GLASS.white(), ModBlocks.JAR_GLASS_WHITE.get().asItem());
        glassJarRecipes(output, Items.STAINED_GLASS.yellow(), ModBlocks.JAR_GLASS_YELLOW.get().asItem());
        glassJarRecipes(output, Items.TINTED_GLASS, ModBlocks.JAR_GLASS_TINTED.get().asItem());
        // modded glass jars
        glassJarRecipes(output, ModBlocks.REINFORCED_GLASS.get().asItem(), ModBlocks.JAR_GLASS_REINFORCED.get().asItem());
        glassJarRecipes(output, ModBlocks.REDSTONE_INFUSED_GLASS.get().asItem(), ModBlocks.JAR_GLASS_REDSTONE_INFUSED.get().asItem());
        glassJarRecipes(output, ModBlocks.GLOWING_GLASS.get().asItem(), ModBlocks.JAR_GLASS_GLOWING.get().asItem());
        glassJarRecipes(output, ModBlocks.SHIFTING_GLASS.get().asItem(), ModBlocks.JAR_GLASS_SHIFTING.get().asItem());
    }

    private void glassJarRecipes(RecipeOutput output, Item ingredient, Item result) {
        GlassblowingRecipesBuilder.glassblowingRecipe(null, result, 1, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("jar")
                .addIngredient(ingredient)
                .addIngredient(ModItems.GLASSBLOWING_PIPE.get())
                .addIngredient(ModItems.MARVER.get())
                .setFolder("glass_work")
                .unlockedBy("has_glass", has(Tags.BlockItems.GLASS_BLOCKS.item()))
                .build(output);
    }
}