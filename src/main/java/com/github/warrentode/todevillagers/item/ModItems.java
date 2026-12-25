package com.github.warrentode.todevillagers.item;

import com.github.warrentode.todevillagers.item.custom.CrushedGlassItem;
import com.github.warrentode.todevillagers.item.custom.GlassblowerShearsItem;
import com.github.warrentode.todevillagers.item.custom.GlassblowingPipeItem;
import com.github.warrentode.todevillagers.item.custom.MarverItem;
import com.github.warrentode.todevillagers.item.material.ModArmorMaterials;
import com.github.warrentode.todevillagers.item.material.ModTiers;
import com.github.warrentode.todevillagers.sounds.ModSounds;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.equipment.ArmorType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;

import static com.github.warrentode.todevillagers.TodeVillagers.MODID;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);

    public static final DeferredItem<@NotNull Item> CHAKRA_DREAM_MUSIC_DISC = ITEMS.registerItem("chakra_dream_music_disc",
            properties -> new Item(properties.jukeboxPlayable(ModSounds.CHAKRA_DREAM_KEY)
                    .rarity(Rarity.UNCOMMON).stacksTo(1)));

    public static final DeferredItem<@NotNull Item> MARVER = ITEMS.registerItem("marver",
            properties -> new MarverItem(properties.durability(64)));

    public static final DeferredItem<@NotNull Item> GLASSBLOWING_PIPE = ITEMS.registerItem("glassblowing_pipe",
            properties -> new GlassblowingPipeItem(properties.durability(64)));
    public static final DeferredItem<@NotNull Item> GLASSBLOWER_SHEARS = ITEMS.registerItem("glassblower_shears",
            properties -> new GlassblowerShearsItem(properties.durability(64)));
    public static final DeferredItem<@NotNull Item> CRUSHED_GLASS = ITEMS.registerItem("crushed_glass",
            properties -> new CrushedGlassItem(properties.stacksTo(64)));

    public static final DeferredItem<@NotNull Item> KNIFE_CERAMIC = ITEMS.registerItem("knife_ceramic",
            properties -> new Item(properties.sword(ModTiers.CERAMIC, -1, -2.0F)));
    public static final DeferredItem<@NotNull Item> CHISEL_IRON = ITEMS.registerItem("chisel_iron",
            properties -> new Item(properties.durability(250)));
    public static final DeferredItem<@NotNull Item> CERAMIC_CHIP = ITEMS.registerItem("ceramic_chip",
            properties -> new Item(properties.stacksTo(64)));

    public static final DeferredItem<@NotNull Item> CERAMIC_HELMET = ITEMS.registerItem("ceramic_helmet",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.CERAMIC, ArmorType.HELMET)));
    public static final DeferredItem<@NotNull Item> CERAMIC_CHESPLATE = ITEMS.registerItem("ceramic_chestplate",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.CERAMIC, ArmorType.CHESTPLATE)));
    public static final DeferredItem<@NotNull Item> CERAMIC_LEGGINGS = ITEMS.registerItem("ceramic_leggings",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.CERAMIC, ArmorType.LEGGINGS)));
    public static final DeferredItem<@NotNull Item> CERAMIC_BOOTS = ITEMS.registerItem("ceramic_boots",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.CERAMIC, ArmorType.BOOTS)));

    public static @NotNull ResourceKey<@NotNull Item> getKey(Item item) {
        //noinspection OptionalGetWithoutIsPresent
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }
    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}