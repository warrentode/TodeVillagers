package com.github.warrentode.todevillagers.datagen.recipes.builder;

import com.github.warrentode.todevillagers.recipes.remainder.RemainderShapelessRecipe;
import com.google.common.collect.Lists;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeUnlockAdvancementBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Objects;
import java.util.function.Function;

import static com.github.warrentode.todevillagers.TodeVillagers.MODID;

public class RemainderShapelessRecipeBuilder implements RecipeBuilder {
    private final RecipeCategory category;
    private final List<Function<HolderGetter<Item>, Ingredient>> ingredients = Lists.newArrayList();
    private final Item result;
    private final int count;
    private String group = "";
    private final RecipeUnlockAdvancementBuilder advancement = new RecipeUnlockAdvancementBuilder();
    private ItemLike[] anyIngredientItems;
    private boolean hasCriteria;

    private RemainderShapelessRecipeBuilder(RecipeCategory category, @NotNull ItemLike resultIn, int countIn) {
        this.result = resultIn.asItem();
        this.count = countIn;
        this.category = category;
    }

    public static @NotNull RemainderShapelessRecipeBuilder shapelessRemainderRecipe(RecipeCategory category, ItemLike result, int count) {
        return new RemainderShapelessRecipeBuilder(category, result, count);
    }

    public RemainderShapelessRecipeBuilder addIngredient(TagKey<Item> tagIn) {
        this.ingredients.add(items -> Ingredient.of(items.getOrThrow(tagIn)));
        return this;
    }

    public RemainderShapelessRecipeBuilder addIngredient(ItemLike itemIn) {
        return addIngredient(itemIn, 1);
    }

    public RemainderShapelessRecipeBuilder addIngredient(ItemLike itemIn, int quantity) {
        return addIngredient(Ingredient.of(itemIn), quantity);
    }

    public RemainderShapelessRecipeBuilder addIngredient(Ingredient ingredientIn) {
        return addIngredient(ingredientIn, 1);
    }

    public RemainderShapelessRecipeBuilder addIngredient(Ingredient ingredientIn, int quantity) {
        for (int i = 0; i < quantity; ++i) {
            this.ingredients.add(items -> ingredientIn);
        }
        return this;
    }

    @Override
    public @NotNull RemainderShapelessRecipeBuilder unlockedBy(@NotNull String criterionName, @NotNull Criterion<?> criterionTrigger) {
        this.advancement.unlockedBy(criterionName, criterionTrigger);
        this.hasCriteria = true;
        return this;
    }

    public RemainderShapelessRecipeBuilder unlockedByItems(String criterionName, ItemLike... items) {
        return unlockedBy(criterionName, InventoryChangeTrigger.TriggerInstance.hasItems(items));
    }

    public RemainderShapelessRecipeBuilder unlockedByAnyIngredient(ItemLike... items) {
        this.anyIngredientItems = items;
        this.hasCriteria = true;
        return this;
    }

    @Override
    public @NotNull RemainderShapelessRecipeBuilder group(@Nullable String groupIn) {
        this.group = Objects.requireNonNullElse(groupIn, "");
        return this;
    }

    @Override
    public ResourceKey<Recipe<?>> defaultId() {
        Identifier location = Objects.requireNonNull(BuiltInRegistries.ITEM.getKey(result));
        return ResourceKey.create(Registries.RECIPE,
                Identifier.fromNamespaceAndPath(MODID, "shapeless_remainder/" + location.getPath()));
    }

    public void save(RecipeOutput output, Identifier id) {
        this.save(output, ResourceKey.create(Registries.RECIPE, id));
    }

    @Override
    public void save(@NotNull RecipeOutput output, @NotNull ResourceKey<Recipe<?>> id) {
        HolderGetter<Item> itemLookup = output.lookup(Registries.ITEM);

        List<Ingredient> resolvedIngredients = Lists.newArrayList();
        for (Function<HolderGetter<Item>, Ingredient> ingredient : this.ingredients) {
            resolvedIngredients.add(ingredient.apply(itemLookup));
        }

        if (this.anyIngredientItems != null) {
            this.advancement.unlockedBy("has_any_ingredient",
                    InventoryChangeTrigger.TriggerInstance.hasItems(
                            ItemPredicate.Builder.item().of(itemLookup, this.anyIngredientItems).build()));
        }

        RemainderShapelessRecipe recipe = new RemainderShapelessRecipe(
                RecipeBuilder.createCraftingCommonInfo(true),
                RecipeBuilder.createCraftingBookInfo(this.category, this.group),
                new ItemStackTemplate(this.result, this.count),
                resolvedIngredients
        );

        AdvancementHolder advancementHolder = this.hasCriteria
                ? this.advancement.build(output, id, (String) null)
                : null;

        output.accept(id, recipe, advancementHolder);
    }
}