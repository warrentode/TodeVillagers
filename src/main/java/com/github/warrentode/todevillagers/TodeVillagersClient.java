package com.github.warrentode.todevillagers;

import com.github.warrentode.todevillagers.block.ModBlockEntities;
import com.github.warrentode.todevillagers.block.custom.ceramics_table.screens.CeramicKilnScreen;
import com.github.warrentode.todevillagers.block.custom.glasskiln.screens.GlassKilnScreen;
import com.github.warrentode.todevillagers.block.custom.jar.JarEntityRenderer;
import com.github.warrentode.todevillagers.block.custom.plate.PlateEntityRenderer;
import com.github.warrentode.todevillagers.block.custom.vase.VaseEntityRenderer;
import com.github.warrentode.todevillagers.utils.ModMenuTypes;
import net.minecraft.client.gui.screens.inventory.CraftingScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import org.jetbrains.annotations.NotNull;

import static com.github.warrentode.todevillagers.TodeVillagers.MODID;

@Mod(value = MODID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = MODID, value = Dist.CLIENT)
public class TodeVillagersClient {
    // adds the in-game config screen
    public TodeVillagersClient(@NotNull ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    public static void registerScreens(@NotNull RegisterMenuScreensEvent event) {
        event.register(ModMenuTypes.GLASS_KILN_MENU.get(), GlassKilnScreen::new);
        event.register(ModMenuTypes.CERAMIC_CRAFT_MENU.get(), CraftingScreen::new);
        event.register(ModMenuTypes.CERAMIC_KILN_MENU.get(), CeramicKilnScreen::new);
    }

    @SubscribeEvent
    public static void registerRenderers(@NotNull final EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ModBlockEntities.PLATE_BLOCK_ENTITY.get(),
                PlateEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.VASE_BLOCK_ENTITY.get(),
                VaseEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.JAR_BLOCK_ENTITY.get(),
                JarEntityRenderer::new);
    }
}