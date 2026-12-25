package com.github.warrentode.todevillagers.block.custom.ceramics_table.slots;

import com.github.warrentode.todevillagers.block.custom.ceramics_table.CeramicTableBlockEntity;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ResourceHandlerSlot;
import org.jetbrains.annotations.NotNull;

import java.util.Collections;

public class CeramicKilnResultSlot extends ResourceHandlerSlot {
    public final CeramicTableBlockEntity kilnBlockEntity;
    private final Player player;
    private int removeCount;

    public CeramicKilnResultSlot(Player player, CeramicTableBlockEntity kilnBlockEntity, ItemStacksResourceHandler itemHandler, int index, int x, int y) {
        super(itemHandler, itemHandler::set, index, x, y);
        this.kilnBlockEntity = kilnBlockEntity;
        this.player = player;
    }

    @Override
    public boolean mayPlace(@NotNull ItemStack stack) {
        return stack.has(DataComponents.COOKING_FUEL);
    }

    @Override
    public @NotNull ItemStack remove(int amount) {
        if (this.hasItem()) {
            this.removeCount += Math.min(amount, this.getItem().getCount());
        }

        return super.remove(amount);
    }

    @Override
    public void onTake(@NotNull Player player, @NotNull ItemStack stack) {
        this.checkTakeAchievements(stack);
        super.onTake(player, stack);
    }

    @Override
    protected void onQuickCraft(@NotNull ItemStack stack, int amount) {
        this.removeCount += amount;
        this.checkTakeAchievements(stack);
    }

    @Override
    protected void checkTakeAchievements(@NotNull ItemStack stack) {
        stack.onCraftedBy(this.player, this.removeCount);

        if (!this.player.level().isClientSide()) {
            kilnBlockEntity.awardUsedRecipes(this.player, Collections.singletonList(stack));
        }

        this.removeCount = 0;
    }
}