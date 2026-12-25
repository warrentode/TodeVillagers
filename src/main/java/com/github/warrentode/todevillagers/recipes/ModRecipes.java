package com.github.warrentode.todevillagers.recipes;

import com.github.warrentode.todevillagers.recipes.ceramic.CeramicRecipe;
import com.github.warrentode.todevillagers.recipes.glassblowing.GlassblowingRecipe;
import com.github.warrentode.todevillagers.recipes.remainder.RemainderShapedRecipe;
import com.github.warrentode.todevillagers.recipes.remainder.RemainderShapelessRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;

import static com.github.warrentode.todevillagers.TodeVillagers.MODID;

public class ModRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS = DeferredRegister.create(Registries.RECIPE_SERIALIZER, MODID);
    public static final DeferredRegister<RecipeType<?>> RECIPE_TYPE = DeferredRegister.create(Registries.RECIPE_TYPE, MODID);

    public static final DeferredHolder<RecipeSerializer<?>, @NotNull RecipeSerializer<@NotNull GlassblowingRecipe>> GLASSBLOWING_SERIALIZER = SERIALIZERS.register("glassblowing", () -> GlassblowingRecipe.SERIALIZER);
    public static final DeferredHolder<RecipeType<?>, @NotNull RecipeType<@NotNull GlassblowingRecipe>> RECIPE_TYPE_GLASSBLOWING = RECIPE_TYPE.register("glassblowing", () -> GlassblowingRecipe.Type.INSTANCE);

    public static final DeferredHolder<RecipeSerializer<?>, @NotNull RecipeSerializer<@NotNull CeramicRecipe>> CERAMIC_SERIALIZER = SERIALIZERS.register("", () -> CeramicRecipe.SERIALIZER);
    public static final DeferredHolder<RecipeType<?>, @NotNull RecipeType<@NotNull CeramicRecipe>> RECIPE_TYPE_CERAMIC = RECIPE_TYPE.register("ceramic", () -> CeramicRecipe.Type.INSTANCE);

    public static final DeferredHolder<RecipeSerializer<?>, @NotNull RecipeSerializer<@NotNull RemainderShapedRecipe>> REMAINDER_SHAPED_SERIALIZER = SERIALIZERS.register("crafting_shaped_remainder", () -> RemainderShapedRecipe.SERIALIZER);
    public static final DeferredHolder<RecipeSerializer<?>, @NotNull RecipeSerializer<@NotNull RemainderShapelessRecipe>> REMAINDER_SHAPELESS_SERIALIZER = SERIALIZERS.register("crafting_shapeless_remainder", () -> RemainderShapelessRecipe.SERIALIZER);

    public static void register(IEventBus eventBus) {
        SERIALIZERS.register(eventBus);
        RECIPE_TYPE.register(eventBus);
    }
}