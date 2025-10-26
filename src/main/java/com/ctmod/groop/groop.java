package com.ctmod.groop;

import com.ctmod.Block.ModBlocks;
import com.ctmod.Item1.item;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.block.Block;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;


public class groop {


        public static final ItemGroup MY_MOD_GROUP = FabricItemGroup.builder()
                .icon(() -> new ItemStack(item.GUIDITE_CHESTPLATE)) // Иконка вкладки
                .displayName(Text.translatable("itemGroup.ctmod.my_group")) // Название
                .entries((displayContext, entries) -> {
                    // Добавление предметов в группу
                    entries.add(item.POISONOUS_APPLE);
                    entries.add(item.GUIDITE_CHESTPLATE);
                    entries.add(item.GUIDITE_SWORD);
                    entries.add(item.GUIDITE_BOOTS);
                    entries.add(item.GUIDITE_HELMET);
                    entries.add(item.GUIDITE_LEGGINGS);
                    entries.add(ModBlocks.CONDENSED_DIRT);



                    // Можно добавлять блоки и другие элементы

                })
                .build();

        // Регистрация в главном классе мода
        public static void registerItemGroups() {
            Registry.register(Registries.ITEM_GROUP,
                    Identifier.of("ctmod", "my_group"),
                    MY_MOD_GROUP);
        }
    }

