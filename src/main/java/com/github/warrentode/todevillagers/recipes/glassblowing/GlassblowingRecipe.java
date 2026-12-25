package com.github.warrentode.todevillagers.recipes.glassblowing;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

import static com.github.warrentode.todevillagers.TodeVillagers.MODID;

public class GlassblowingRecipe implements Recipe<@NotNull RecipeInput> {
    public static final int INPUT_SLOTS = 4;

    private final Recipe.CommonInfo commonInfo;
    private final String group;
    private final List<Ingredient> ingredients;
    private final ItemStackTemplate result;
    private final float experience;
    private final int glassblowingTime;

    public static final MapCodec<GlassblowingRecipe> MAP_CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    Recipe.CommonInfo.MAP_CODEC.forGetter(recipe -> recipe.commonInfo),
                    Codec.STRING.fieldOf("group").orElse("").forGetter(recipe -> recipe.group),
                    Ingredient.CODEC.listOf().fieldOf("ingredients").forGetter(recipe -> recipe.ingredients),
                    ItemStackTemplate.CODEC.fieldOf("result").forGetter(recipe -> recipe.result),
                    Codec.FLOAT.optionalFieldOf("experience", 0.0F).forGetter(recipe -> recipe.experience),
                    Codec.INT.optionalFieldOf("glassblowingTime", 100).forGetter(recipe -> recipe.glassblowingTime)
            ).apply(instance, GlassblowingRecipe::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, GlassblowingRecipe> STREAM_CODEC =
            StreamCodec.composite(
                    Recipe.CommonInfo.STREAM_CODEC,
                    recipe -> recipe.commonInfo,
                    ByteBufCodecs.STRING_UTF8,
                    recipe -> recipe.group,
                    Ingredient.CONTENTS_STREAM_CODEC.apply(ByteBufCodecs.list()),
                    recipe -> recipe.ingredients,
                    ItemStackTemplate.STREAM_CODEC,
                    recipe -> recipe.result,
                    ByteBufCodecs.FLOAT,
                    recipe -> recipe.experience,
                    ByteBufCodecs.VAR_INT,
                    recipe -> recipe.glassblowingTime,
                    GlassblowingRecipe::new
            );

    public static final RecipeSerializer<@NotNull GlassblowingRecipe> SERIALIZER =
            new RecipeSerializer<>(MAP_CODEC, STREAM_CODEC);

    public GlassblowingRecipe(Recipe.CommonInfo commonInfo, String group,
                              List<Ingredient> ingredients, ItemStackTemplate result,
                              float experience, int glassblowingTime) {
        this.commonInfo = commonInfo;
        this.group = group;
        this.ingredients = ingredients;
        this.result = result;
        this.experience = experience;
        this.glassblowingTime = glassblowingTime;
    }

    /**
     * @noinspection unused
     */
    public @NotNull List<Ingredient> getIngredients() {
        return this.ingredients;
    }

    public @NotNull ItemStack getResultItem() {
        return this.result.create();
    }

    public float getExperience() {
        return this.experience;
    }

    public int getGlassblowingTime() {
        return this.glassblowingTime;
    }

    @Override
    public @NotNull String group() {
        return this.group;
    }

    @Override
    public boolean showNotification() {
        return this.commonInfo.showNotification();
    }

    @Override
    public boolean matches(@NotNull RecipeInput input, @NotNull Level level) {
        List<ItemStack> inputs = new ArrayList<>();
        int i = 0;

        for (int j = 0; j < Math.min(INPUT_SLOTS, input.size()); ++j) {
            ItemStack stack = input.getItem(j);
            if (!stack.isEmpty()) {
                ++i;
                inputs.add(stack);
            }
        }

        return i == this.ingredients.size()
                && matchesIngredients(inputs, 0, new boolean[inputs.size()]);
    }

    private boolean matchesIngredients(List<ItemStack> inputs, int ingredientIndex, boolean[] used) {
        if (ingredientIndex == this.ingredients.size()) {
            return true;
        }

        Ingredient ingredient = this.ingredients.get(ingredientIndex);

        for (int slot = 0; slot < inputs.size(); ++slot) {
            if (!used[slot] && ingredient.test(inputs.get(slot))) {
                used[slot] = true;

                if (matchesIngredients(inputs, ingredientIndex + 1, used)) {
                    return true;
                }

                used[slot] = false;
            }
        }

        return false;
    }

    @Override
    public @NotNull ItemStack assemble(@NotNull RecipeInput input) {
        return this.result.create();
    }

    /** @noinspection NullableProblems */
    @Override
    public @NotNull RecipeSerializer<? extends Recipe<@NotNull RecipeInput>> getSerializer() {
        return SERIALIZER;
    }

    /** @noinspection NullableProblems */
    @Override
    public @NotNull RecipeType<? extends Recipe<@NotNull RecipeInput>> getType() {
        return Type.INSTANCE;
    }

    @Override
    public @NotNull PlacementInfo placementInfo() {
        return PlacementInfo.NOT_PLACEABLE;
    }

    @Override
    public @NotNull RecipeBookCategory recipeBookCategory() {
        return RecipeBookCategories.CRAFTING_MISC;
    }

    public static class Type {
        public static final RecipeType<@NotNull GlassblowingRecipe> INSTANCE =
                RecipeType.simple(Identifier.fromNamespaceAndPath(MODID, "glassblowing"));

        @SuppressWarnings("unused")
        public static final String ID = "glassblowing";

        /** @noinspection unused */
        private Type() {
        }
    }
}