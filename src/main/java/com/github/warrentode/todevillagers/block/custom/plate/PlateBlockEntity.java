package com.github.warrentode.todevillagers.block.custom.plate;

import com.github.warrentode.todevillagers.block.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.Clearable;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;

public class PlateBlockEntity extends BlockEntity implements Clearable {
    protected final NonNullList<ItemStack> items = NonNullList.withSize(1, ItemStack.EMPTY);

    public PlateBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(ModBlockEntities.PLATE_BLOCK_ENTITY.get(), blockPos, blockState);
    }

    @Override
    protected void loadAdditional(@NotNull ValueInput input) {
        super.loadAdditional(input);
        this.items.set(0, ItemStack.EMPTY);
        ContainerHelper.loadAllItems(input, this.items);
    }

    @Override
    protected void saveAdditional(@NotNull ValueOutput output) {
        super.saveAdditional(output);
        ContainerHelper.saveAllItems(output, this.items, true);
    }

    public NonNullList<ItemStack> getItems() {
        return this.items;
    }

    public boolean addFood(@Nullable Player player, ItemStack itemStack) {
        for (int i = 0; i < this.items.size(); ++i) {
            ItemStack plateStack = this.items.get(i);
            if (plateStack.isEmpty()) {
                this.items.set(i, itemStack.split(1));
                Level level = this.getLevel();
                if (level != null) {
                    level.gameEvent(GameEvent.BLOCK_CHANGE, this.getBlockPos(),
                            GameEvent.Context.of(player, this.getBlockState()));
                }
                setChanged();
                if (player != null) {
                    player.playSound(SoundEvents.ITEM_FRAME_ADD_ITEM, 1.0F, 1.0F);
                }
                return true;
            }
        }

        return false;
    }

    public ItemStack removeFood() {
        for (int i = 0; i < this.items.size(); i++) {
            if (!getStoredItem(i).isEmpty()) {
                ItemStack item = getStoredItem(i).split(1);
                setChanged();
                return item;
            }
        }
        return ItemStack.EMPTY;
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public @NotNull CompoundTag getUpdateTag(HolderLookup.@NotNull Provider registries) {
        return this.saveWithoutMetadata(registries);
    }

    public ItemStack getStoredItem(int slot) {
        return items.get(slot);
    }

    @Override
    public void clearContent() {
        this.items.set(0, ItemStack.EMPTY);
        setChanged();
    }

    @Override
    public void preRemoveSideEffects(@NotNull BlockPos pos, @NotNull BlockState state) {
        super.preRemoveSideEffects(pos, state);
        if (this.level != null) {
            Containers.dropContents(this.level, pos, this.items);
        }
    }
}