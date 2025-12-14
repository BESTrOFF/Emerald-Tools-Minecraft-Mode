package com.love;

import com.love.items.ModItems;
import net.fabricmc.api.ModInitializer;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;

public class Emeraldtools implements ModInitializer {
	public static final String MOD_ID = "emeraldtools";


	@Override
	public void onInitialize() {
        ModItems.initialize();
	}
}