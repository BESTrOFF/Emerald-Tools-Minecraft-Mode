package com.love.items;

import com.love.materials.ModMaterials;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;


public class ModItems {
    public static final Item EMERALD_AXE = ItemRegistrator.register(
            "emerald_axe",
            Item::new,
            new Item.Properties().axe(ModMaterials.EMERALD, 6.5f, 2.0f).enchantable(10)
    );

    public static final Item EMERALD_PICKAXE = ItemRegistrator.register(
            "emerald_pickaxe",
            Item::new,
            new Item.Properties().pickaxe(ModMaterials.EMERALD, 2.5f, 5)
    );

    public static final Item EMERALD_SHOVEL = ItemRegistrator.register(
            "emerald_shovel",
            Item::new,
            new Item.Properties().shovel(ModMaterials.EMERALD, 3, 5)
    );

    public static final Item EMERALD_HOE = ItemRegistrator.register(
            "emerald_hoe",
            properties -> new HoeItem(ModMaterials.EMERALD, 2.5f, 5, properties),
            new Item.Properties()
    );

    public static final Item EMERALD_SWORD = ItemRegistrator.register(
            "emerald_sword",
            Item::new,
            new Item.Properties().sword(ModMaterials.EMERALD, 8f, 5)
    );


    public static void initialize() {
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
                .register((itemGroup) -> {
                            itemGroup.accept(EMERALD_AXE);
                            itemGroup.accept(EMERALD_PICKAXE);
                            itemGroup.accept(EMERALD_SHOVEL);
                            itemGroup.accept(EMERALD_HOE);
                });

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT)
                .register((itemGroup) -> {
                    itemGroup.accept(EMERALD_SWORD);
                });
    }
}