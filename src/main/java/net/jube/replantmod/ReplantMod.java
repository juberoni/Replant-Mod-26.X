package net.jube.replantmod;

import net.fabricmc.api.ModInitializer;

import net.jube.replantmod.events.RightClickCropEvents;
import net.jube.replantmod.item.ModCreativeModeTabs;
import net.jube.replantmod.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ReplantMod implements ModInitializer {
	public static final String MOD_ID = "replantmod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {

		ModCreativeModeTabs.registerModCreativeModeTabs();

		//REGISTER ITEMS AND BLOCKS
		ModItems.registerModItems();

		//REGISTER EVENTS
		RightClickCropEvents.registerModEvents();

	}
}