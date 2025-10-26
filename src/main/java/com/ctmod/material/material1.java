package com.ctmod.material;

import net.minecraft.item.Item;
import net.minecraft.item.ToolMaterial;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class material1 {
    //incorrectBlocksForDrops	Если блок указан в теге incorrectBlocksForDrops, это означает, что при использовании инструмента, изготовленного из этого ToolMaterial, с этого блока не будут выпадать какие-либо предметы.
    //durability	Долговечность всех инструментов, изготовленных из этого ToolMaterial.
    //speed	Скорость майнинга инструментов, изготовленных из этого ToolMaterial.
    //attackDamageBonus	Инструменты, изготовленные из этого ToolMaterial, будут наносить дополнительный урон при атаке.
    //enchantmentValue	"Зачарованность" инструментов, изготовленных из этого ToolMaterial.
    //repairItems	Любые предметы, указанные в этом теге, могут быть использованы для ремонта инструментов из этого ToolMaterial на наковальне.
    //для починкии
    private static final TagKey<Item> REPAIRS_GUIDITE_ARMOR =
            TagKey.of(RegistryKeys.ITEM, Identifier.of("ctmod", "armat"));
    //не забудь создать дсон файл для этого

    public static final ToolMaterial GUIDITE_TOOL_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_WOODEN_TOOL,
            455,
            5.0F,
            1.5F,
            22,
            material1.REPAIRS_GUIDITE_ARMOR
    );
}
