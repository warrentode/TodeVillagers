package com.github.warrentode.todevillagers.block.custom.ceramics_table.slots;

import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.BiPredicate;
import java.util.function.Predicate;

/**
 * @noinspection unused
 */
public class CeramicKilnItemHandler implements ResourceHandler<@NotNull ItemResource> {
    private static final int FUEL_SLOT = 4;
    private static final int RESULT_SLOT = 5;
    private static final int INVENTORY_SIZE = RESULT_SLOT + 1;
    private final ResourceHandler<@NotNull ItemResource> handler;
    private final Direction side;
    private final Predicate<Integer> extract;
    private final BiPredicate<Integer, ItemStack> insert;

    public CeramicKilnItemHandler(ResourceHandler<@NotNull ItemResource> handler, BiPredicate<Integer, ItemStack> insert, Predicate<Integer> extract, @Nullable Direction side) {
        this.handler = handler;
        this.side = side;
        this.extract = extract;
        this.insert = insert;
    }

    @Override
    public int size() {
        return handler.size();
    }

    @Override
    public @NotNull ItemResource getResource(int slot) {
        return handler.getResource(slot);
    }

    @Override
    public long getAmountAsLong(int slot) {
        return handler.getAmountAsLong(slot);
    }

    @Override
    public long getCapacityAsLong(int slot, @NotNull ItemResource resource) {
        return handler.getCapacityAsLong(slot, resource);
    }

    @Override
    public boolean isValid(int slot, @NotNull ItemResource resource) {
        return handler.isValid(slot, resource) && this.insert.test(slot, resource.toStack());
    }

    @Override
    public int insert(int slot, @NotNull ItemResource resource, int amount, @NotNull TransactionContext transaction) {
        return this.insert.test(slot, resource.toStack(amount)) ? this.handler.insert(slot, resource, amount, transaction) : 0;
    }

    @Override
    public int extract(int slot, @NotNull ItemResource resource, int amount, @NotNull TransactionContext transaction) {
        return this.extract.test(slot) ? this.handler.extract(slot, resource, amount, transaction) : 0;
    }
}