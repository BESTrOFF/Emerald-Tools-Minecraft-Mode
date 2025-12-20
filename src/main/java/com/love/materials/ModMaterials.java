package com.love.materials;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;

public class ModMaterials {
    private static final TagKey<Item> EMERALD_REPAIR_TAG = TagKey.create(
            Registries.ITEM,
            ResourceLocation.parse("emeraldtools:emerald_repair_materials")
    );

    public static final ToolMaterial EMERALD = new ToolMaterial(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
            1000,
            8.0F,
            1.5F,
            9,
            EMERALD_REPAIR_TAG
    );
}
