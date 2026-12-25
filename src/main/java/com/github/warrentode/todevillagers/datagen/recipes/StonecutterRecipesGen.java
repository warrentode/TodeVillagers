package com.github.warrentode.todevillagers.datagen.recipes;

import com.github.warrentode.todevillagers.block.ModBlocks;
import com.github.warrentode.todevillagers.item.ModItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SingleItemRecipeBuilder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.Block;

import java.util.List;

import static com.github.warrentode.todevillagers.TodeVillagers.MODID;

public class StonecutterRecipesGen extends RecipeProvider {
    public StonecutterRecipesGen(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput, MODID);
    }

    @Override
    protected void buildRecipes() {
        register(this.output);
    }

    public void register(RecipeOutput output) {
        createCrushedGlassRecipes(output);
        createGlassCuttingRecipes(output);
        createCeramicCuttingRecipes(output);
    }

    private void createCrushedGlassRecipes(RecipeOutput output) {
        List<Block> glassItems = BuiltInRegistries.BLOCK.stream()
                .filter(item -> item.getDescriptionId().contains("glass"))
                .filter(item -> !item.getDescriptionId().contains("kiln")).toList();
        glassItems.forEach(item ->
                SingleItemRecipeBuilder.stonecutting(Ingredient.of(item), RecipeCategory.MISC, ModItems.CRUSHED_GLASS.get(), 1)
                        .unlockedBy("has_" + getItemName(item), has(item))
                        .save(output, "stonecutter/recycle_glass/" +
                                getConversionRecipeName(ModItems.CRUSHED_GLASS.get(), item)));
    }

    private void createGlassCuttingRecipes(RecipeOutput output) {
        // glass buttons
        sixGlassBlockResultTemplate(output, ModBlocks.GLOWING_GLASS.get().asItem(), ModBlocks.GLOWING_GLASS_BUTTON.get().asItem());
        sixGlassBlockResultTemplate(output, ModBlocks.REINFORCED_GLASS.get().asItem(), ModBlocks.REINFORCED_GLASS_BUTTON.get().asItem());
        sixGlassBlockResultTemplate(output, ModBlocks.SHIFTING_GLASS.get().asItem(), ModBlocks.SHIFTING_GLASS_BUTTON.get().asItem());
        sixGlassBlockResultTemplate(output, Items.TINTED_GLASS, ModBlocks.TINTED_GLASS_BUTTON.get().asItem());
        // glass doors
        oneGlassBlockResultTemplate(output, ModBlocks.GLOWING_GLASS.get().asItem(), ModBlocks.GLOWING_GLASS_DOOR.get().asItem());
        oneGlassBlockResultTemplate(output, ModBlocks.REINFORCED_GLASS.get().asItem(), ModBlocks.REINFORCED_GLASS_DOOR.get().asItem());
        oneGlassBlockResultTemplate(output, ModBlocks.SHIFTING_GLASS.get().asItem(), ModBlocks.SHIFTING_GLASS_DOOR.get().asItem());
        oneGlassBlockResultTemplate(output, Items.TINTED_GLASS, ModBlocks.TINTED_GLASS_DOOR.get().asItem());
        // glass trapdoors
        oneGlassBlockResultTemplate(output, ModBlocks.GLOWING_GLASS.get().asItem(), ModBlocks.GLOWING_GLASS_TRAPDOOR.get().asItem());
        oneGlassBlockResultTemplate(output, ModBlocks.REINFORCED_GLASS.get().asItem(), ModBlocks.REINFORCED_GLASS_TRAPDOOR.get().asItem());
        oneGlassBlockResultTemplate(output, ModBlocks.SHIFTING_GLASS.get().asItem(), ModBlocks.SHIFTING_GLASS_TRAPDOOR.get().asItem());
        oneGlassBlockResultTemplate(output, Items.TINTED_GLASS, ModBlocks.TINTED_GLASS_TRAPDOOR.get().asItem());
        // glass fences
        oneGlassBlockResultTemplate(output, ModBlocks.GLOWING_GLASS.get().asItem(), ModBlocks.GLOWING_GLASS_FENCE.get().asItem());
        oneGlassBlockResultTemplate(output, ModBlocks.REINFORCED_GLASS.get().asItem(), ModBlocks.REINFORCED_GLASS_FENCE.get().asItem());
        oneGlassBlockResultTemplate(output, ModBlocks.SHIFTING_GLASS.get().asItem(), ModBlocks.SHIFTING_GLASS_FENCE.get().asItem());
        oneGlassBlockResultTemplate(output, Items.TINTED_GLASS, ModBlocks.TINTED_GLASS_FENCE.get().asItem());
        // glass fence gates
        oneGlassBlockResultTemplate(output, ModBlocks.GLOWING_GLASS.get().asItem(), ModBlocks.GLOWING_GLASS_FENCE_GATE.get().asItem());
        oneGlassBlockResultTemplate(output, ModBlocks.REINFORCED_GLASS.get().asItem(), ModBlocks.REINFORCED_GLASS_FENCE_GATE.get().asItem());
        oneGlassBlockResultTemplate(output, ModBlocks.SHIFTING_GLASS.get().asItem(), ModBlocks.SHIFTING_GLASS_FENCE_GATE.get().asItem());
        oneGlassBlockResultTemplate(output, Items.TINTED_GLASS, ModBlocks.TINTED_GLASS_FENCE_GATE.get().asItem());
        // glass pressure plates
        oneGlassBlockResultTemplate(output, ModBlocks.GLOWING_GLASS.get().asItem(), ModBlocks.GLOWING_GLASS_PRESSURE_PLATE.get().asItem());
        oneGlassBlockResultTemplate(output, ModBlocks.REINFORCED_GLASS.get().asItem(), ModBlocks.REINFORCED_GLASS_PRESSURE_PLATE.get().asItem());
        oneGlassBlockResultTemplate(output, ModBlocks.SHIFTING_GLASS.get().asItem(), ModBlocks.SHIFTING_GLASS_PRESSURE_PLATE.get().asItem());
        oneGlassBlockResultTemplate(output, Items.TINTED_GLASS, ModBlocks.TINTED_GLASS_PRESSURE_PLATE.get().asItem());
        // glass stairs
        oneGlassBlockResultTemplate(output, ModBlocks.GLOWING_GLASS.get().asItem(), ModBlocks.GLOWING_GLASS_STAIRS.get().asItem());
        oneGlassBlockResultTemplate(output, ModBlocks.REINFORCED_GLASS.get().asItem(), ModBlocks.REINFORCED_GLASS_STAIRS.get().asItem());
        oneGlassBlockResultTemplate(output, ModBlocks.SHIFTING_GLASS.get().asItem(), ModBlocks.SHIFTING_GLASS_STAIRS.get().asItem());
        oneGlassBlockResultTemplate(output, Items.TINTED_GLASS, ModBlocks.TINTED_GLASS_STAIRS.get().asItem());
        // glass walls
        oneGlassBlockResultTemplate(output, ModBlocks.GLOWING_GLASS.get().asItem(), ModBlocks.GLOWING_GLASS_WALL.get().asItem());
        oneGlassBlockResultTemplate(output, ModBlocks.REINFORCED_GLASS.get().asItem(), ModBlocks.REINFORCED_GLASS_WALL.get().asItem());
        oneGlassBlockResultTemplate(output, ModBlocks.SHIFTING_GLASS.get().asItem(), ModBlocks.SHIFTING_GLASS_WALL.get().asItem());
        oneGlassBlockResultTemplate(output, Items.TINTED_GLASS, ModBlocks.TINTED_GLASS_WALL.get().asItem());
        // glass panes
        threeGlassBlockResultTemplate(output, ModBlocks.GLOWING_GLASS.get().asItem(), ModBlocks.GLOWING_GLASS_PANE.get().asItem());
        threeGlassBlockResultTemplate(output, ModBlocks.REINFORCED_GLASS.get().asItem(), ModBlocks.REINFORCED_GLASS_PANE.get().asItem());
        threeGlassBlockResultTemplate(output, ModBlocks.SHIFTING_GLASS.get().asItem(), ModBlocks.SHIFTING_GLASS_PANE.get().asItem());
        threeGlassBlockResultTemplate(output, Items.TINTED_GLASS, ModBlocks.TINTED_GLASS_PANE.get().asItem());
        // glass slabs
        twoGlassBlockResultTemplate(output, ModBlocks.GLOWING_GLASS.get().asItem(), ModBlocks.GLOWING_GLASS_SLAB.get().asItem());
        twoGlassBlockResultTemplate(output, ModBlocks.REINFORCED_GLASS.get().asItem(), ModBlocks.REINFORCED_GLASS_SLAB.get().asItem());
        twoGlassBlockResultTemplate(output, ModBlocks.SHIFTING_GLASS.get().asItem(), ModBlocks.SHIFTING_GLASS_SLAB.get().asItem());
        twoGlassBlockResultTemplate(output, Items.TINTED_GLASS, ModBlocks.TINTED_GLASS_SLAB.get().asItem());
    }

    private void createCeramicCuttingRecipes(RecipeOutput output) {
        SingleItemRecipeBuilder.stonecutting(Ingredient.of(Items.BRICKS), RecipeCategory.DECORATIONS, ModItems.CERAMIC_CHIP.get(), 16)
                .unlockedBy("has_" + getItemName(Items.BRICKS), has(Items.BRICKS))
                .save(output, "stonecutter/ceramic/" + getItemName(ModItems.CERAMIC_CHIP.get()));
        // plate recipes with stonecutter
        plateRecipeTemplate(output, ModBlocks.PLATE_TERRACOTTA.get().asItem(), Items.TERRACOTTA);
        plateRecipeTemplate(output, ModBlocks.PLATE_WHITE.get().asItem(), Items.DYED_TERRACOTTA.white());
        plateRecipeTemplate(output, ModBlocks.PLATE_ORANGE.get().asItem(), Items.DYED_TERRACOTTA.orange());
        plateRecipeTemplate(output, ModBlocks.PLATE_MAGENTA.get().asItem(), Items.DYED_TERRACOTTA.magenta());
        plateRecipeTemplate(output, ModBlocks.PLATE_LIGHT_BLUE.get().asItem(), Items.DYED_TERRACOTTA.lightBlue());
        plateRecipeTemplate(output, ModBlocks.PLATE_YELLOW.get().asItem(), Items.DYED_TERRACOTTA.yellow());
        plateRecipeTemplate(output, ModBlocks.PLATE_LIME.get().asItem(), Items.DYED_TERRACOTTA.lime());
        plateRecipeTemplate(output, ModBlocks.PLATE_PINK.get().asItem(), Items.DYED_TERRACOTTA.pink());
        plateRecipeTemplate(output, ModBlocks.PLATE_GRAY.get().asItem(), Items.DYED_TERRACOTTA.gray());
        plateRecipeTemplate(output, ModBlocks.PLATE_LIGHT_GRAY.get().asItem(), Items.DYED_TERRACOTTA.lightGray());
        plateRecipeTemplate(output, ModBlocks.PLATE_CYAN.get().asItem(), Items.DYED_TERRACOTTA.cyan());
        plateRecipeTemplate(output, ModBlocks.PLATE_PURPLE.get().asItem(), Items.DYED_TERRACOTTA.purple());
        plateRecipeTemplate(output, ModBlocks.PLATE_BLUE.get().asItem(), Items.DYED_TERRACOTTA.blue());
        plateRecipeTemplate(output, ModBlocks.PLATE_BROWN.get().asItem(), Items.DYED_TERRACOTTA.brown());
        plateRecipeTemplate(output, ModBlocks.PLATE_GREEN.get().asItem(), Items.DYED_TERRACOTTA.green());
        plateRecipeTemplate(output, ModBlocks.PLATE_RED.get().asItem(), Items.DYED_TERRACOTTA.red());
        plateRecipeTemplate(output, ModBlocks.PLATE_BLACK.get().asItem(), Items.DYED_TERRACOTTA.black());
        // glazed plate recipes with stonecutter
        plateRecipeTemplate(output, ModBlocks.PLATE_GLAZED_WHITE.get().asItem(), Items.GLAZED_TERRACOTTA.white());
        plateRecipeTemplate(output, ModBlocks.PLATE_GLAZED_ORANGE.get().asItem(), Items.GLAZED_TERRACOTTA.orange());
        plateRecipeTemplate(output, ModBlocks.PLATE_GLAZED_MAGENTA.get().asItem(), Items.GLAZED_TERRACOTTA.magenta());
        plateRecipeTemplate(output, ModBlocks.PLATE_GLAZED_LIGHT_BLUE.get().asItem(), Items.GLAZED_TERRACOTTA.lightBlue());
        plateRecipeTemplate(output, ModBlocks.PLATE_GLAZED_YELLOW.get().asItem(), Items.GLAZED_TERRACOTTA.yellow());
        plateRecipeTemplate(output, ModBlocks.PLATE_GLAZED_LIME.get().asItem(), Items.GLAZED_TERRACOTTA.lime());
        plateRecipeTemplate(output, ModBlocks.PLATE_GLAZED_PINK.get().asItem(), Items.GLAZED_TERRACOTTA.pink());
        plateRecipeTemplate(output, ModBlocks.PLATE_GLAZED_GRAY.get().asItem(), Items.GLAZED_TERRACOTTA.gray());
        plateRecipeTemplate(output, ModBlocks.PLATE_GLAZED_LIGHT_GRAY.get().asItem(), Items.GLAZED_TERRACOTTA.lightGray());
        plateRecipeTemplate(output, ModBlocks.PLATE_GLAZED_CYAN.get().asItem(), Items.GLAZED_TERRACOTTA.cyan());
        plateRecipeTemplate(output, ModBlocks.PLATE_GLAZED_PURPLE.get().asItem(), Items.GLAZED_TERRACOTTA.purple());
        plateRecipeTemplate(output, ModBlocks.PLATE_GLAZED_BLUE.get().asItem(), Items.GLAZED_TERRACOTTA.blue());
        plateRecipeTemplate(output, ModBlocks.PLATE_GLAZED_BROWN.get().asItem(), Items.GLAZED_TERRACOTTA.brown());
        plateRecipeTemplate(output, ModBlocks.PLATE_GLAZED_GREEN.get().asItem(), Items.GLAZED_TERRACOTTA.green());
        plateRecipeTemplate(output, ModBlocks.PLATE_GLAZED_RED.get().asItem(), Items.GLAZED_TERRACOTTA.red());
        plateRecipeTemplate(output, ModBlocks.PLATE_GLAZED_BLACK.get().asItem(), Items.GLAZED_TERRACOTTA.black());
    }

    private void plateRecipeTemplate(RecipeOutput output, Item result, Item ingredient) {
        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ingredient), RecipeCategory.DECORATIONS, result, 4)
                .unlockedBy("has_" + getItemName(ingredient), has(ingredient))
                .save(output, "stonecutter/ceramic/plates/" + getItemName(result));
    }

    private void sixGlassBlockResultTemplate(RecipeOutput output, Item ingredient, Item result) {
        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ingredient), RecipeCategory.BUILDING_BLOCKS, result, 6)
                .unlockedBy("has_" + getItemName(ingredient), has(ingredient))
                .save(output, "stonecutter/glass_cutting/" + getItemName(result));

    }

    private void threeGlassBlockResultTemplate(RecipeOutput output, Item ingredient, Item result) {
        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ingredient), RecipeCategory.BUILDING_BLOCKS, result, 3)
                .unlockedBy("has_" + getItemName(ingredient), has(ingredient))
                .save(output, "stonecutter/glass_cutting/" + getItemName(result));
    }

    private void twoGlassBlockResultTemplate(RecipeOutput output, Item ingredient, Item result) {
        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ingredient), RecipeCategory.BUILDING_BLOCKS, result, 2)
                .unlockedBy("has_" + getItemName(ingredient), has(ingredient))
                .save(output, "stonecutter/glass_cutting/" + getItemName(result));
    }

    private void oneGlassBlockResultTemplate(RecipeOutput output, Item ingredient, Item result) {
        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ingredient), RecipeCategory.BUILDING_BLOCKS, result, 1)
                .unlockedBy("has_" + getItemName(ingredient), has(ingredient))
                .save(output, "stonecutter/glass_cutting/" + getItemName(result));
    }
}