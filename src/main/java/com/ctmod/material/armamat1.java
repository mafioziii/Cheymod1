package com.ctmod.material;

import com.ctmod.CTMod;
import net.minecraft.item.Item;
import net.minecraft.item.equipment.ArmorMaterial;
import net.minecraft.item.equipment.EquipmentAsset;
import net.minecraft.item.equipment.EquipmentAssetKeys;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;

import java.util.Map;




public class armamat1 {
    //Конструктор ArmorMaterial принимает следующие параметры в указанном порядке:
    //
    //Параметр	Описание
    //durability	Базовая прочность всех частей брони, которая используется при расчете общей прочности каждого отдельного частей брони, в котором используется этот материал. Это должна быть базовая константа прочности, которую вы создали ранее.
    //defense	Сопоставление EquipmentType (перечисление, представляющее каждый слот для брони) с целым значением, которое указывает защитную ценность материала при использовании в соответствующем слоте для брони.
    //enchantmentValue	"Зачаровываемость" предметов брони, в которых используется этот материал.
    //equipSound	Запись в реестре звукового события, которое воспроизводится, когда вы надеваете броню, в которой используется этот материал. Для получения дополнительной информации о звуках посетите страницу Пользовательские звуки.
    //toughness	Плавающее значение, которое отражает "прочность" материала брони - по сути, то, насколько хорошо броня будет поглощать урон.
    //knockbackResistance	Плавающее значение, представляющее собой величину сопротивления удару, которую материал брони обеспечивает владельцу.
    //repairIngredient	Метка предмета, представляющая все предметы, которые могут быть использованы для ремонта доспехов из этого материала в наковальне.
    //assetId	Ключ реестра EquipmentAsset. Это должна быть константа ключа реестра активов оборудования, созданная вами ранее.
    //базовая прочность
    public static final int BASE_DURABILITY = 15;
    //для починки
    private static final TagKey<Item> REPAIRS_GUIDITE_ARMOR =
            TagKey.of(RegistryKeys.ITEM, Identifier.of("ctmod", "poc"));
    public static final RegistryKey<EquipmentAsset> GUIDITE_ARMOR_MATERIAL_KEY = RegistryKey.of(EquipmentAssetKeys.REGISTRY_KEY, Identifier.of(CTMod.MOD_ID, "guidite"));
    public static final ArmorMaterial INSTANCE = new ArmorMaterial(
            BASE_DURABILITY,
            Map.of(
                    EquipmentType.HELMET, 3,
                    EquipmentType.CHESTPLATE, 8,
                    EquipmentType.LEGGINGS, 6,
                    EquipmentType.BOOTS, 3
            ),
            5,
            SoundEvents.ITEM_ARMOR_EQUIP_IRON,
            0.0F,
            0.0F,
            REPAIRS_GUIDITE_ARMOR,
            GUIDITE_ARMOR_MATERIAL_KEY
    );
}
