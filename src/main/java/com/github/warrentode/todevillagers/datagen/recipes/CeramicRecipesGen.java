package com.github.warrentode.todevillagers.datagen.recipes;

import com.github.warrentode.todevillagers.block.ModBlocks;
import com.github.warrentode.todevillagers.datagen.recipes.builder.CeramicRecipesBuilder;
import net.minecraft.advancements.Advancement;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import org.jetbrains.annotations.NotNull;

import static com.github.warrentode.todevillagers.TodeVillagers.MODID;

public class CeramicRecipesGen extends RecipeProvider {
    public static final float DEFAULT_XP = 0.35F;
    public static final int DEFAULT_TIME = 100;

    public CeramicRecipesGen(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput, MODID);
    }

    @Override
    protected void buildRecipes() {
        register(this.output);
    }

    public void register(RecipeOutput output) {
        CeramicRecipesBuilder.ceramicRecipe(getItemName(Items.BRICK), Items.BRICK, 1, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("brick")
                .addIngredient(Items.CLAY_BALL)
                .setFolder("firing")
                .unlockedBy("has_clay_ball", has(Items.CLAY_BALL))
                .build(output);
        CeramicRecipesBuilder.ceramicRecipe(getItemName(Items.BRICKS), Items.BRICKS, 1, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("brick")
                .addIngredient(Items.CLAY_BALL)
                .addIngredient(Items.CLAY_BALL)
                .addIngredient(Items.CLAY_BALL)
                .addIngredient(Items.CLAY_BALL)
                .setFolder("firing")
                .unlockedBy("has_clay_ball", has(Items.CLAY_BALL))
                .build(output);
        CeramicRecipesBuilder.ceramicRecipe("bulk_" + getItemName(Items.TERRACOTTA), Items.TERRACOTTA, 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("terracotta")
                .addIngredient(Items.CLAY)
                .addIngredient(Items.CLAY)
                .addIngredient(Items.CLAY)
                .addIngredient(Items.CLAY)
                .setFolder("firing")
                .unlockedBy("has_clay", has(Items.CLAY))
                .build(output);
        CeramicRecipesBuilder.ceramicRecipe(getItemName(ModBlocks.VASE_TERRACOTTA.get()), ModBlocks.VASE_TERRACOTTA.get(), 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("vase")
                .addIngredient(ModBlocks.VASE_RAW.get())
                .addIngredient(ModBlocks.VASE_RAW.get())
                .addIngredient(ModBlocks.VASE_RAW.get())
                .addIngredient(ModBlocks.VASE_RAW.get())
                .setFolder("firing")
                .unlockedBy("has_raw_vase", has(ModBlocks.VASE_RAW.get()))
                .build(output);

        // glazed terracotta bulk recipes
        glazedTerracottaTemplate(output, Items.DYED_TERRACOTTA.white(), Items.GLAZED_TERRACOTTA.white());
        glazedTerracottaTemplate(output, Items.DYED_TERRACOTTA.orange(), Items.GLAZED_TERRACOTTA.orange());
        glazedTerracottaTemplate(output, Items.DYED_TERRACOTTA.magenta(), Items.GLAZED_TERRACOTTA.magenta());
        glazedTerracottaTemplate(output, Items.DYED_TERRACOTTA.lightBlue(), Items.GLAZED_TERRACOTTA.lightBlue());
        glazedTerracottaTemplate(output, Items.DYED_TERRACOTTA.yellow(), Items.GLAZED_TERRACOTTA.yellow());
        glazedTerracottaTemplate(output, Items.DYED_TERRACOTTA.lime(), Items.GLAZED_TERRACOTTA.lime());
        glazedTerracottaTemplate(output, Items.DYED_TERRACOTTA.pink(), Items.GLAZED_TERRACOTTA.pink());
        glazedTerracottaTemplate(output, Items.DYED_TERRACOTTA.gray(), Items.GLAZED_TERRACOTTA.gray());
        glazedTerracottaTemplate(output, Items.DYED_TERRACOTTA.lightGray(), Items.GLAZED_TERRACOTTA.lightGray());
        glazedTerracottaTemplate(output, Items.DYED_TERRACOTTA.cyan(), Items.GLAZED_TERRACOTTA.cyan());
        glazedTerracottaTemplate(output, Items.DYED_TERRACOTTA.purple(), Items.GLAZED_TERRACOTTA.purple());
        glazedTerracottaTemplate(output, Items.DYED_TERRACOTTA.blue(), Items.GLAZED_TERRACOTTA.blue());
        glazedTerracottaTemplate(output, Items.DYED_TERRACOTTA.brown(), Items.GLAZED_TERRACOTTA.brown());
        glazedTerracottaTemplate(output, Items.DYED_TERRACOTTA.green(), Items.GLAZED_TERRACOTTA.green());
        glazedTerracottaTemplate(output, Items.DYED_TERRACOTTA.red(), Items.GLAZED_TERRACOTTA.red());
        glazedTerracottaTemplate(output, Items.DYED_TERRACOTTA.black(), Items.GLAZED_TERRACOTTA.black());

        // glazed terracotta plate bulk recipes
        glazedPlatesTemplate(output, ModBlocks.PLATE_WHITE.get().asItem(), ModBlocks.PLATE_GLAZED_WHITE.get().asItem());
        glazedPlatesTemplate(output, ModBlocks.PLATE_ORANGE.get().asItem(), ModBlocks.PLATE_GLAZED_ORANGE.get().asItem());
        glazedPlatesTemplate(output, ModBlocks.PLATE_MAGENTA.get().asItem(), ModBlocks.PLATE_GLAZED_MAGENTA.get().asItem());
        glazedPlatesTemplate(output, ModBlocks.PLATE_LIGHT_BLUE.get().asItem(), ModBlocks.PLATE_GLAZED_LIGHT_BLUE.get().asItem());
        glazedPlatesTemplate(output, ModBlocks.PLATE_YELLOW.get().asItem(), ModBlocks.PLATE_GLAZED_YELLOW.get().asItem());
        glazedPlatesTemplate(output, ModBlocks.PLATE_LIME.get().asItem(), ModBlocks.PLATE_GLAZED_LIME.get().asItem());
        glazedPlatesTemplate(output, ModBlocks.PLATE_PINK.get().asItem(), ModBlocks.PLATE_GLAZED_PINK.get().asItem());
        glazedPlatesTemplate(output, ModBlocks.PLATE_GRAY.get().asItem(), ModBlocks.PLATE_GLAZED_GRAY.get().asItem());
        glazedPlatesTemplate(output, ModBlocks.PLATE_LIGHT_GRAY.get().asItem(), ModBlocks.PLATE_GLAZED_LIGHT_GRAY.get().asItem());
        glazedPlatesTemplate(output, ModBlocks.PLATE_CYAN.get().asItem(), ModBlocks.PLATE_GLAZED_CYAN.get().asItem());
        glazedPlatesTemplate(output, ModBlocks.PLATE_PURPLE.get().asItem(), ModBlocks.PLATE_GLAZED_PURPLE.get().asItem());
        glazedPlatesTemplate(output, ModBlocks.PLATE_BLUE.get().asItem(), ModBlocks.PLATE_GLAZED_BLUE.get().asItem());
        glazedPlatesTemplate(output, ModBlocks.PLATE_BROWN.get().asItem(), ModBlocks.PLATE_GLAZED_BROWN.get().asItem());
        glazedPlatesTemplate(output, ModBlocks.PLATE_GREEN.get().asItem(), ModBlocks.PLATE_GLAZED_GREEN.get().asItem());
        glazedPlatesTemplate(output, ModBlocks.PLATE_RED.get().asItem(), ModBlocks.PLATE_GLAZED_RED.get().asItem());
        glazedPlatesTemplate(output, ModBlocks.PLATE_BLACK.get().asItem(), ModBlocks.PLATE_GLAZED_BLACK.get().asItem());

        // glazed terracotta vase bulk recipes
        glazedVasesTemplate(output, ModBlocks.VASE_WHITE.get().asItem(), ModBlocks.VASE_GLAZED_WHITE.get().asItem());
        glazedVasesTemplate(output, ModBlocks.VASE_ORANGE.get().asItem(), ModBlocks.VASE_GLAZED_ORANGE.get().asItem());
        glazedVasesTemplate(output, ModBlocks.VASE_MAGENTA.get().asItem(), ModBlocks.VASE_GLAZED_MAGENTA.get().asItem());
        glazedVasesTemplate(output, ModBlocks.VASE_LIGHT_BLUE.get().asItem(), ModBlocks.VASE_GLAZED_LIGHT_BLUE.get().asItem());
        glazedVasesTemplate(output, ModBlocks.VASE_YELLOW.get().asItem(), ModBlocks.VASE_GLAZED_YELLOW.get().asItem());
        glazedVasesTemplate(output, ModBlocks.VASE_LIME.get().asItem(), ModBlocks.VASE_GLAZED_LIME.get().asItem());
        glazedVasesTemplate(output, ModBlocks.VASE_PINK.get().asItem(), ModBlocks.VASE_GLAZED_PINK.get().asItem());
        glazedVasesTemplate(output, ModBlocks.VASE_GRAY.get().asItem(), ModBlocks.VASE_GLAZED_GRAY.get().asItem());
        glazedVasesTemplate(output, ModBlocks.VASE_LIGHT_GRAY.get().asItem(), ModBlocks.VASE_GLAZED_LIGHT_GRAY.get().asItem());
        glazedVasesTemplate(output, ModBlocks.VASE_CYAN.get().asItem(), ModBlocks.VASE_GLAZED_CYAN.get().asItem());
        glazedVasesTemplate(output, ModBlocks.VASE_PURPLE.get().asItem(), ModBlocks.VASE_GLAZED_PURPLE.get().asItem());
        glazedVasesTemplate(output, ModBlocks.VASE_BLUE.get().asItem(), ModBlocks.VASE_GLAZED_BLUE.get().asItem());
        glazedVasesTemplate(output, ModBlocks.VASE_BROWN.get().asItem(), ModBlocks.VASE_GLAZED_BROWN.get().asItem());
        glazedVasesTemplate(output, ModBlocks.VASE_GREEN.get().asItem(), ModBlocks.VASE_GLAZED_GREEN.get().asItem());
        glazedVasesTemplate(output, ModBlocks.VASE_RED.get().asItem(), ModBlocks.VASE_GLAZED_RED.get().asItem());
        glazedVasesTemplate(output, ModBlocks.VASE_BLACK.get().asItem(), ModBlocks.VASE_GLAZED_BLACK.get().asItem());

        // glazed terracotta jar bulk recipes
        glazedJarsTemplate(output, ModBlocks.JAR_WHITE.get().asItem(), ModBlocks.JAR_GLAZED_WHITE.get().asItem());
        glazedJarsTemplate(output, ModBlocks.JAR_ORANGE.get().asItem(), ModBlocks.JAR_GLAZED_ORANGE.get().asItem());
        glazedJarsTemplate(output, ModBlocks.JAR_MAGENTA.get().asItem(), ModBlocks.JAR_GLAZED_MAGENTA.get().asItem());
        glazedJarsTemplate(output, ModBlocks.JAR_LIGHT_BLUE.get().asItem(), ModBlocks.JAR_GLAZED_LIGHT_BLUE.get().asItem());
        glazedJarsTemplate(output, ModBlocks.JAR_YELLOW.get().asItem(), ModBlocks.JAR_GLAZED_YELLOW.get().asItem());
        glazedJarsTemplate(output, ModBlocks.JAR_LIME.get().asItem(), ModBlocks.JAR_GLAZED_LIME.get().asItem());
        glazedJarsTemplate(output, ModBlocks.JAR_PINK.get().asItem(), ModBlocks.JAR_GLAZED_PINK.get().asItem());
        glazedJarsTemplate(output, ModBlocks.JAR_GRAY.get().asItem(), ModBlocks.JAR_GLAZED_GRAY.get().asItem());
        glazedJarsTemplate(output, ModBlocks.JAR_LIGHT_GRAY.get().asItem(), ModBlocks.JAR_GLAZED_LIGHT_GRAY.get().asItem());
        glazedJarsTemplate(output, ModBlocks.JAR_CYAN.get().asItem(), ModBlocks.JAR_GLAZED_CYAN.get().asItem());
        glazedJarsTemplate(output, ModBlocks.JAR_PURPLE.get().asItem(), ModBlocks.JAR_GLAZED_PURPLE.get().asItem());
        glazedJarsTemplate(output, ModBlocks.JAR_BLUE.get().asItem(), ModBlocks.JAR_GLAZED_BLUE.get().asItem());
        glazedJarsTemplate(output, ModBlocks.JAR_BROWN.get().asItem(), ModBlocks.JAR_GLAZED_BROWN.get().asItem());
        glazedJarsTemplate(output, ModBlocks.JAR_GREEN.get().asItem(), ModBlocks.JAR_GLAZED_GREEN.get().asItem());
        glazedJarsTemplate(output, ModBlocks.JAR_RED.get().asItem(), ModBlocks.JAR_GLAZED_RED.get().asItem());
        glazedJarsTemplate(output, ModBlocks.JAR_BLACK.get().asItem(), ModBlocks.JAR_GLAZED_BLACK.get().asItem());
    }

    public void glazedJarsTemplate(RecipeOutput output, @NotNull Item ingredient, Item result) {
        CeramicRecipesBuilder.ceramicRecipe(getItemName(result), result, 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glazed_jars")
                .addIngredient(ingredient)
                .addIngredient(ingredient)
                .addIngredient(ingredient)
                .addIngredient(ingredient)
                .setFolder("glazing")
                .unlockedBy("has_" + getItemName(ingredient), has(ingredient))
                .build(output);
    }

    public void glazedVasesTemplate(RecipeOutput output, @NotNull Item ingredient, Item result) {
        CeramicRecipesBuilder.ceramicRecipe(getItemName(result), result, 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glazed_vases")
                .addIngredient(ingredient)
                .addIngredient(ingredient)
                .addIngredient(ingredient)
                .addIngredient(ingredient)
                .setFolder("glazing")
                .unlockedBy("has_" + getItemName(ingredient), has(ingredient))
                .build(output);
    }

    public void glazedPlatesTemplate(RecipeOutput output, @NotNull Item ingredient, Item result) {
        CeramicRecipesBuilder.ceramicRecipe(getItemName(result), result, 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glazed_plates")
                .addIngredient(ingredient)
                .addIngredient(ingredient)
                .addIngredient(ingredient)
                .addIngredient(ingredient)
                .setFolder("glazing")
                .unlockedBy("has_" + getItemName(ingredient), has(ingredient))
                .build(output);
    }

    public void glazedTerracottaTemplate(RecipeOutput output, @NotNull Item ingredient, Item result) {
        CeramicRecipesBuilder.ceramicRecipe("bulk_" + getItemName(result), result, 4, DEFAULT_TIME, DEFAULT_XP)
                .setGroup("glazed_terracotta")
                .addIngredient(ingredient)
                .addIngredient(ingredient)
                .addIngredient(ingredient)
                .addIngredient(ingredient)
                .setFolder("glazing")
                .unlockedBy("has_" + getItemName(ingredient), has(ingredient))
                .build(output);
    }
}