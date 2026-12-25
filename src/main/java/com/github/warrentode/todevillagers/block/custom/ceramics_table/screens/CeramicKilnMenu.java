package com.github.warrentode.todevillagers.block.custom.ceramics_table.screens;

import com.github.warrentode.todevillagers.block.ModBlocks;
import com.github.warrentode.todevillagers.block.custom.ceramics_table.CeramicTableBlockEntity;
import com.github.warrentode.todevillagers.block.custom.ceramics_table.slots.CeramicKilnFuelSlot;
import com.github.warrentode.todevillagers.block.custom.ceramics_table.slots.CeramicKilnResultSlot;
import com.github.warrentode.todevillagers.utils.ModMenuTypes;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ResourceHandlerSlot;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public class CeramicKilnMenu extends AbstractContainerMenu {
    public static final int FUEL_SLOT = 4;
    public static final int RESULT_SLOT = 5;
    public static final int INVENTORY_SIZE = RESULT_SLOT + 1;
    public final CeramicTableBlockEntity ceramicTableBlock;
    public final ItemStacksResourceHandler inventory;
    protected final Level level;
    private final ContainerData ceramicTableData;
    @SuppressWarnings("unused")
    private final ContainerLevelAccess canInteractWithCallable;

    public CeramicKilnMenu(int id, @NotNull Inventory playerInventory, BlockEntity blockEntity, ContainerData data) {
        super(ModMenuTypes.CERAMIC_KILN_MENU.get(), id);
        this.ceramicTableBlock = (CeramicTableBlockEntity) blockEntity;
        this.inventory = this.ceramicTableBlock.getInventory();
        this.ceramicTableData = data;
        this.level = playerInventory.player.level();
        this.canInteractWithCallable = ContainerLevelAccess.create(Objects.requireNonNull(ceramicTableBlock.getLevel()), ceramicTableBlock.getBlockPos());

        /* this value must be the same as the one given for the size of the itemStackHandler within the CeramicTableBlockEntity */
        if (this.inventory.size() != INVENTORY_SIZE) {
            throw new IllegalArgumentException("Ceramic Kiln inventory has an incorrect size!");
        }
        checkContainerDataCount(data, 4);

        // Ingredient Slots - 2 Rows x 2 Columns
        int startX = 8;
        @SuppressWarnings("unused")
        int startY = 18;
        int borderSlotSize = 18;

        int inputStartX = 43;
        int inputStartY = 18;
        int totalRows = 2;
        int totalCols = 2;
        for (int row = 0; row < totalRows; ++row) {
            for (int column = 0; column < totalCols; ++column) {
                int slot = (row * totalCols) + column;
                this.addSlot(new ResourceHandlerSlot(inventory, inventory::set, slot,
                        inputStartX + (column * (borderSlotSize + 1)),
                        inputStartY + (row * (borderSlotSize + 1))));
            }
        }
        // Fuel Slot
        this.addSlot(new CeramicKilnFuelSlot(ceramicTableData, inventory, FUEL_SLOT, 62, 63));
        // Result Slot
        this.addSlot(new CeramicKilnResultSlot(playerInventory.player, ceramicTableBlock, inventory, RESULT_SLOT, 122, 45));

        // Player Inventory
        int startPlayerInvY = 86;
        for (int row = 0; row < 3; ++row) {
            for (int column = 0; column < 9; ++column) {
                this.addSlot(new Slot(playerInventory, 9 + (row * 9) + column, startX + (column * borderSlotSize),
                        startPlayerInvY + (row * borderSlotSize)));
            }
        }

        // Player Hotbar
        for (int column = 0; column < 9; ++column) {
            this.addSlot(new Slot(playerInventory, column, startX + (column * borderSlotSize), 144));
        }

        this.addDataSlots(data);
    }

    public CeramicKilnMenu(int id, Inventory inventory, @NotNull FriendlyByteBuf extraData) {
        /* the size of the SimpleContainerData must be the same size the getCount within the CeramicTableBlockEntity container data
         * be sure to change these values when you readjust these methods to track furnace/fuel data as well  */
        this(id, inventory, getBlockEntity(inventory, extraData), new SimpleContainerData(4));
    }

    private static @NotNull CeramicTableBlockEntity getBlockEntity(final Inventory playerInventory, final FriendlyByteBuf data) {
        Objects.requireNonNull(playerInventory, "playerInventory for Ceramic Kiln cannot be null");
        Objects.requireNonNull(data, "Ceramic Kiln data cannot be null");
        final BlockEntity blockAtPos = playerInventory.player.level().getBlockEntity(data.readBlockPos());
        if (blockAtPos instanceof CeramicTableBlockEntity ceramicTableBlockEntity) {
            return ceramicTableBlockEntity;
        }
        throw new IllegalStateException("Ceramic Kiln entity is not correct! " + blockAtPos);
    }

    @Override
    public boolean stillValid(@NotNull Player player) {
        return stillValid(ContainerLevelAccess.create(level, ceramicTableBlock.getBlockPos()),
                player, ModBlocks.CERAMICS_TABLE.get());
    }

    @Override
    public @NotNull ItemStack quickMoveStack(@NotNull Player playerIn, int index) {
        ItemStack slotStackCopy = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot.hasItem()) {
            ItemStack slotStack = slot.getItem();
            slotStackCopy = slotStack.copy();

            if (index < INVENTORY_SIZE) {
                if (!this.moveItemStackTo(slotStack, INVENTORY_SIZE, this.slots.size(), true)) {
                    return ItemStack.EMPTY;  // EMPTY_ITEM
                }
            }
            else {
                if (!this.moveItemStackTo(slotStack, 0, FUEL_SLOT + 1, false)) {
                    return ItemStack.EMPTY;  // EMPTY_ITEM
                }
            }

            if (slotStack.isEmpty()) {
                slot.setByPlayer(ItemStack.EMPTY);
            }
            else {
                slot.setChanged();
            }

            if (slotStack.getCount() == slotStackCopy.getCount()) {
                return ItemStack.EMPTY;
            }

            slot.onTake(playerIn, slotStack);
        }

        return slotStackCopy;
    }

    public boolean isCrafting() {
        return ceramicTableData.get(0) > 0;
    }

    public boolean hasFuel() {
        return ceramicTableData.get(2) > 0;
    }

    /**
     * @noinspection unused
     */
    public boolean isFuel(@NotNull ItemStack stack) {
        return stack.has(DataComponents.COOKING_FUEL);
    }

    public int getScaledProgress() {
        // these are from the cases set in the matching block entity class file
        int progress = this.ceramicTableData.get(0);
        int maxProgress = this.ceramicTableData.get(1);
        // the pixel length or height of the progress arrow/bar in this GUI
        // if your arrow/bar is vertical, you need the height, otherwise you need the length
        int progressArrowSize = 22;

        // this calculates how much of that progress arrow/bar needs to be rendered in this GUI
        return maxProgress != 0 && progress != 0 ? progress * progressArrowSize / maxProgress : 0;
    }

    public int getScaledFuelProgress() {
        // these are from the cases set in the matching block entity class file
        int fuelTime = this.ceramicTableData.get(2);
        int fuelDuration = this.ceramicTableData.get(3);
        // the pixel length or height of the progress arrow/bar in this GUI
        // if your arrow/bar is vertical, you need the height, otherwise you need the length
        int fuelScaleSize = 60;

        // this calculates how much of that progress arrow/bar needs to be rendered in this GUI
        return fuelDuration != 0 ? (int) (((float) fuelTime / (float) fuelDuration) * fuelScaleSize) : 0;
    }
}