package com.github.warrentode.todevillagers.item.material;

import com.github.warrentode.todevillagers.TodeVillagers;
import com.github.warrentode.todevillagers.utils.ModTags;
import com.google.common.collect.Maps;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

public class ModArmorMaterials {
    public static final ResourceKey<? extends Registry<EquipmentAsset>> ROOT_ID = ResourceKey.createRegistryKey(Identifier.withDefaultNamespace("equipment_asset"));

    public static final ResourceKey<EquipmentAsset> CERAMIC_KEY = ResourceKey.create(ROOT_ID, Identifier.fromNamespaceAndPath(TodeVillagers.MODID, "ceramic"));

    public static final ArmorMaterial CERAMIC = new ArmorMaterial(12,
            makeDefense(1, 2, 3, 1, 0), 5, SoundEvents.ARMOR_EQUIP_GENERIC,
            0.0F, 0.0F, ModTags.Items.CERAMIC_REPAIRABLE, CERAMIC_KEY);

    /**
     * @noinspection SameParameterValue
     */
    @Contract("_, _, _, _, _ -> new")
    private static @NotNull Map<ArmorType, Integer> makeDefense(int boots, int legs, int chest, int helm, int body) {
        return Maps.newEnumMap(
                Map.of(ArmorType.BOOTS, boots, ArmorType.LEGGINGS, legs, ArmorType.CHESTPLATE, chest, ArmorType.HELMET, helm, ArmorType.BODY, body)
        );
    }
}