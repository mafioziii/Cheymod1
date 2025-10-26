package com.ctmod.Item1;

import com.ctmod.Block.ModBlocks;
import com.ctmod.CTMod;
import com.ctmod.Item1.items.RubyItem;
import com.ctmod.material.armamat1;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.type.ConsumableComponent;
import net.minecraft.component.type.ConsumableComponents;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.item.consume.ApplyEffectsConsumeEffect;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

import java.util.function.Function;

import static com.ctmod.material.material1.GUIDITE_TOOL_MATERIAL;

public class item {
    // Пример простого предмета:
  
    public static final Item SUSPICIOUS_SUBSTANCE = register("suspicious_substance", Item::new, new Item.Settings());
    //Основной метод------------------------------------------------------------------------------
    //едааа
    //на момент изучения еды я ем орео,ыыыыыыыыыыы и ничего вы мне не сделаете 03.10.2025
    //-------------------
    //nutrition	Устанавливает количество очков голода, которое восполнит ваш предмет.
    //saturationModifier	Устанавливает количество точек насыщенности, которые добавит ваш элемент. это всё для 2 части, так как в 1 там даётся эффект
    //alwaysEdible
    //------------------------
    //1 3 статы это  : 1длительность 2.сила эффекта 3.шанс с запятой можн
    public static final ConsumableComponent POISON_FOOD_CONSUMABLE_COMPONENT = ConsumableComponents.food()
            // The duration is in ticks, 20 ticks = 1 second
            .consumeEffect(new ApplyEffectsConsumeEffect(new StatusEffectInstance(StatusEffects.POISON, 6 * 20, 1), 1.0f))
            .build();
    //2
    public static final FoodComponent POISON_FOOD_COMPONENT = new FoodComponent.Builder()
            .alwaysEdible()
            .build();
//3.регестрация параметров, то есть 1+2
public static final Item POISONOUS_APPLE = register(
        "poisonous_apple",
        Item::new,
        new Item.Settings().food(POISON_FOOD_COMPONENT, POISON_FOOD_CONSUMABLE_COMPONENT)
);

//для предметов из материалов:
    //
public static final Item GUIDITE_SWORD = register(
        "guidite_sword",
        Item::new,
        new Item.Settings().sword(GUIDITE_TOOL_MATERIAL, 3.4f, 1f)
        //Два плавающих значений (1f, 1f) относятся к урону от атаки инструмента и скорости атаки инструмента соответственно.
);
//броня, регестрация
public static final Item GUIDITE_HELMET = register(
        "guidite_helmet",
        Item::new,
        new Item.Settings().armor(armamat1.INSTANCE, EquipmentType.HELMET)
                .maxDamage(EquipmentType.HELMET.getMaxDamage(armamat1.BASE_DURABILITY))
);
    public static final Item GUIDITE_CHESTPLATE = register("guidite_chestplate",
            Item::new,
            new Item.Settings().armor(armamat1.INSTANCE, EquipmentType.CHESTPLATE)
                    .maxDamage(EquipmentType.CHESTPLATE.getMaxDamage(armamat1.BASE_DURABILITY))
    );

    public static final Item GUIDITE_LEGGINGS = register(
            "guidite_leggings",
            Item::new,
            new Item.Settings().armor(armamat1.INSTANCE, EquipmentType.LEGGINGS)
                    .maxDamage(EquipmentType.LEGGINGS.getMaxDamage(armamat1.BASE_DURABILITY))
    );

    public static final Item GUIDITE_BOOTS = register(
            "guidite_boots",
            Item::new,
            new Item.Settings().armor(armamat1.INSTANCE, EquipmentType.BOOTS)
                    .maxDamage(EquipmentType.BOOTS.getMaxDamage(armamat1.BASE_DURABILITY))
    );






//cами вещи

    public static final Item LOLOLO1CGLASSIES = register(
            "lololo1cglasis",
            Item::new,
            new Item.Settings().armor(armamat1.INSTANCE, EquipmentType.HELMET)
                    .rarity(Rarity.EPIC)
                    .maxDamage(EquipmentType.HELMET.getMaxDamage(armamat1.BASE_DURABILITY))
    );







    //какой-то роф метод, но обязателен:
    public static void initialize() {

    }

























































    public static Item register(String name, Function<Item.Settings, Item> itemFactory, Item.Settings settings) {
        // Create the item key.
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(CTMod.MOD_ID, name));

        // Create the item instance.
        Item item = itemFactory.apply(settings.registryKey(itemKey));

        // Register the item.
        Registry.register(Registries.ITEM, itemKey, item);
//Основной метод------------------------------------------------------------------------------


        return item;
    }

}
