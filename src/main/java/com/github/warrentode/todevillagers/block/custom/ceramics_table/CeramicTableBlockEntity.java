package com.github.warrentode.todevillagers.block.custom.ceramics_table;

import com.github.warrentode.todevillagers.block.ModBlockEntities;
import com.github.warrentode.todevillagers.block.custom.ceramics_table.screens.CeramicKilnMenu;
import com.github.warrentode.todevillagers.block.custom.ceramics_table.slots.CeramicKilnItemHandler;
import com.github.warrentode.todevillagers.recipes.ModRecipes;
import com.github.warrentode.todevillagers.recipes.ceramic.CeramicRecipe;
import com.github.warrentode.todevillagers.utils.IngredientRemainderUtil;
import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.Containers;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.Nameable;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.SlotProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.RecipeCraftingHolder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.component.CookingFuel;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemUtil;
import net.neoforged.neoforge.transfer.transaction.Transaction;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public class CeramicTableBlockEntity extends BlockEntity implements MenuProvider, Nameable, RecipeCraftingHolder, SlotProvider {
    public static final int FUEL_SLOT = 4;
    public static final int RESULT_SLOT = 5;
    public static final int INVENTORY_SIZE = RESULT_SLOT + 1;
    protected final ContainerData kilnBlockData;
    private final ItemStacksResourceHandler inventory;
    private final Object2IntOpenHashMap<ResourceKey<Recipe<?>>> usedRecipes;
    private int ceramicKilnTime;
    private int totalCeramicKilnTime;
    private int fuelTime = 0;
    private int fuelDuration = 0;
    private ResourceKey<Recipe<?>> lastRecipeID;
    private ItemStack lastItemCrafted;
    private boolean checkNewRecipe;
    private RecipeHolder<?> recipeUsed;

    private Component customName;

    public CeramicTableBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.CERAMICS_TABLE_ENTITY.get(), pos, state);
        this.inventory = createHandler();
        this.lastItemCrafted = ItemStack.EMPTY;
        this.kilnBlockData = createIntArray();
        this.usedRecipes = new Object2IntOpenHashMap<>();
        this.checkNewRecipe = true;
    }

    private final Map<Direction, CeramicKilnItemHandler> directionWrappedHandlerMap =
            Map.of(
                    Direction.DOWN, new CeramicKilnItemHandler(getInventory(),
                            (index, stack) -> false, (index) -> index == RESULT_SLOT, Direction.DOWN),

                    Direction.UP, new CeramicKilnItemHandler(getInventory(),
                            (index, stack) -> index == 0 || index == 1 || index == 2 || index == 3,
                            (index) -> false, Direction.UP),
                    Direction.EAST, new CeramicKilnItemHandler(getInventory(),
                            (index, stack) -> index == 0 || index == 1 || index == 2 || index == 3,
                            (index) -> false, Direction.EAST),

                    Direction.NORTH, new CeramicKilnItemHandler(getInventory(),
                            (index, stack) -> index == FUEL_SLOT, (index) -> false, Direction.NORTH),
                    Direction.WEST, new CeramicKilnItemHandler(getInventory(),
                            (index, stack) -> index == FUEL_SLOT, (index) -> false, Direction.WEST),

                    Direction.SOUTH, new CeramicKilnItemHandler(getInventory(),
                            (index, stack) -> false, (index) -> false, Direction.SOUTH)
            );

    public ResourceHandler<@NotNull ItemResource> getItemHandler(@Nullable Direction side) {
        if (side == null) {
            return inventory;
        }

        Direction localDir = getBlockState().getValue(CeramicTableBlock.FACING);

        if (side == Direction.UP || side == Direction.DOWN) {
            return directionWrappedHandlerMap.get(side);
        }

        return switch (localDir) {
            default -> directionWrappedHandlerMap.get(side);
            case EAST -> directionWrappedHandlerMap.get(side.getClockWise());
            case SOUTH -> directionWrappedHandlerMap.get(side.getOpposite());
            case WEST -> directionWrappedHandlerMap.get(side.getCounterClockWise());
        };
    }

    @Override
    @Nullable
    public SlotAccess getSlot(int slot) {
        if (slot < 0 || slot >= inventory.size()) {
            return null;
        }

        return SlotAccess.of(
                () -> ItemUtil.getStack(inventory, slot),
                stack -> inventory.set(slot, stack.isEmpty() ? ItemResource.EMPTY : ItemResource.of(stack), stack.getCount())
        );
    }

    public static void tick(@NotNull Level level, BlockPos pos, BlockState state, CeramicTableBlockEntity kilnBlock) {
        if (level.isClientSide()) {
            return;
        }

        boolean didInventoryChange = false;

        Optional<RecipeHolder<@NotNull CeramicRecipe>> recipe = kilnBlock.getMatchingRecipe(kilnBlock.getRecipeInput());

        if (isBurningFuel(kilnBlock)) {
            level.setBlock(pos, state.setValue(CeramicTableBlock.LIT, true), 3);
            kilnBlock.fuelTime--;
            didInventoryChange = true;
        }
        else if (kilnBlock.inventory.getResource(FUEL_SLOT).isEmpty() && kilnBlock.ceramicKilnTime > 0) {
            level.setBlock(pos, state.setValue(CeramicTableBlock.LIT, false), 3);
            kilnBlock.ceramicKilnTime--;
            didInventoryChange = true;
        }
        else if (kilnBlock.ceramicKilnTime == 0) {
            level.setBlock(pos, state.setValue(CeramicTableBlock.LIT, false), 3);
            didInventoryChange = true;
        }

        if (kilnBlock.hasInput()) {
            if (recipe.isPresent()) {
                if (isBurningFuel(kilnBlock)) {
                    if (kilnBlock.canProcess(recipe.get())) {
                        kilnBlock.processCeramics(recipe.get(), kilnBlock);
                    }
                    didInventoryChange = true;
                }
                else if (hasFuelInFuelSlot(kilnBlock)) {
                    didInventoryChange = true;
                }
            }
            else {
                kilnBlock.resetProgress();
                didInventoryChange = true;
            }
        }

        if (didInventoryChange) {
            setChanged(level, pos, state);
        }
    }

    private @NotNull CraftingInput getRecipeInput() {
        return CraftingInput.of(2, 2, List.of(
                ItemUtil.getStack(inventory, 0),
                ItemUtil.getStack(inventory, 1),
                ItemUtil.getStack(inventory, 2),
                ItemUtil.getStack(inventory, 3)
        ));
    }

    private static boolean hasFuelInFuelSlot(@NotNull CeramicTableBlockEntity kilnBlock) {
        if (!kilnBlock.inventory.getResource(FUEL_SLOT).isEmpty() && kilnBlock.fuelTime == 0) {
            burnFuel(kilnBlock);
        }
        return kilnBlock.fuelTime > 0;
    }

    private static boolean isBurningFuel(@NotNull CeramicTableBlockEntity kilnBlock) {
        return kilnBlock.fuelTime > 0;
    }

    private static void burnFuel(@NotNull CeramicTableBlockEntity kilnBlock) {
        if (!(kilnBlock.level instanceof ServerLevel serverLevel)) {
            return;
        }

        ItemStack fuelStack = ItemUtil.getStack(kilnBlock.inventory, FUEL_SLOT);
        int burnTimeForItem = getItemBurnTime(kilnBlock, serverLevel, fuelStack);

        Optional<RecipeHolder<@NotNull CeramicRecipe>> recipe = kilnBlock.getMatchingRecipe(kilnBlock.getRecipeInput());

        if (kilnBlock.fuelTime == 0 && recipe.isPresent()) {
            if (!fuelStack.isEmpty() && burnTimeForItem > 0 && kilnBlock.canProcess(recipe.get())) {
                kilnBlock.fuelDuration = burnTimeForItem;
                kilnBlock.fuelTime = kilnBlock.fuelDuration;

                ItemStackTemplate remainingItemTemplate = fuelStack.getCraftingRemainder();
                ItemStack remainingItem = remainingItemTemplate != null ? remainingItemTemplate.create() : ItemStack.EMPTY;
                if (!remainingItem.isEmpty()) {
                    kilnBlock.inventory.set(FUEL_SLOT, ItemResource.of(remainingItem), remainingItem.getCount());
                }
                else {
                    try (Transaction transaction = Transaction.openRoot()) {
                        kilnBlock.inventory.extract(FUEL_SLOT, ItemResource.of(fuelStack), 1, transaction);
                        transaction.commit();
                    }
                }
            }
        }
    }

    public static int getItemBurnTime(CeramicTableBlockEntity kilnBlock, ServerLevel level, @NotNull ItemStack fuelStack) {
        CookingFuel cookingFuel = fuelStack.get(DataComponents.COOKING_FUEL);
        if (cookingFuel == null) {
            return 0;
        }

        LootParams params = new LootParams.Builder(level)
                .withParameter(LootContextParams.BLOCK_ENTITY, kilnBlock)
                .withParameter(LootContextParams.BLOCK_STATE, kilnBlock.getBlockState())
                .withParameter(LootContextParams.CONTAINER, kilnBlock)
                .withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf(kilnBlock.getBlockPos()))
                .create(LootContextParamSets.CONTAINER_PROCESS);

        LootContext context = new LootContext.Builder(params).create(Optional.empty());
        return cookingFuel.burnTime().get(context, 0);
    }

    private static void splitAndSpawnExperience(ServerLevel level, Vec3 pos, int craftedAmount, float experience) {
        int expTotal = Mth.floor((float) craftedAmount * experience);
        float expFraction = Mth.frac((float) craftedAmount * experience);
        if (expFraction != 0.0F && Math.random() < (double) expFraction) {
            ++expTotal;
        }

        ExperienceOrb.award(level, pos, expTotal);
    }

    @Override
    protected void loadAdditional(@NotNull ValueInput input) {
        super.loadAdditional(input);
        customName = input.read("CustomName", ComponentSerialization.CODEC).orElse(null);
        input.child("inventory").ifPresent(inventory::deserialize);
        ceramicKilnTime = input.getIntOr("ceramicKilnTime", 0);
        totalCeramicKilnTime = input.getIntOr("totalCeramicKilnTime", 0);
        fuelTime = input.getIntOr("fuelTime", 0);
        fuelDuration = input.getIntOr("fuelDuration", 0);
        lastItemCrafted = input.read("lastItemCrafted", ItemStack.CODEC).orElse(ItemStack.EMPTY);
        lastRecipeID = input.read("lastRecipeID", ResourceKey.codec(Registries.RECIPE)).orElse(null);
        recipeUsed = null;

        usedRecipes.clear();
        for (ValueInput recipeInput : input.childrenListOrEmpty("usedRecipes")) {
            recipeInput.read("recipe", ResourceKey.codec(Registries.RECIPE)).ifPresent(recipeID ->
                    usedRecipes.put(recipeID, recipeInput.getIntOr("count", 0)));
        }
    }

    @Override
    protected void saveAdditional(@NotNull ValueOutput output) {
        super.saveAdditional(output);
        if (customName != null) {
            output.store("CustomName", ComponentSerialization.CODEC, customName);
        }
        inventory.serialize(output.child("inventory"));
        output.putInt("ceramicKilnTime", this.ceramicKilnTime);
        output.putInt("totalCeramicKilnTime", totalCeramicKilnTime);
        output.putInt("fuelTime", this.fuelTime);
        output.putInt("fuelDuration", this.fuelDuration);
        output.store("lastItemCrafted", ItemStack.CODEC, lastItemCrafted);
        if (lastRecipeID != null) {
            output.store("lastRecipeID", ResourceKey.codec(Registries.RECIPE), lastRecipeID);
        }

        ValueOutput.ValueOutputList recipes = output.childrenList("usedRecipes");
        usedRecipes.forEach((recipeID, craftedAmount) -> {
            ValueOutput recipeOutput = recipes.addChild();
            recipeOutput.store("recipe", ResourceKey.codec(Registries.RECIPE), recipeID);
            recipeOutput.putInt("count", craftedAmount);
        });
    }

    private Optional<RecipeHolder<@NotNull CeramicRecipe>> getMatchingRecipe(CraftingInput input) {
        if (level == null) {
            return Optional.empty();
        }

        if (lastRecipeID != null) {
            Optional<RecipeHolder<?>> lastRecipe = ((ServerLevel) level).recipeAccess().byKey(lastRecipeID);
            if (lastRecipe.isPresent() && lastRecipe.get().value() instanceof CeramicRecipe recipe) {
                if (recipe.matches(input, level)) {
                    @SuppressWarnings("unchecked")
                    RecipeHolder<@NotNull CeramicRecipe> recipeHolder = (RecipeHolder<@NotNull CeramicRecipe>) lastRecipe.get();
                    return Optional.of(recipeHolder);
                }
                if (recipe.getResultItem().is(lastItemCrafted.getItem())) {
                    return Optional.empty();
                }
            }
        }

        if (checkNewRecipe) {
            Optional<RecipeHolder<@NotNull CeramicRecipe>> recipe = ((ServerLevel) level).recipeAccess().getRecipeFor(ModRecipes.RECIPE_TYPE_CERAMIC.get(), input, level);
            if (recipe.isPresent()) {
                ResourceKey<Recipe<?>> newRecipeID = recipe.get().id();
                if (lastRecipeID != null && !lastRecipeID.equals(newRecipeID)) {
                    ceramicKilnTime = 0;
                }
                lastRecipeID = newRecipeID;
                return recipe;
            }
        }

        checkNewRecipe = false;
        return Optional.empty();
    }

    private boolean hasInput() {
        for (int i = 0; i < RESULT_SLOT; ++i) {
            if (!inventory.getResource(i).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    protected boolean canProcess(RecipeHolder<@NotNull CeramicRecipe> recipe) {
        if (this.level == null) {
            return false;
        }

        if (hasInput()) {
            ItemStack resultStack = recipe.value().getResultItem();
            if (resultStack.isEmpty()) {
                return false;
            }
            else {
                ItemStack stackInSlot = ItemUtil.getStack(inventory, RESULT_SLOT);
                if (stackInSlot.isEmpty()) {
                    return true;
                }
                else if (!ItemStack.isSameItemSameComponents(stackInSlot, resultStack)) {
                    return false;
                }
                else if (stackInSlot.getCount() + resultStack.getCount() <= inventory.getCapacityAsLong(RESULT_SLOT, ItemResource.of(resultStack))) {
                    return true;
                }
                else {
                    return stackInSlot.getCount() + resultStack.getCount() <= resultStack.getMaxStackSize();
                }
            }
        }
        else {
            return false;
        }
    }

    private void processCeramics(RecipeHolder<@NotNull CeramicRecipe> recipe, CeramicTableBlockEntity kilnBlock) {
        if (level == null) {
            return;
        }

        ++ceramicKilnTime;
        totalCeramicKilnTime = recipe.value().getCeramicKilnTime();
        if (ceramicKilnTime >= totalCeramicKilnTime) {
            kilnBlock.craftItem(recipe, kilnBlock);
        }
    }

    private void craftItem(RecipeHolder<@NotNull CeramicRecipe> recipe, CeramicTableBlockEntity kilnBlock) {
        if (this.level == null) {
            return;
        }

        for (int i = 0; i < RESULT_SLOT; i++) {
            ItemStack stack = ItemUtil.getStack(inventory, i);
            if (!stack.isEmpty()) {
                ItemStack remainder = IngredientRemainderUtil.getRemainder(stack);

                if (!remainder.isEmpty()) {
                    // Replace with the remainder (like damaged tools, empty buckets, etc.)
                    inventory.set(i, ItemResource.of(remainder), remainder.getCount());
                }
                else {
                    // Otherwise just consume ONE item
                    stack.shrink(1);
                    inventory.set(i, stack.isEmpty() ? ItemResource.EMPTY : ItemResource.of(stack), stack.getCount());
                }
            }
        }

        ItemStack result = recipe.value().getResultItem();
        ItemStack resultInSlot = ItemUtil.getStack(inventory, RESULT_SLOT);
        if (resultInSlot.isEmpty()) {
            inventory.set(RESULT_SLOT, ItemResource.of(result), result.getCount());
        }
        else {
            resultInSlot.grow(result.getCount());
            inventory.set(RESULT_SLOT, ItemResource.of(resultInSlot), resultInSlot.getCount());
        }

        lastItemCrafted = result.copy();
        kilnBlock.setRecipeUsed(recipe);
        kilnBlock.resetProgress();
        setChanged();
    }

    private void resetProgress() {
        this.ceramicKilnTime = 0;
    }

    @Nullable
    @Override
    public RecipeHolder<?> getRecipeUsed() {
        return recipeUsed;
    }

    @Override
    public void setRecipeUsed(@Nullable RecipeHolder<?> recipe) {
        recipeUsed = recipe;
        if (recipe != null) {
            usedRecipes.addTo(recipe.id(), 1);
        }
    }

    @Override
    public void awardUsedRecipes(@NotNull Player player, @NotNull List<ItemStack> items) {
        List<RecipeHolder<?>> usedRecipes = getUsedRecipesAndPopExperience(player.level(), player.position());
        player.awardRecipes(usedRecipes);
        this.usedRecipes.clear();
    }

    public List<RecipeHolder<?>> getUsedRecipesAndPopExperience(Level level, Vec3 pos) {
        List<RecipeHolder<?>> list = Lists.newArrayList();

        for (Object2IntMap.Entry<ResourceKey<Recipe<?>>> entry : usedRecipes.object2IntEntrySet()) {
            if (level instanceof ServerLevel serverLevel) {
                serverLevel.recipeAccess().byKey(entry.getKey()).ifPresent(recipe -> {
                    list.add(recipe);
                    if (recipe.value() instanceof CeramicRecipe ceramicRecipe) {
                        splitAndSpawnExperience(serverLevel, pos, entry.getIntValue(), ceramicRecipe.getExperience());
                    }
                });
            }
        }

        return list;
    }

    public ItemStacksResourceHandler getInventory() {
        return inventory;
    }

    @Override
    public void preRemoveSideEffects(@NotNull BlockPos pos, @NotNull BlockState state) {
        super.preRemoveSideEffects(pos, state);
        if (level != null && !level.isClientSide()) {
            for (int i = 0; i < INVENTORY_SIZE; i++) {
                ItemStack stack = ItemUtil.getStack(inventory, i);
                if (!stack.isEmpty()) {
                    Containers.dropItemStack(level, pos.getX(), pos.getY(), pos.getZ(), stack);
                }
            }
        }
    }

    @Override
    public @NotNull Component getName() {
        return customName != null ? customName : Component.translatable("container.todevillagers.ceramics_kiln");
    }

    @Override
    public @NotNull Component getDisplayName() {
        return getName();
    }

    @Override
    @Nullable
    public Component getCustomName() {
        return customName;
    }

    /**
     * @noinspection unused
     */
    public void setCustomName(Component name) {
        customName = name;
    }

    @Override
    public AbstractContainerMenu createMenu(int id, @NotNull Inventory player, @NotNull Player entity) {
        return new CeramicKilnMenu(id, player, this, kilnBlockData);
    }

    @Override
    public @NotNull CompoundTag getUpdateTag(HolderLookup.@NotNull Provider registries) {
        return saveCustomOnly(registries);
    }

    @Contract(" -> new")
    private @NotNull ItemStacksResourceHandler createHandler() {
        return new ItemStacksResourceHandler(INVENTORY_SIZE) {
            @Override
            protected void onContentsChanged(int slot, @NotNull ItemStack stack) {
                if (slot >= 0 && slot < RESULT_SLOT) {
                    checkNewRecipe = true;
                }
                inventoryChanged();
            }
        };
    }

    @Contract(value = " -> new", pure = true)
    private @NotNull ContainerData createIntArray() {
        return new ContainerData() {
            @Override
            public int get(int index) {
                return switch (index) {
                    case 0 -> CeramicTableBlockEntity.this.ceramicKilnTime;
                    case 1 -> CeramicTableBlockEntity.this.totalCeramicKilnTime;
                    case 2 -> CeramicTableBlockEntity.this.fuelTime;
                    case 3 -> CeramicTableBlockEntity.this.fuelDuration;
                    default -> 0;
                };
            }

            @Override
            public void set(int index, int value) {
                switch (index) {
                    case 0 -> CeramicTableBlockEntity.this.ceramicKilnTime = value;
                    case 1 -> CeramicTableBlockEntity.this.totalCeramicKilnTime = value;
                    case 2 -> CeramicTableBlockEntity.this.fuelTime = value;
                    case 3 -> CeramicTableBlockEntity.this.fuelDuration = value;
                }
            }

            @Override
            public int getCount() {
                return 4;
            }
        };
    }

    protected void inventoryChanged() {
        super.setChanged();
        if (level != null) {
            level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
        }
    }
}