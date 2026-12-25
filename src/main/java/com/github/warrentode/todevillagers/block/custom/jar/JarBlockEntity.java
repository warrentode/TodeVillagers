package com.github.warrentode.todevillagers.block.custom.jar;

import com.github.warrentode.todevillagers.block.ModBlockEntities;
import com.github.warrentode.todevillagers.utils.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemUtil;
import net.neoforged.neoforge.transfer.transaction.Transaction;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;

public class JarBlockEntity extends BlockEntity {
    public final ItemStacksResourceHandler inventory;
    public static final int INVENTORY_SIZE = 64;

    private final ItemStacksResourceHandler tipJarHandler = new ItemStacksResourceHandler(INVENTORY_SIZE) {
        @Override
        public boolean isValid(int slot, @NotNull ItemResource resource) {
            return resource.test(stack ->
                    stack.is(ModTags.Items.JAR_ITEMS) || stack.has(DataComponents.CONSUMABLE));
        }

        @Override
        protected void onContentsChanged(int slot, @NotNull ItemStack previousContents) {
            markUpdated();
        }
    };

    public JarBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.JAR_BLOCK_ENTITY.get(), pos, state);
        this.inventory = tipJarHandler;
    }

    @Override
    protected void loadAdditional(@NotNull ValueInput input) {
        super.loadAdditional(input);
        this.inventory.deserialize(input);
    }

    @Override
    protected void saveAdditional(@NotNull ValueOutput output) {
        super.saveAdditional(output);
        this.inventory.serialize(output);
    }

    @Override
    protected void collectImplicitComponents(@NotNull DataComponentMap.Builder components) {
        super.collectImplicitComponents(components);
        components.set(DataComponents.CONTAINER, ItemContainerContents.fromItems(this.inventory.copyToList()));
    }

    @Override
    protected void applyImplicitComponents(@NotNull DataComponentGetter components) {
        super.applyImplicitComponents(components);

        ItemContainerContents containerContents = components.get(DataComponents.CONTAINER);

        if (containerContents != null) {
            NonNullList<ItemStack> itemStacks = NonNullList.withSize(
                    Math.max(INVENTORY_SIZE, containerContents.getSlots()), ItemStack.EMPTY);
            containerContents.copyInto(itemStacks);

            for (int i = 0; i < INVENTORY_SIZE; ++i) {
                ItemStack itemStack = itemStacks.get(i);
                this.inventory.set(i, ItemResource.of(itemStack), itemStack.getCount());
            }
        }
    }

    @NotNull
    public DataComponentMap writeItems() {
        return this.collectComponents();
    }

    public void saveToItem(@NotNull ItemStack stack) {
        stack.applyComponents(this.writeItems());
    }

    public void loadFromItem(@NotNull ItemStack stack) {
        this.applyComponentsFromItemStack(stack);
        this.markUpdated();
    }

    public ItemStacksResourceHandler getItems() {
        return inventory;
    }

    public boolean placeItems(@Nullable Player player, ItemStack itemStack) {
        for (int i = 0; i < this.inventory.size(); ++i) {
            if (this.inventory.getAmountAsInt(i) == 0) {
                try (Transaction transaction = Transaction.open(null)) {
                    int inserted = this.inventory.insert(i, ItemResource.of(itemStack), 1, transaction);

                    if (inserted == 1) {
                        transaction.commit();
                        itemStack.shrink(1);

                        if (this.level != null) {
                            this.level.gameEvent(GameEvent.BLOCK_CHANGE, this.getBlockPos(),
                                    GameEvent.Context.of(player, this.getBlockState()));
                        }

                        if (player != null) {
                            player.playSound(SoundEvents.ITEM_FRAME_ADD_ITEM, 1.0F, 1.0F);
                        }
                        return true;
                    }
                }
            }
        }

        return false;
    }

    public ItemStack removeItems() {
        for (int i = 0; i < this.inventory.size(); ++i) {
            ItemResource resource = this.inventory.getResource(i);

            if (!resource.isEmpty()) {
                ItemStack tipJarStack = ItemUtil.getStack(this.inventory, i);

                try (Transaction transaction = Transaction.open(null)) {
                    int extracted = this.inventory.extract(i, resource, 1, transaction);

                    if (extracted == 1) {
                        transaction.commit();
                        return tipJarStack.split(1);
                    }
                }
            }
        }
        return ItemStack.EMPTY;
    }

    public boolean isEmpty() {
        for (int i = 0; i < this.inventory.size(); ++i) {
            if (this.inventory.getAmountAsInt(i) > 0) {
                return false;
            }
        }
        return true;
    }

    @Override
    public @Nullable Packet<@NotNull ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public @NotNull CompoundTag getUpdateTag(HolderLookup.@NotNull Provider registries) {
        return this.saveWithoutMetadata(registries);
    }

    private void markUpdated() {
        this.setChanged();
        if (this.level != null) {
            this.level.sendBlockUpdated(this.worldPosition, this.getBlockState(), this.getBlockState(), Block.UPDATE_CLIENTS);
        }
    }
}