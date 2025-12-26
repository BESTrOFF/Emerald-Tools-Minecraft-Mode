package com.love;

import com.love.items.ModItems;
import net.fabricmc.api.ModInitializer;

public class Emeraldtools implements ModInitializer {
	public static final String MOD_ID = "emeraldtools";


	@Override
	public void onInitialize() {
        ModItems.initialize();
	}
}