package com.github.warrentode.todevillagers.utils;

import com.github.warrentode.todevillagers.block.custom.ceramics_table.screens.CeramicCraftMenu;
import com.github.warrentode.todevillagers.block.custom.ceramics_table.screens.CeramicKilnMenu;
import com.github.warrentode.todevillagers.block.custom.glasskiln.screens.GlassKilnMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.network.IContainerFactory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;

import static com.github.warrentode.todevillagers.TodeVillagers.MODID;

public class ModMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENU_TYPES =
            DeferredRegister.create(Registries.MENU, MODID);

    public static final DeferredHolder<MenuType<?>, @NotNull MenuType<@NotNull GlassKilnMenu>> GLASS_KILN_MENU =
            registerMenuType("glass_kiln_menu", GlassKilnMenu::new);

    public static final DeferredHolder<MenuType<?>, @NotNull MenuType<@NotNull CeramicCraftMenu>> CERAMIC_CRAFT_MENU =
            registerMenuType("ceramic_craft_menu", (id, inv, buf) -> new CeramicCraftMenu(id, inv, ContainerLevelAccess.create(inv.player.level(), buf.readBlockPos())));

    public static final DeferredHolder<MenuType<?>, @NotNull MenuType<@NotNull CeramicKilnMenu>> CERAMIC_KILN_MENU =
            registerMenuType("ceramic_kiln_menu", CeramicKilnMenu::new);

    private static <T extends AbstractContainerMenu> @NotNull DeferredHolder<MenuType<?>, @NotNull MenuType<@NotNull T>> registerMenuType(String name, IContainerFactory<@NotNull T> factory) {
        return MENU_TYPES.register(name, () -> IMenuTypeExtension.create(factory));
    }

    public static void register(IEventBus eventBus) {
        MENU_TYPES.register(eventBus);
    }
}