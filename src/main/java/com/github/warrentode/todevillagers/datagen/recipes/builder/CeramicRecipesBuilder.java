package com.github.warrentode.todevillagers.datagen.recipes.builder;

import com.github.warrentode.todevillagers.recipes.ceramic.CeramicRecipe;
import com.google.common.collect.Lists;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeBuilder;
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
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Objects;
import java.util.function.Function;

import static com.github.warrentode.todevillagers.TodeVillagers.MODID;

public class CeramicRecipesBuilder implements RecipeBuilder {
    private String group;
    private String folder;
    private final List<Function<HolderGetter<Item>, Ingredient>> ingredients = Lists.newArrayList();
    private final String recipeName;
    private final Item result;
    private final int count;
    private final int ceramicKilnTime;
    private final float experience;
    private final RecipeUnlockAdvancementBuilder advancement = new RecipeUnlockAdvancementBuilder();
    private ItemLike[] anyIngredientItems;
    private boolean hasCriteria;

    public CeramicRecipesBuilder(String recipeName, @NotNull ItemLike result, int count, int ceramicKilnTime, float experience) {
        this.recipeName = recipeName;
        this.result = result.asItem();
        this.count = count;
        this.ceramicKilnTime = ceramicKilnTime;
        this.experience = experience;
        this.group = null;
        this.folder = null;
    }

    @Contract("_, _, _, _, _ -> new")
    public static @NotNull CeramicRecipesBuilder ceramicRecipe(String recipeName, ItemLike mainResult, int count, int cookingTime, float experience) {
        return new CeramicRecipesBuilder(recipeName, mainResult, count, cookingTime, experience);
    }

    /**
     * @noinspection unused
     */
    public CeramicRecipesBuilder addIngredient(TagKey<Item> tagIn) {
        return addIngredient(items -> Ingredient.of(items.getOrThrow(tagIn)), 1);
    }

    public CeramicRecipesBuilder addIngredient(ItemLike itemIn) {
        return addIngredient(itemIn, 1);
    }

    public CeramicRecipesBuilder addIngredient(ItemLike itemIn, int quantity) {
        return addIngredient(Ingredient.of(itemIn), quantity);
    }

    /** @noinspection unused*/
    public CeramicRecipesBuilder addIngredient(Ingredient ingredientIn) {
        return addIngredient(ingredientIn, 1);
    }

    public CeramicRecipesBuilder addIngredient(Ingredient ingredientIn, int quantity) {
        return addIngredient(items -> ingredientIn, quantity);
    }

    private CeramicRecipesBuilder addIngredient(Function<HolderGetter<Item>, Ingredient> ingredient, int quantity) {
        for (int i = 0; i < quantity; ++i) {
            ingredients.add(ingredient);
        }
        return this;
    }

    @Override
    public @NotNull CeramicRecipesBuilder unlockedBy(@NotNull String criterionName, @NotNull Criterion<?> criterionTrigger) {
        advancement.unlockedBy(criterionName, criterionTrigger);
        this.hasCriteria = true;
        return this;
    }

    /** @noinspection unused*/
    public CeramicRecipesBuilder unlockedByItems(String criterionName, ItemLike... items) {
        return unlockedBy(criterionName, InventoryChangeTrigger.TriggerInstance.hasItems(items));
    }

    /** @noinspection unused*/
    public CeramicRecipesBuilder unlockedByAnyIngredient(ItemLike... items) {
        this.anyIngredientItems = items;
        this.hasCriteria = true;
        return this;
    }

    public CeramicRecipesBuilder setGroup(String group) {
        this.group = group;
        return this;
    }

    public CeramicRecipesBuilder setFolder(String folder) {
        this.folder = folder;
        return this;
    }

    @Override
    public @NotNull CeramicRecipesBuilder group(String group) {
        this.group = group;
        return this;
    }

    @Override
    public ResourceKey<Recipe<?>> defaultId() {
        Identifier location;
        if (recipeName != null) {
            location = Identifier.tryParse(recipeName);
        }
        else {
            location = BuiltInRegistries.ITEM.getKey(result);
        }

        Objects.requireNonNull(location, "Invalid ceramic recipe name: " + recipeName);

        return ResourceKey.create(
                Registries.RECIPE,
                Identifier.fromNamespaceAndPath(MODID,
                        "ceramics/" + (folder == null ? "" : folder + "/") + group + "/" + location.getPath())
        );
    }

    public void build(RecipeOutput output) {
        save(output, defaultId());
    }

    /**
     * @noinspection unused
     */
    public void build(RecipeOutput output, String save) {
        Identifier resultLocation = BuiltInRegistries.ITEM.getKey(result);
        Identifier saveLocation = Identifier.parse(save);

        if (saveLocation.equals(resultLocation)) {
            throw new IllegalStateException("Ceramic Recipe " + save + " should remove its 'save' argument");
        }
        else {
            build(output, saveLocation);
        }
    }

    public void build(RecipeOutput output, Identifier id) {
        save(output, ResourceKey.create(Registries.RECIPE, id));
    }

    @Override
    public void save(@NotNull RecipeOutput output, @NotNull ResourceKey<Recipe<?>> id) {
        HolderGetter<Item> itemLookup = output.lookup(Registries.ITEM);
        List<Ingredient> resolvedIngredients = Lists.newArrayList();

        for (Function<HolderGetter<Item>, Ingredient> ingredient : ingredients) {
            resolvedIngredients.add(ingredient.apply(itemLookup));
        }

        if (anyIngredientItems != null) {
            advancement.unlockedBy(
                    "has_any_ingredient",
                    InventoryChangeTrigger.TriggerInstance.hasItems(
                            ItemPredicate.Builder.item().of(itemLookup, anyIngredientItems).build()
                    )
            );
        }

        CeramicRecipe recipe = new CeramicRecipe(
                new Recipe.CommonInfo(true),
                Objects.requireNonNullElse(group, ""),
                resolvedIngredients,
                new ItemStackTemplate(result, count),
                experience,
                ceramicKilnTime
        );

        AdvancementHolder advancementHolder = hasCriteria
                ? advancement.build(output, id, (String) null)
                : null;

        output.accept(id, recipe, advancementHolder);
    }
}