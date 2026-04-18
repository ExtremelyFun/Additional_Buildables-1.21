package net.extremelyfun.additional_buildables;

import net.extremelyfun.additional_buildables.Item.ModItems;
import net.extremelyfun.additional_buildables.block.ModBlocks;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AdditionalBuildables implements ModInitializer {
	public static final String MOD_ID = "additional_buildables";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
        ModItems.registerModItems();
        ModBlocks.registerModBlocks();
	}
}