package com.github.warrentode.todevillagers.compat.jei;

import com.github.warrentode.todevillagers.block.ModBlocks;
import com.github.warrentode.todevillagers.block.custom.ceramics_table.screens.CeramicKilnScreen;
import com.github.warrentode.todevillagers.block.custom.glasskiln.screens.GlassKilnScreen;
import com.github.warrentode.todevillagers.recipes.ModRecipes;
import com.github.warrentode.todevillagers.recipes.ceramic.CeramicRecipe;
import com.github.warrentode.todevillagers.recipes.glassblowing.GlassblowingRecipe;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.recipe.types.IRecipeType;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RecipesReceivedEvent;
import net.neoforged.neoforge.event.OnDatapackSyncEvent;
import org.jetbrains.annotations.NotNull;

import java.util.List;

import static com.github.warrentode.todevillagers.TodeVillagers.MODID;

@JeiPlugin
public class ModJEIPlugin implements IModPlugin {
    private static RecipeMap syncedRecipes = RecipeMap.EMPTY;

    public static final IRecipeType<RecipeHolder<@NotNull GlassblowingRecipe>> GLASSBLOWING_JEI =
            createRecipeHolderType("glassblowing_jei");

    public static final IRecipeType<RecipeHolder<@NotNull CeramicRecipe>> CERAMIC_JEI =
            createRecipeHolderType("ceramic_jei");

    @Override
    public void registerCategories(@NotNull IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(new GlassblowingRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new CeramicRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
    }

    @Override
    public void registerRecipes(@NotNull IRecipeRegistration registration) {
        registration.addRecipes(GLASSBLOWING_JEI, this.getRecipes(syncedRecipes, ModRecipes.RECIPE_TYPE_GLASSBLOWING.get()));
        registration.addRecipes(CERAMIC_JEI, this.getRecipes(syncedRecipes, ModRecipes.RECIPE_TYPE_CERAMIC.get()));
    }

    @Override
    public void registerGuiHandlers(@NotNull IGuiHandlerRegistration registration) {
        registration.addRecipeClickArea(GlassKilnScreen.class, 85, 44, 25, 17, GLASSBLOWING_JEI);
        registration.addRecipeClickArea(CeramicKilnScreen.class, 85, 44, 25, 17, CERAMIC_JEI);
    }

    @Override
    public void registerRecipeCatalysts(@NotNull IRecipeCatalystRegistration registration) {
        registration.addCraftingStation(GLASSBLOWING_JEI, new ItemStack(ModBlocks.GLASS_KILN_BLOCK));
        registration.addCraftingStation(CERAMIC_JEI, new ItemStack(ModBlocks.CERAMICS_TABLE));
    }

    // From Occultism
    // Under MIT License
    @SuppressWarnings({"unchecked", "rawtypes"})
    private <I extends RecipeInput, T extends Recipe<@NotNull I>> @NotNull List<RecipeHolder<@NotNull T>> getRecipes(@NotNull RecipeMap recipeMap, RecipeType<@NotNull T> type) {
        return (List) recipeMap.byType(type);
    }

    @Override
    public @NotNull Identifier getPluginUid() {
        return Identifier.fromNamespaceAndPath(MODID, "jei_plugin");
    }

    public static <T> @NotNull IRecipeType<T> createRecipeHolderType(String path) {
        //noinspection unchecked
        return (IRecipeType<T>) IRecipeType.create(Identifier.fromNamespaceAndPath(MODID, path), RecipeHolder.class);
    }

    @EventBusSubscriber(modid = MODID)
    public static class ServerRecipeSync {
        @SubscribeEvent
        public static void onDatapackSync(@NotNull OnDatapackSyncEvent event) {
            event.sendRecipes(ModRecipes.RECIPE_TYPE_GLASSBLOWING.get());
            event.sendRecipes(ModRecipes.RECIPE_TYPE_CERAMIC.get());
        }
    }

    @EventBusSubscriber(modid = MODID, value = Dist.CLIENT)
    public static class ClientRecipeSync {
        @SubscribeEvent
        public static void onRecipeReceived(RecipesReceivedEvent event) {
            if (ModList.get().isLoaded("jei")) {
                syncedRecipes = event.getRecipeMap();
            }
        }
    }
}