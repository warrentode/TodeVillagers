package com.github.warrentode.todevillagers.item.custom;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

public class GlassblowerShearsItem extends Item {
    public GlassblowerShearsItem(Properties pProperties) {
        super(pProperties);
    }

    /**
     * @noinspection deprecation
     */
    @Override
    public void appendHoverText(@NotNull ItemStack itemstack, Item.@NotNull TooltipContext context, @NotNull TooltipDisplay display, @NotNull Consumer<Component> list, @NotNull TooltipFlag flag) {
        super.appendHoverText(itemstack, context, display, list, flag);
        list.accept(Component.translatable("tooltips.todevillagers.glassblower_shears"));
    }
}