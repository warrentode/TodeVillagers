package com.github.warrentode.todevillagers.block.custom.glasskiln.slots;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ResourceHandlerSlot;
import org.jetbrains.annotations.NotNull;

public class GlassKilnFuelSlot extends ResourceHandlerSlot {
    public GlassKilnFuelSlot(ContainerData kilnBlockData, ItemStacksResourceHandler itemHandler, int index, int x, int y) {
        super(itemHandler, itemHandler::set, index, x, y);
    }

    @Override
    public boolean mayPlace(@NotNull ItemStack stack) {
        return stack.has(DataComponents.COOKING_FUEL) || isBucket(stack);
    }

    @Override
    public int getMaxStackSize(@NotNull ItemStack stack) {
        return isBucket(stack) ? 1 : super.getMaxStackSize(stack);
    }

    public static boolean isBucket(@NotNull ItemStack stack) {
        return stack.is(Items.BUCKET);
    }
}