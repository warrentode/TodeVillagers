package com.github.warrentode.todevillagers.recipes.ceramic;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class CeramicRecipe implements Recipe<@NotNull RecipeInput> {
    public static final int INPUT_SLOTS = 4;

    public static final MapCodec<CeramicRecipe> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Recipe.CommonInfo.MAP_CODEC.forGetter(recipe -> recipe.commonInfo),
            Codec.STRING.optionalFieldOf("group", "").forGetter(recipe -> recipe.group),
            Ingredient.CODEC.listOf().fieldOf("ingredients").forGetter(recipe -> recipe.ingredients),
            ItemStackTemplate.CODEC.fieldOf("result").forGetter(recipe -> recipe.result),
            Codec.FLOAT.optionalFieldOf("experience", 0.0F).forGetter(recipe -> recipe.experience),
            Codec.INT.optionalFieldOf("ceramicKilnTime", 100).forGetter(recipe -> recipe.ceramicKilnTime)
    ).apply(instance, CeramicRecipe::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, CeramicRecipe> STREAM_CODEC = StreamCodec.of(
            (buf, recipe) -> {
                Recipe.CommonInfo.STREAM_CODEC.encode(buf, recipe.commonInfo);
                buf.writeUtf(recipe.group);
                buf.writeVarInt(recipe.ingredients.size());

                for (Ingredient ingredient : recipe.ingredients) {
                    Ingredient.CONTENTS_STREAM_CODEC.encode(buf, ingredient);
                }

                ItemStackTemplate.STREAM_CODEC.encode(buf, recipe.result);
                buf.writeFloat(recipe.experience);
                buf.writeVarInt(recipe.ceramicKilnTime);
            },
            buf -> {
                Recipe.CommonInfo commonInfo = Recipe.CommonInfo.STREAM_CODEC.decode(buf);
                String group = buf.readUtf();
                int i = buf.readVarInt();
                NonNullList<Ingredient> ingredients = NonNullList.create();

                for (int j = 0; j < i; ++j) {
                    ingredients.add(Ingredient.CONTENTS_STREAM_CODEC.decode(buf));
                }

                ItemStackTemplate result = ItemStackTemplate.STREAM_CODEC.decode(buf);
                float experience = buf.readFloat();
                int ceramicKilnTime = buf.readVarInt();

                return new CeramicRecipe(commonInfo, group, ingredients, result, experience, ceramicKilnTime);
            }
    );

    public static final RecipeSerializer<@NotNull CeramicRecipe> SERIALIZER = new RecipeSerializer<>(MAP_CODEC, STREAM_CODEC);

    private final Recipe.CommonInfo commonInfo;
    private final String group;
    private final NonNullList<Ingredient> ingredients;
    private final ItemStackTemplate result;
    private final float experience;
    private final int ceramicKilnTime;

    public CeramicRecipe(Recipe.CommonInfo commonInfo, String group, List<Ingredient> ingredients, ItemStackTemplate result, float experience, int ceramicKilnTime) {
        this.commonInfo = commonInfo;
        this.group = group;
        this.ingredients = NonNullList.create();
        this.ingredients.addAll(ingredients);

        this.result = result;
        this.experience = experience;
        this.ceramicKilnTime = ceramicKilnTime;
    }

    @Override
    public @NotNull String group() {
        return this.group;
    }

    /**
     * @noinspection unused
     */
    public @NotNull NonNullList<Ingredient> getIngredients() {
        return this.ingredients;
    }

    public @NotNull ItemStack getResultItem() {
        return this.result.create();
    }

    public float getExperience() {
        return this.experience;
    }

    public int getCeramicKilnTime() {
        return this.ceramicKilnTime;
    }

    @Override
    public @NotNull ItemStack assemble(@NotNull RecipeInput inventory) {
        return this.result.create();
    }

    @Override
    public boolean matches(@NotNull RecipeInput inventory, @NotNull Level level) {
        List<ItemStack> inputs = new ArrayList<>();
        int i = 0;

        for (int j = 0; j < Math.min(INPUT_SLOTS, inventory.size()); ++j) {
            ItemStack stack = inventory.getItem(j);
            if (!stack.isEmpty()) {
                ++i;
                inputs.add(stack);
            }
        }

        return i == this.ingredients.size() && findMatches(inputs, new ArrayList<>(this.ingredients), 0);
    }

    private static boolean findMatches(List<ItemStack> inputs, List<Ingredient> ingredients, int index) {
        if (index >= ingredients.size()) {
            return true;
        }

        Ingredient ingredient = ingredients.get(index);

        for (int i = 0; i < inputs.size(); ++i) {
            ItemStack stack = inputs.remove(i);

            if (ingredient.test(stack) && findMatches(inputs, ingredients, index + 1)) {
                return true;
            }

            inputs.add(i, stack);
        }

        return false;
    }

    @Override
    public @NotNull PlacementInfo placementInfo() {
        return PlacementInfo.NOT_PLACEABLE;
    }

    @Override
    public @NotNull RecipeSerializer<@NotNull CeramicRecipe> getSerializer() {
        return SERIALIZER;
    }

    @Override
    public @NotNull RecipeType<@NotNull CeramicRecipe> getType() {
        return Type.INSTANCE;
    }

    @Override
    public @NotNull RecipeBookCategory recipeBookCategory() {
        return RecipeBookCategories.CRAFTING_MISC;
    }

    @Override
    public boolean showNotification() {
        return this.commonInfo.showNotification();
    }

    public static class Type implements RecipeType<@NotNull CeramicRecipe> {
        public static final Type INSTANCE = new Type();
        @SuppressWarnings("unused")
        public static final String ID = "ceramic";

        private Type() {
        }
    }
}