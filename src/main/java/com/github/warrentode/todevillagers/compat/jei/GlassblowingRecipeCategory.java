package com.github.warrentode.todevillagers.compat.jei;

import com.github.warrentode.todevillagers.block.ModBlocks;
import com.github.warrentode.todevillagers.recipes.glassblowing.GlassblowingRecipe;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.category.IRecipeCategory;
import mezz.jei.api.recipe.types.IRecipeType;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.Nullable;

import java.util.List;

import static com.github.warrentode.todevillagers.TodeVillagers.MODID;

public class GlassblowingRecipeCategory implements IRecipeCategory<RecipeHolder<@NotNull GlassblowingRecipe>> {
    public static final Identifier TEXTURE =
            Identifier.fromNamespaceAndPath(MODID, "textures/gui/kiln_jei_gui.png");
    private final IDrawable icon;
    private final IDrawable overlay;

    public GlassblowingRecipeCategory(@NotNull IGuiHelper helper) {
        this.overlay = helper.createDrawable(TEXTURE, 4, 5, 118, 70);
        this.icon = helper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(ModBlocks.GLASS_KILN_BLOCK));
    }

    @Override
    public @NotNull IRecipeType<RecipeHolder<@NotNull GlassblowingRecipe>> getRecipeType() {
        return ModJEIPlugin.GLASSBLOWING_JEI;
    }

    @Override
    public @NotNull Component getTitle() {
        return Component.translatable("block.todevillagers.glass_kiln");
    }

    @Override
    public int getWidth() {
        return 118;
    }

    @Override
    public int getHeight() {
        return 70;
    }

    @Override
    public @Nullable IDrawable getIcon() {
        return icon;
    }

    @Override
    public void setRecipe(@NotNull IRecipeLayoutBuilder builder, @NotNull RecipeHolder<@NotNull GlassblowingRecipe> recipe, @NotNull IFocusGroup focuses) {
        GlassblowingRecipe glassblowingRecipe = recipe.value();
        List<Ingredient> ingredients = glassblowingRecipe.getIngredients();

        //noinspection SizeReplaceableByIsEmpty
        if (ingredients.size() > 0) {
            builder.addInputSlot(8, 5).add(ingredients.get(0));
        }
        if (ingredients.size() > 1) {
            builder.addInputSlot(27, 5).add(ingredients.get(1));
        }
        if (ingredients.size() > 2) {
            builder.addInputSlot(8, 24).add(ingredients.get(2));
        }
        if (ingredients.size() > 3) {
            builder.addInputSlot(27, 24).add(ingredients.get(3));
        }

        builder.addOutputSlot(87, 33).add(glassblowingRecipe.getResultItem());
    }

    @Override
    public void draw(@NotNull RecipeHolder<@NotNull GlassblowingRecipe> recipe, @NotNull IRecipeSlotsView recipeSlotsView, @NotNull GuiGraphicsExtractor guiGraphics, double mouseX, double mouseY) {
        this.overlay.draw(guiGraphics, 0, 0);
    }
}