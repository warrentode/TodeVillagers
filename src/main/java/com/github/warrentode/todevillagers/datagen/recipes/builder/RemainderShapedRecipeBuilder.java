package com.github.warrentode.todevillagers.datagen.recipes.builder;

import com.github.warrentode.todevillagers.recipes.remainder.RemainderShapedRecipe;
import com.google.common.collect.Maps;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeUnlockAdvancementBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;

import static com.github.warrentode.todevillagers.TodeVillagers.MODID;

public class RemainderShapedRecipeBuilder implements RecipeBuilder {
    private CraftingBookCategory category;
    private final Item result;
    private final int count;
    private String group = ""; // NEW
    private final List<String> pattern = new ArrayList<>();
    private final RecipeUnlockAdvancementBuilder advancement = new RecipeUnlockAdvancementBuilder();
    private final Map<Character, Ingredient> keyMap = Maps.newHashMap();
    private boolean hasCriteria;

    private RemainderShapedRecipeBuilder(@NotNull ItemLike resultIn, int countIn) {
        this.result = resultIn.asItem();
        this.count = countIn;
        this.category = CraftingBookCategory.MISC;
    }

    public static @NotNull RemainderShapedRecipeBuilder shapedRemainderRecipe(ItemLike result, int count) {
        return new RemainderShapedRecipeBuilder(result, count);
    }

    public RemainderShapedRecipeBuilder setRecipeBookCategory(CraftingBookCategory category) {
        this.category = category;
        return this;
    }

    public RemainderShapedRecipeBuilder setGroup(String groupIn) {
        this.group = groupIn;
        return this;
    }

    @Override
    public @NotNull RemainderShapedRecipeBuilder group(@Nullable String groupIn) {
        this.group = Objects.requireNonNullElse(groupIn, "");
        return this;
    }

    public RemainderShapedRecipeBuilder pattern(String... patternRows) {
        Collections.addAll(this.pattern, patternRows); // append instead of overwrite
        return this;
    }

    public RemainderShapedRecipeBuilder define(@NotNull String symbol, Ingredient ingredient) {
        if (symbol.length() != 1) throw new IllegalArgumentException("Key symbol must be a single character");
        keyMap.put(symbol.charAt(0), ingredient);
        return this;
    }

    @Override
    public @NotNull RemainderShapedRecipeBuilder unlockedBy(@NotNull String criterionName, @NotNull Criterion<?> criterionTrigger) {
        this.advancement.unlockedBy(criterionName, criterionTrigger);
        this.hasCriteria = true;
        return this;
    }

    @Override
    public ResourceKey<Recipe<?>> defaultId() {
        Identifier location = Objects.requireNonNull(BuiltInRegistries.ITEM.getKey(result));
        return ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(MODID, "shaped_remainder/" + location.getPath()));
    }

    public void save(RecipeOutput output, Identifier id) {
        this.save(output, ResourceKey.create(Registries.RECIPE, id));
    }

    @Override
    public void save(RecipeOutput output, @NotNull ResourceKey<Recipe<?>> id) {
        RemainderShapedRecipe recipe = new RemainderShapedRecipe(
                new Recipe.CommonInfo(true),
                new CraftingRecipe.CraftingBookInfo(category, group),
                ShapedRecipePattern.of(keyMap, pattern),
                new ItemStackTemplate(result, count)
        );

        AdvancementHolder advancementHolder = hasCriteria
                ? advancement.build(output, id, (String) null)
                : null;

        output.accept(id, recipe, advancementHolder);
    }
}