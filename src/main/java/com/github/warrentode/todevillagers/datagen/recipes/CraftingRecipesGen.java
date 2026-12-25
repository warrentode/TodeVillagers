package com.github.warrentode.todevillagers.datagen.recipes;

import com.github.warrentode.todevillagers.block.ModBlocks;
import com.github.warrentode.todevillagers.datagen.recipes.builder.RemainderShapedRecipeBuilder;
import com.github.warrentode.todevillagers.datagen.recipes.builder.RemainderShapelessRecipeBuilder;
import com.github.warrentode.todevillagers.item.ModItems;
import com.github.warrentode.todevillagers.utils.ModTags;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import org.jetbrains.annotations.NotNull;

import static com.github.warrentode.todevillagers.TodeVillagers.MODID;

public class CraftingRecipesGen extends RecipeProvider {
    public CraftingRecipesGen(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput, MODID);
    }

    @Override
    protected void buildRecipes() {
        register(this.output);
    }

    public void register(RecipeOutput output) {
        jobBlockRecipes(output);
        glassblowingTools(output);
        craftingGlass(output);
        potterRecipes(output);
    }

    private void potterRecipes(RecipeOutput output) {
        RemainderShapelessRecipeBuilder.shapelessRemainderRecipe(RecipeCategory.DECORATIONS, ModBlocks.VASE_RAW.get(), 1)
                .addIngredient(Items.CLAY)
                .addIngredient(ModTags.Items.TOOLS_KNIVES)
                .unlockedBy("has_knife", has(ModTags.Items.TOOLS_KNIVES))
                .save(output, "crafting/ceramic/" + getItemName(ModBlocks.VASE_RAW.get()));
        RemainderShapedRecipeBuilder.shapedRemainderRecipe(ModBlocks.JAR_RAW.get(), 1)
                .pattern("X#X")
                .pattern(" X ")
                .define("#", tag(ModTags.Items.TOOLS_KNIVES))
                .define("X", Ingredient.of(Items.CLAY))
                .define("X", Ingredient.of(Items.CLAY))
                .define("X", Ingredient.of(Items.CLAY))
                .unlockedBy("has_knife", has(ModTags.Items.TOOLS_KNIVES))
                .save(output, "crafting/ceramic/" + getItemName(ModBlocks.JAR_RAW.get()));
        shaped(RecipeCategory.COMBAT, ModItems.CERAMIC_HELMET.get())
                .pattern(" X ")
                .pattern("X#X")
                .pattern(" X ")
                .define('#', Items.LEATHER_HELMET)
                .define('X', ModItems.CERAMIC_CHIP.get())
                .unlockedBy("has_ceramic_chip", has(ModItems.CERAMIC_CHIP.get()))
                .save(output, "crafting/ceramic/ceramimc_helmet");
        shaped(RecipeCategory.COMBAT, ModItems.CERAMIC_CHESPLATE.get())
                .pattern(" X ")
                .pattern("X#X")
                .pattern(" X ")
                .define('#', Items.LEATHER_CHESTPLATE)
                .define('X', ModItems.CERAMIC_CHIP.get())
                .unlockedBy("has_ceramic_chip", has(ModItems.CERAMIC_CHIP.get()))
                .save(output, "crafting/ceramic/ceramimc_chestplate");
        shaped(RecipeCategory.COMBAT, ModItems.CERAMIC_LEGGINGS.get())
                .pattern(" X ")
                .pattern("X#X")
                .pattern(" X ")
                .define('#', Items.LEATHER_LEGGINGS)
                .define('X', ModItems.CERAMIC_CHIP.get())
                .unlockedBy("has_ceramic_chip", has(ModItems.CERAMIC_CHIP.get()))
                .save(output, "crafting/ceramic/ceramimc_leggings");
        shaped(RecipeCategory.COMBAT, ModItems.CERAMIC_BOOTS.get())
                .pattern(" X ")
                .pattern("X#X")
                .pattern(" X ")
                .define('#', Items.LEATHER_BOOTS)
                .define('X', ModItems.CERAMIC_CHIP.get())
                .unlockedBy("has_ceramic_chip", has(ModItems.CERAMIC_CHIP.get()))
                .save(output, "crafting/ceramic/ceramimc_boots");
        RemainderShapelessRecipeBuilder.shapelessRemainderRecipe(RecipeCategory.MISC, ModItems.CERAMIC_CHIP.get(), 4)
                .addIngredient(Items.BRICK)
                .addIngredient(ModItems.CHISEL_IRON.get())
                .unlockedBy("has_brick", InventoryChangeTrigger.TriggerInstance.hasItems(Items.BRICK))
                .save(output, "crafting/ceramic/ceramic_chip");
        shaped(RecipeCategory.TOOLS, ModItems.CHISEL_IRON.get())
                .pattern("X")
                .pattern("X")
                .pattern("#")
                .define('#', Items.STICK)
                .define('X', tag(Tags.Items.NUGGETS_IRON))
                .unlockedBy("has_iron_nugget", has(Tags.Items.NUGGETS_IRON))
                .save(output, "crafting/ceramic/chisel_iron");
        shaped(RecipeCategory.TOOLS, ModItems.KNIFE_CERAMIC.get())
                .pattern("X")
                .pattern("#")
                .define('#', Items.STICK)
                .define('X', ModItems.CERAMIC_CHIP.get())
                .unlockedBy("has_ceramic_chip", has(ModItems.CERAMIC_CHIP.get()))
                .save(output, "crafting/ceramic/knife_ceramic");
        // plate recipes
        plateRecipes(output, Items.TERRACOTTA, ModBlocks.PLATE_TERRACOTTA.get().asItem());
        plateRecipes(output, Items.DYED_TERRACOTTA.white(), ModBlocks.PLATE_WHITE.get().asItem());
        plateRecipes(output, Items.DYED_TERRACOTTA.orange(), ModBlocks.PLATE_ORANGE.get().asItem());
        plateRecipes(output, Items.DYED_TERRACOTTA.magenta(), ModBlocks.PLATE_MAGENTA.get().asItem());
        plateRecipes(output, Items.DYED_TERRACOTTA.lightBlue(), ModBlocks.PLATE_LIGHT_BLUE.get().asItem());
        plateRecipes(output, Items.DYED_TERRACOTTA.yellow(), ModBlocks.PLATE_YELLOW.get().asItem());
        plateRecipes(output, Items.DYED_TERRACOTTA.lime(), ModBlocks.PLATE_LIME.get().asItem());
        plateRecipes(output, Items.DYED_TERRACOTTA.pink(), ModBlocks.PLATE_PINK.get().asItem());
        plateRecipes(output, Items.DYED_TERRACOTTA.gray(), ModBlocks.PLATE_GRAY.get().asItem());
        plateRecipes(output, Items.DYED_TERRACOTTA.lightGray(), ModBlocks.PLATE_LIGHT_GRAY.get().asItem());
        plateRecipes(output, Items.DYED_TERRACOTTA.cyan(), ModBlocks.PLATE_CYAN.get().asItem());
        plateRecipes(output, Items.DYED_TERRACOTTA.purple(), ModBlocks.PLATE_PURPLE.get().asItem());
        plateRecipes(output, Items.DYED_TERRACOTTA.blue(), ModBlocks.PLATE_BLUE.get().asItem());
        plateRecipes(output, Items.DYED_TERRACOTTA.brown(), ModBlocks.PLATE_BROWN.get().asItem());
        plateRecipes(output, Items.DYED_TERRACOTTA.green(), ModBlocks.PLATE_GREEN.get().asItem());
        plateRecipes(output, Items.DYED_TERRACOTTA.red(), ModBlocks.PLATE_RED.get().asItem());
        plateRecipes(output, Items.DYED_TERRACOTTA.black(), ModBlocks.PLATE_BLACK.get().asItem());
        // glazed plate recipes
        plateRecipes(output, Items.GLAZED_TERRACOTTA.white(), ModBlocks.PLATE_GLAZED_WHITE.get().asItem());
        plateRecipes(output, Items.GLAZED_TERRACOTTA.orange(), ModBlocks.PLATE_GLAZED_ORANGE.get().asItem());
        plateRecipes(output, Items.GLAZED_TERRACOTTA.magenta(), ModBlocks.PLATE_GLAZED_MAGENTA.get().asItem());
        plateRecipes(output, Items.GLAZED_TERRACOTTA.lightBlue(), ModBlocks.PLATE_GLAZED_LIGHT_BLUE.get().asItem());
        plateRecipes(output, Items.GLAZED_TERRACOTTA.yellow(), ModBlocks.PLATE_GLAZED_YELLOW.get().asItem());
        plateRecipes(output, Items.GLAZED_TERRACOTTA.lime(), ModBlocks.PLATE_GLAZED_LIME.get().asItem());
        plateRecipes(output, Items.GLAZED_TERRACOTTA.pink(), ModBlocks.PLATE_GLAZED_PINK.get().asItem());
        plateRecipes(output, Items.GLAZED_TERRACOTTA.gray(), ModBlocks.PLATE_GLAZED_GRAY.get().asItem());
        plateRecipes(output, Items.GLAZED_TERRACOTTA.lightGray(), ModBlocks.PLATE_GLAZED_LIGHT_GRAY.get().asItem());
        plateRecipes(output, Items.GLAZED_TERRACOTTA.cyan(), ModBlocks.PLATE_GLAZED_CYAN.get().asItem());
        plateRecipes(output, Items.GLAZED_TERRACOTTA.purple(), ModBlocks.PLATE_GLAZED_PURPLE.get().asItem());
        plateRecipes(output, Items.GLAZED_TERRACOTTA.blue(), ModBlocks.PLATE_GLAZED_BLUE.get().asItem());
        plateRecipes(output, Items.GLAZED_TERRACOTTA.brown(), ModBlocks.PLATE_GLAZED_BROWN.get().asItem());
        plateRecipes(output, Items.GLAZED_TERRACOTTA.green(), ModBlocks.PLATE_GLAZED_GREEN.get().asItem());
        plateRecipes(output, Items.GLAZED_TERRACOTTA.red(), ModBlocks.PLATE_GLAZED_RED.get().asItem());
        plateRecipes(output, Items.GLAZED_TERRACOTTA.black(), ModBlocks.PLATE_GLAZED_BLACK.get().asItem());
        // colored vase recipes
        coloredVaseRecipes(output, Items.DYE.white(), ModBlocks.VASE_WHITE.get().asItem());
        coloredVaseRecipes(output, Items.DYE.orange(), ModBlocks.VASE_ORANGE.get().asItem());
        coloredVaseRecipes(output, Items.DYE.magenta(), ModBlocks.VASE_MAGENTA.get().asItem());
        coloredVaseRecipes(output, Items.DYE.lightBlue(), ModBlocks.VASE_LIGHT_BLUE.get().asItem());
        coloredVaseRecipes(output, Items.DYE.yellow(), ModBlocks.VASE_YELLOW.get().asItem());
        coloredVaseRecipes(output, Items.DYE.lime(), ModBlocks.VASE_LIME.get().asItem());
        coloredVaseRecipes(output, Items.DYE.pink(), ModBlocks.VASE_PINK.get().asItem());
        coloredVaseRecipes(output, Items.DYE.gray(), ModBlocks.VASE_GRAY.get().asItem());
        coloredVaseRecipes(output, Items.DYE.lightGray(), ModBlocks.VASE_LIGHT_GRAY.get().asItem());
        coloredVaseRecipes(output, Items.DYE.cyan(), ModBlocks.VASE_CYAN.get().asItem());
        coloredVaseRecipes(output, Items.DYE.purple(), ModBlocks.VASE_PURPLE.get().asItem());
        coloredVaseRecipes(output, Items.DYE.blue(), ModBlocks.VASE_BLUE.get().asItem());
        coloredVaseRecipes(output, Items.DYE.brown(), ModBlocks.VASE_BROWN.get().asItem());
        coloredVaseRecipes(output, Items.DYE.green(), ModBlocks.VASE_GREEN.get().asItem());
        coloredVaseRecipes(output, Items.DYE.red(), ModBlocks.VASE_RED.get().asItem());
        coloredVaseRecipes(output, Items.DYE.black(), ModBlocks.VASE_BLACK.get().asItem());
        // colored jar recipes
        coloredJarRecipes(output, Items.DYE.white(), ModBlocks.JAR_WHITE.get().asItem());
        coloredJarRecipes(output, Items.DYE.orange(), ModBlocks.JAR_ORANGE.get().asItem());
        coloredJarRecipes(output, Items.DYE.magenta(), ModBlocks.JAR_MAGENTA.get().asItem());
        coloredJarRecipes(output, Items.DYE.lightBlue(), ModBlocks.JAR_LIGHT_BLUE.get().asItem());
        coloredJarRecipes(output, Items.DYE.yellow(), ModBlocks.JAR_YELLOW.get().asItem());
        coloredJarRecipes(output, Items.DYE.lime(), ModBlocks.JAR_LIME.get().asItem());
        coloredJarRecipes(output, Items.DYE.pink(), ModBlocks.JAR_PINK.get().asItem());
        coloredJarRecipes(output, Items.DYE.gray(), ModBlocks.JAR_GRAY.get().asItem());
        coloredJarRecipes(output, Items.DYE.lightGray(), ModBlocks.JAR_LIGHT_GRAY.get().asItem());
        coloredJarRecipes(output, Items.DYE.cyan(), ModBlocks.JAR_CYAN.get().asItem());
        coloredJarRecipes(output, Items.DYE.purple(), ModBlocks.JAR_PURPLE.get().asItem());
        coloredJarRecipes(output, Items.DYE.blue(), ModBlocks.JAR_BLUE.get().asItem());
        coloredJarRecipes(output, Items.DYE.brown(), ModBlocks.JAR_BROWN.get().asItem());
        coloredJarRecipes(output, Items.DYE.green(), ModBlocks.JAR_GREEN.get().asItem());
        coloredJarRecipes(output, Items.DYE.red(), ModBlocks.JAR_RED.get().asItem());
        coloredJarRecipes(output, Items.DYE.black(), ModBlocks.JAR_BLACK.get().asItem());
    }

    private void coloredJarRecipes(RecipeOutput output, Item dye, @NotNull Item result) {
        shaped(RecipeCategory.DECORATIONS, result, 8)
                .pattern("XXX")
                .pattern("X#X")
                .pattern("XXX")
                .define('#', dye)
                .define('X', ModBlocks.JAR_TERRACOTTA.get())
                .unlockedBy("has_jar", has(ModBlocks.JAR_TERRACOTTA.get()))
                .save(output, "crafting/ceramic/" + getItemName(result));
    }

    private void coloredVaseRecipes(RecipeOutput output, Item dye, @NotNull Item result) {
        shaped(RecipeCategory.DECORATIONS, result, 8)
                .pattern("XXX")
                .pattern("X#X")
                .pattern("XXX")
                .define('#', dye)
                .define('X', ModBlocks.VASE_TERRACOTTA.get())
                .unlockedBy("has_vase", has(ModBlocks.VASE_TERRACOTTA.get()))
                .save(output, "crafting/ceramic/" + getItemName(result));
    }

    private void plateRecipes(RecipeOutput output, Item ingredient, Item result) {
        RemainderShapelessRecipeBuilder.shapelessRemainderRecipe(RecipeCategory.DECORATIONS, result, 4)
                .addIngredient(ingredient)
                .addIngredient(ModItems.CHISEL_IRON.get())
                .unlockedBy("has_" + getItemName(ingredient),
                        InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CHISEL_IRON.get(), ingredient))
                .save(output, "crafting/ceramic/" + getItemName(result));
    }

    private void craftingGlass(RecipeOutput output) {
        // redstone infused glass
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.REDSTONE_INFUSED_GLASS.get(), 2)
                .pattern(" I ")
                .pattern("IGI")
                .pattern(" I ")
                .define('I', Items.REDSTONE)
                .define('G', Items.GLASS)
                .unlockedBy("has_redstone", InventoryChangeTrigger.TriggerInstance.hasItems(Items.REDSTONE))
                .save(output, "crafting/glass/infused/redstone");

        // glowing glass
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GLOWING_GLASS.get(), 2)
                .pattern(" I ")
                .pattern("IGI")
                .pattern(" I ")
                .define('I', Items.GLOW_INK_SAC)
                .define('G', Items.GLASS)
                .unlockedBy("has_glow_ink", InventoryChangeTrigger.TriggerInstance.hasItems(Items.GLOW_INK_SAC))
                .save(output, "crafting/glass/glowing/glow_ink");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GLOWING_GLASS.get(), 2)
                .pattern(" I ")
                .pattern("IGI")
                .pattern(" I ")
                .define('I', Items.GLOWSTONE_DUST)
                .define('G', Items.GLASS)
                .unlockedBy("has_glowstone_dust", InventoryChangeTrigger.TriggerInstance.hasItems(Items.GLOWSTONE_DUST))
                .save(output, "crafting/glass/glowing/glowstone_dust");

        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GLOWING_GLASS_BUTTON.get(), 1)
                .requires(ModBlocks.GLOWING_GLASS.get())
                .unlockedBy("has_glowing_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.GLOWING_GLASS.get()))
                .save(output, "crafting/glass/glowing/button");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GLOWING_GLASS_DOOR.get(), 3)
                .pattern("## ")
                .pattern("## ")
                .pattern("## ")
                .define('#', ModBlocks.GLOWING_GLASS.get())
                .unlockedBy("has_glowing_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.GLOWING_GLASS.get()))
                .save(output, "crafting/glass/glowing/door");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GLOWING_GLASS_FENCE.get(), 3)
                .pattern("#S#")
                .pattern("#S#")
                .define('#', ModBlocks.GLOWING_GLASS.get())
                .define('S', Items.STICK)
                .unlockedBy("has_glowing_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.GLOWING_GLASS.get()))
                .save(output, "crafting/glass/glowing/fence");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GLOWING_GLASS_FENCE_GATE.get(), 1)
                .pattern("S#S")
                .pattern("S#S")
                .define('#', ModBlocks.GLOWING_GLASS.get())
                .define('S', Items.STICK)
                .unlockedBy("has_glowing_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.GLOWING_GLASS.get()))
                .save(output, "crafting/glass/glowing/fence_gate");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GLOWING_GLASS_PANE.get(), 16)
                .pattern("###")
                .pattern("###")
                .define('#', ModBlocks.GLOWING_GLASS.get())
                .unlockedBy("has_glowing_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.GLOWING_GLASS.get()))
                .save(output, "crafting/glass/glowing/pane");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GLOWING_GLASS_PRESSURE_PLATE.get(), 1)
                .pattern("## ")
                .define('#', ModBlocks.GLOWING_GLASS.get())
                .unlockedBy("has_glowing_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.GLOWING_GLASS.get()))
                .save(output, "crafting/glass/glowing/pressure_plate");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GLOWING_GLASS_SLAB.get(), 6)
                .pattern("###")
                .define('#', ModBlocks.GLOWING_GLASS.get())
                .unlockedBy("has_glowing_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.GLOWING_GLASS.get()))
                .save(output, "crafting/glass/glowing/slab");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GLOWING_GLASS_STAIRS.get(), 4)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .define('#', ModBlocks.GLOWING_GLASS.get())
                .unlockedBy("has_glowing_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.GLOWING_GLASS.get()))
                .save(output, "crafting/glass/glowing/stairs");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GLOWING_GLASS_TRAPDOOR.get(), 2)
                .pattern("## ")
                .pattern("## ")
                .define('#', ModBlocks.GLOWING_GLASS.get())
                .unlockedBy("has_glowing_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.GLOWING_GLASS.get()))
                .save(output, "crafting/glass/glowing/trapdoor");

        RemainderShapedRecipeBuilder.shapedRemainderRecipe(ModBlocks.GLOWING_GLASS_WALL.get(), 6)
                .pattern("###")
                .pattern("###")
                .pattern("X  ")
                .define("#", Ingredient.of(ModBlocks.GLOWING_GLASS.get()))
                .define("X", Ingredient.of(ModItems.MARVER.get()))
                .unlockedBy("has_glowing_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.GLOWING_GLASS.get()))
                .save(output, "crafting/glass/glowing/wall");

        // reinforced glass
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.REINFORCED_GLASS.get(), 2)
                .pattern(" I ")
                .pattern("IGI")
                .pattern(" I ")
                .define('I', Items.QUARTZ)
                .define('G', Items.GLASS)
                .unlockedBy("has_quartz", InventoryChangeTrigger.TriggerInstance.hasItems(Items.QUARTZ))
                .save(output, "crafting/glass/reinforced/quartz");

        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.REINFORCED_GLASS_BUTTON.get(), 1)
                .requires(ModBlocks.REINFORCED_GLASS.get())
                .unlockedBy("has_reinforced_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.REINFORCED_GLASS.get()))
                .save(output, "crafting/glass/reinforced/button");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.REINFORCED_GLASS_DOOR.get(), 3)
                .pattern("## ")
                .pattern("## ")
                .pattern("## ")
                .define('#', ModBlocks.REINFORCED_GLASS.get())
                .unlockedBy("has_reinforced_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.REINFORCED_GLASS.get()))
                .save(output, "crafting/glass/reinforced/door");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.REINFORCED_GLASS_FENCE.get(), 3)
                .pattern("#S#")
                .pattern("#S#")
                .define('#', ModBlocks.REINFORCED_GLASS.get())
                .define('S', Items.STICK)
                .unlockedBy("has_reinforced_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.REINFORCED_GLASS.get()))
                .save(output, "crafting/glass/reinforced/fence");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.REINFORCED_GLASS_FENCE_GATE.get(), 1)
                .pattern("S#S")
                .pattern("S#S")
                .define('#', ModBlocks.REINFORCED_GLASS.get())
                .define('S', Items.STICK)
                .unlockedBy("has_reinforced_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.REINFORCED_GLASS.get()))
                .save(output, "crafting/glass/reinforced/fence_gate");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.REINFORCED_GLASS_PANE.get(), 16)
                .pattern("###")
                .pattern("###")
                .define('#', ModBlocks.REINFORCED_GLASS.get())
                .unlockedBy("has_reinforced_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.REINFORCED_GLASS.get()))
                .save(output, "crafting/glass/reinforced/pane");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.REINFORCED_GLASS_PRESSURE_PLATE.get(), 1)
                .pattern("## ")
                .define('#', ModBlocks.REINFORCED_GLASS.get())
                .unlockedBy("has_reinforced_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.REINFORCED_GLASS.get()))
                .save(output, "crafting/glass/reinforced/pressure_plate");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.REINFORCED_GLASS_SLAB.get(), 6)
                .pattern("###")
                .define('#', ModBlocks.REINFORCED_GLASS.get())
                .unlockedBy("has_reinforced_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.REINFORCED_GLASS.get()))
                .save(output, "crafting/glass/reinforced/slab");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.REINFORCED_GLASS_STAIRS.get(), 4)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .define('#', ModBlocks.REINFORCED_GLASS.get())
                .unlockedBy("has_reinforced_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.REINFORCED_GLASS.get()))
                .save(output, "crafting/glass/reinforced/stairs");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.REINFORCED_GLASS_TRAPDOOR.get(), 2)
                .pattern("## ")
                .pattern("## ")
                .define('#', ModBlocks.REINFORCED_GLASS.get())
                .unlockedBy("has_reinforced_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.REINFORCED_GLASS.get()))
                .save(output, "crafting/glass/reinforced/trapdoor");

        RemainderShapedRecipeBuilder.shapedRemainderRecipe(ModBlocks.REINFORCED_GLASS_WALL.get(), 6)
                .pattern("###")
                .pattern("###")
                .pattern("X  ")
                .define("#", Ingredient.of(ModBlocks.REINFORCED_GLASS.get()))
                .define("X", Ingredient.of(ModItems.MARVER.get()))
                .unlockedBy("has_reinforced_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.GLOWING_GLASS.get()))
                .save(output, "crafting/glass/reinforced/wall");

        // shifting glass
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SHIFTING_GLASS.get(), 2)
                .pattern(" I ")
                .pattern("IGI")
                .pattern(" I ")
                .define('I', Items.PRISMARINE_CRYSTALS)
                .define('G', Items.GLASS)
                .unlockedBy("has_prismarine_crystals", InventoryChangeTrigger.TriggerInstance.hasItems(Items.PRISMARINE_CRYSTALS))
                .save(output, "crafting/glass/shifting/prismarine_crystals");

        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SHIFTING_GLASS_BUTTON.get(), 1)
                .requires(ModBlocks.SHIFTING_GLASS.get())
                .unlockedBy("has_shifting_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.SHIFTING_GLASS.get()))
                .save(output, "crafting/glass/shifting/button");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SHIFTING_GLASS_DOOR.get(), 3)
                .pattern("## ")
                .pattern("## ")
                .pattern("## ")
                .define('#', ModBlocks.SHIFTING_GLASS.get())
                .unlockedBy("has_shifting_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.SHIFTING_GLASS.get()))
                .save(output, "crafting/glass/shifting/door");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SHIFTING_GLASS_FENCE.get(), 3)
                .pattern("#S#")
                .pattern("#S#")
                .define('#', ModBlocks.SHIFTING_GLASS.get())
                .define('S', Items.STICK)
                .unlockedBy("has_shifting_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.SHIFTING_GLASS.get()))
                .save(output, "crafting/glass/shifting/fence");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SHIFTING_GLASS_FENCE_GATE.get(), 1)
                .pattern("S#S")
                .pattern("S#S")
                .define('#', ModBlocks.SHIFTING_GLASS.get())
                .define('S', Items.STICK)
                .unlockedBy("has_shifting_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.SHIFTING_GLASS.get()))
                .save(output, "crafting/glass/shifting/fence_gate");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SHIFTING_GLASS_PANE.get(), 16)
                .pattern("###")
                .pattern("###")
                .define('#', ModBlocks.SHIFTING_GLASS.get())
                .unlockedBy("has_shifting_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.SHIFTING_GLASS.get()))
                .save(output, "crafting/glass/shifting/pane");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SHIFTING_GLASS_PRESSURE_PLATE.get(), 1)
                .pattern("## ")
                .define('#', ModBlocks.SHIFTING_GLASS.get())
                .unlockedBy("has_shifting_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.SHIFTING_GLASS.get()))
                .save(output, "crafting/glass/shifting/pressure_plate");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SHIFTING_GLASS_SLAB.get(), 6)
                .pattern("###")
                .define('#', ModBlocks.SHIFTING_GLASS.get())
                .unlockedBy("has_shifting_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.SHIFTING_GLASS.get()))
                .save(output, "crafting/glass/shifting/slab");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SHIFTING_GLASS_STAIRS.get(), 4)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .define('#', ModBlocks.SHIFTING_GLASS.get())
                .unlockedBy("has_shifting_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.SHIFTING_GLASS.get()))
                .save(output, "crafting/glass/shifting/stairs");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SHIFTING_GLASS_TRAPDOOR.get(), 2)
                .pattern("## ")
                .pattern("## ")
                .define('#', ModBlocks.SHIFTING_GLASS.get())
                .unlockedBy("has_shifting_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.SHIFTING_GLASS.get()))
                .save(output, "crafting/glass/shifting/trapdoor");

        RemainderShapedRecipeBuilder.shapedRemainderRecipe(ModBlocks.SHIFTING_GLASS_WALL.get(), 6)
                .pattern("###")
                .pattern("###")
                .pattern("X  ")
                .define("#", Ingredient.of(ModBlocks.SHIFTING_GLASS.get()))
                .define("X", Ingredient.of(ModItems.MARVER.get()))
                .unlockedBy("has_shifting_glass", InventoryChangeTrigger.TriggerInstance.hasItems(ModBlocks.GLOWING_GLASS.get()))
                .save(output, "crafting/glass/shifting/wall");

        // tinted glass
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TINTED_GLASS_BUTTON.get(), 1)
                .requires(Blocks.TINTED_GLASS)
                .unlockedBy("has_tinted_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Blocks.TINTED_GLASS))
                .save(output, "crafting/glass/tinted/button");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TINTED_GLASS_DOOR.get(), 3)
                .pattern("## ")
                .pattern("## ")
                .pattern("## ")
                .define('#', Blocks.TINTED_GLASS)
                .unlockedBy("has_tinted_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Blocks.TINTED_GLASS))
                .save(output, "crafting/glass/tinted/door");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TINTED_GLASS_FENCE.get(), 3)
                .pattern("#S#")
                .pattern("#S#")
                .define('#', Blocks.TINTED_GLASS)
                .define('S', Items.STICK)
                .unlockedBy("has_tinted_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Blocks.TINTED_GLASS))
                .save(output, "crafting/glass/tinted/fence");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TINTED_GLASS_FENCE_GATE.get(), 1)
                .pattern("S#S")
                .pattern("S#S")
                .define('#', Blocks.TINTED_GLASS)
                .define('S', Items.STICK)
                .unlockedBy("has_tinted_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Blocks.TINTED_GLASS))
                .save(output, "crafting/glass/tinted/fence_gate");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TINTED_GLASS_PANE.get(), 16)
                .pattern("###")
                .pattern("###")
                .define('#', Blocks.TINTED_GLASS)
                .unlockedBy("has_tinted_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Blocks.TINTED_GLASS))
                .save(output, "crafting/glass/tinted/pane");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TINTED_GLASS_PRESSURE_PLATE.get(), 1)
                .pattern("## ")
                .define('#', Blocks.TINTED_GLASS)
                .unlockedBy("has_tinted_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Blocks.TINTED_GLASS))
                .save(output, "crafting/glass/tinted/pressure_plate");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TINTED_GLASS_SLAB.get(), 6)
                .pattern("###")
                .define('#', Blocks.TINTED_GLASS)
                .unlockedBy("has_tinted_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Blocks.TINTED_GLASS))
                .save(output, "crafting/glass/tinted/slab");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TINTED_GLASS_STAIRS.get(), 4)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .define('#', Blocks.TINTED_GLASS)
                .unlockedBy("has_tinted_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Blocks.TINTED_GLASS))
                .save(output, "crafting/glass/tinted/stairs");

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TINTED_GLASS_TRAPDOOR.get(), 2)
                .pattern("## ")
                .pattern("## ")
                .define('#', Blocks.TINTED_GLASS)
                .unlockedBy("has_tinted_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Blocks.TINTED_GLASS))
                .save(output, "crafting/glass/tinted/trapdoor");

        RemainderShapedRecipeBuilder.shapedRemainderRecipe(ModBlocks.TINTED_GLASS_WALL.get(), 6)
                .pattern("###")
                .pattern("###")
                .pattern("X  ")
                .define("#", Ingredient.of(Blocks.TINTED_GLASS))
                .define("X", Ingredient.of(ModItems.MARVER.get()))
                .unlockedBy("has_tinted_glass", InventoryChangeTrigger.TriggerInstance.hasItems(Blocks.TINTED_GLASS))
                .save(output, "crafting/glass/tinted/wall");
    }

    private void glassblowingTools(RecipeOutput output) {
        shaped(RecipeCategory.TOOLS, ModItems.MARVER.get(), 1)
                .pattern("I")
                .pattern("B")
                .pattern("S")
                .define('I', Items.IRON_INGOT)
                .define('B', Items.IRON_BARS)
                .define('S', Items.STICK)
                .unlockedBy("has_iron_ingot", InventoryChangeTrigger.TriggerInstance.hasItems(Items.IRON_INGOT))
                .save(output, "crafting/glassblower_tools/marver");

        shaped(RecipeCategory.TOOLS, ModItems.GLASSBLOWER_SHEARS.get(), 1)
                .pattern("S")
                .pattern("I")
                .pattern("I")
                .define('I', Items.IRON_INGOT)
                .define('S', Items.SHEARS)
                .unlockedBy("has_shears", InventoryChangeTrigger.TriggerInstance.hasItems(Items.SHEARS))
                .save(output, "crafting/glassblower_tools/glassblower_shears");

        shaped(RecipeCategory.TOOLS, ModItems.GLASSBLOWING_PIPE.get(), 1)
                .pattern("B")
                .pattern("I")
                .define('B', Items.IRON_BARS)
                .define('I', Items.IRON_INGOT)
                .unlockedBy("has_iron_bars", InventoryChangeTrigger.TriggerInstance.hasItems(Items.IRON_BARS))
                .save(output, "crafting/glassblower_tools/glassblowing_pipe");
    }

    private void jobBlockRecipes(RecipeOutput output) {
        shaped(RecipeCategory.DECORATIONS, ModBlocks.GLASS_KILN_BLOCK.get(), 1)
                .pattern("III")
                .pattern("DFD")
                .pattern("DDD")
                .define('I', Items.IRON_INGOT)
                .define('F', Items.FURNACE)
                .define('D', Items.DEEPSLATE_BRICKS)
                .unlockedBy("has_deepslate_bricks", InventoryChangeTrigger.TriggerInstance.hasItems(Items.DEEPSLATE_BRICKS))
                .save(output, "crafting/job_blocks/glass_kiln");

        shaped(RecipeCategory.DECORATIONS, ModBlocks.WHEEL_CART.get(), 1)
                .pattern("F F")
                .pattern("LLL")
                .pattern("W W")
                .define('F', ItemTags.WOODEN_FENCES)
                .define('L', ItemTags.LOGS)
                .define('W', ItemTags.WOODEN_TRAPDOORS)
                .unlockedBy("has_logs", has(ItemTags.LOGS))
                .save(output, "crafting/job_blocks/wheel_cart");
    }
}