package com.github.warrentode.todevillagers;

import com.github.warrentode.todevillagers.block.ModBlockEntities;
import com.github.warrentode.todevillagers.block.ModBlocks;
import com.github.warrentode.todevillagers.block.custom.ceramics_table.CeramicTableBlockEntity;
import com.github.warrentode.todevillagers.block.custom.glasskiln.GlassKilnBlockEntity;
import com.github.warrentode.todevillagers.item.ModItems;
import com.github.warrentode.todevillagers.recipes.ModRecipes;
import com.github.warrentode.todevillagers.sounds.ModSounds;
import com.github.warrentode.todevillagers.utils.ModCreativeModeTab;
import com.github.warrentode.todevillagers.utils.ModMenuTypes;
import com.github.warrentode.todevillagers.villagers.ModVillagers;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

@Mod(TodeVillagers.MODID)
public class TodeVillagers {
    public static final String MODID = "todevillagers";
    public static final Logger LOGGER = LogManager.getLogger();

    public TodeVillagers(@NotNull IEventBus modEventBus, @NotNull ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.LOCAL, Config.SPEC, MODID + "/common.toml");
        modEventBus.addListener(this::registerCapabilities);

        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        ModMenuTypes.register(modEventBus);
        ModRecipes.register(modEventBus);
        ModVillagers.register(modEventBus);
        ModSounds.register(modEventBus);
        ModCreativeModeTab.CREATIVE_TABS.register(modEventBus);
    }

    private void registerCapabilities(final @NotNull RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(
                Capabilities.Item.BLOCK,
                ModBlockEntities.GLASS_KILN_ENTITY.get(),
                GlassKilnBlockEntity::getItemHandler
        );
        event.registerBlockEntity(
                Capabilities.Item.BLOCK,
                ModBlockEntities.CERAMICS_TABLE_ENTITY.get(),
                CeramicTableBlockEntity::getItemHandler
        );
        event.registerBlockEntity(
                Capabilities.Item.BLOCK,
                ModBlockEntities.JAR_BLOCK_ENTITY.get(),
                (jarBlockEntity, side) -> jarBlockEntity.getItems()
        );
    }
}