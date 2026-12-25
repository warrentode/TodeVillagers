package com.github.warrentode.todevillagers.recipes.remainder;

import com.github.warrentode.todevillagers.utils.IngredientRemainderUtil;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.ShapelessCraftingRecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;


public class RemainderShapelessRecipe extends NormalCraftingRecipe {
    private final List<Ingredient> ingredients;
    private final ItemStackTemplate result;

    public static final MapCodec<RemainderShapelessRecipe> MAP_CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    Recipe.CommonInfo.MAP_CODEC.forGetter(recipe -> recipe.commonInfo),
                    CraftingRecipe.CraftingBookInfo.MAP_CODEC.forGetter(recipe -> recipe.bookInfo),
                    ItemStackTemplate.CODEC.fieldOf("result").forGetter(recipe -> recipe.result),
                    Ingredient.CODEC.listOf().fieldOf("ingredients").forGetter(recipe -> recipe.ingredients)
            ).apply(instance, RemainderShapelessRecipe::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, RemainderShapelessRecipe> STREAM_CODEC =
            StreamCodec.composite(
                    Recipe.CommonInfo.STREAM_CODEC,
                    recipe -> recipe.commonInfo,
                    CraftingRecipe.CraftingBookInfo.STREAM_CODEC,
                    recipe -> recipe.bookInfo,
                    ItemStackTemplate.STREAM_CODEC,
                    recipe -> recipe.result,
                    Ingredient.CONTENTS_STREAM_CODEC.apply(ByteBufCodecs.list()),
                    recipe -> recipe.ingredients,
                    RemainderShapelessRecipe::new
            );

    public static final RecipeSerializer<@NotNull RemainderShapelessRecipe> SERIALIZER =
            new RecipeSerializer<>(MAP_CODEC, STREAM_CODEC);

    public RemainderShapelessRecipe(Recipe.CommonInfo commonInfo,
                                    CraftingRecipe.CraftingBookInfo bookInfo,
                                    ItemStackTemplate result,
                                    List<Ingredient> ingredients) {
        super(commonInfo, bookInfo);
        this.result = result;
        this.ingredients = ingredients;
    }

    public List<Ingredient> getIngredients() {
        return this.ingredients;
    }

    public ItemStackTemplate result() {
        return this.result;
    }

    @Override
    public boolean matches(@NotNull CraftingInput input, @NotNull Level level) {
        List<ItemStack> stacks = new ArrayList<>();

        for (int slot = 0; slot < input.size(); ++slot) {
            ItemStack stack = input.getItem(slot);

            if (!stack.isEmpty()) {
                stacks.add(stack);
            }
        }

        if (stacks.size() != this.ingredients.size()) {
            return false;
        }

        return this.matchesIngredients(stacks, 0, new boolean[stacks.size()]);
    }

    private boolean matchesIngredients(List<ItemStack> stacks, int ingredientIndex, boolean[] used) {
        if (ingredientIndex == this.ingredients.size()) {
            return true;
        }

        Ingredient ingredient = this.ingredients.get(ingredientIndex);

        for (int slot = 0; slot < stacks.size(); ++slot) {
            if (!used[slot] && ingredient.test(stacks.get(slot))) {
                used[slot] = true;

                if (this.matchesIngredients(stacks, ingredientIndex + 1, used)) {
                    return true;
                }

                used[slot] = false;
            }
        }

        return false;
    }

    @Override
    public @NotNull ItemStack assemble(@NotNull CraftingInput input) {
        return this.result.create();
    }

    @Override
    protected @NotNull PlacementInfo createPlacementInfo() {
        return PlacementInfo.create(this.ingredients);
    }

    @Override
    public @NotNull List<RecipeDisplay> display() {
        return List.of(
                new ShapelessCraftingRecipeDisplay(
                        this.ingredients.stream()
                                .map(Ingredient::display)
                                .toList(),
                        new SlotDisplay.ItemStackSlotDisplay(this.result),
                        new SlotDisplay.ItemSlotDisplay(Items.CRAFTING_TABLE)
                )
        );
    }

    // --- Custom remainder handling ---
    @Override
    public @NotNull NonNullList<ItemStack> getRemainingItems(@NotNull CraftingInput input) {
        NonNullList<ItemStack> remaining = NonNullList.withSize(input.size(), ItemStack.EMPTY);

        for (int slot = 0; slot < input.size(); ++slot) {
            ItemStack stack = input.getItem(slot);
            remaining.set(slot, IngredientRemainderUtil.getRemainder(stack));
        }

        return remaining;
    }

    @Override
    public @NotNull RecipeSerializer<@NotNull RemainderShapelessRecipe> getSerializer() {
        return SERIALIZER;
    }
}