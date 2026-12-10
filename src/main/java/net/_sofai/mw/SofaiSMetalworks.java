package net._sofai.mw;

import net._sofai.mw.block.ModBlocks;
import net._sofai.mw.item.ModItems;
import net._sofai.mw.stat.ModStats;
import net._sofai.mw.worldgen.gen.ModWorldGeneration;
import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SofaiSMetalworks implements ModInitializer {
	public static final String MOD_ID = "sofai_mw";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
		ModStats.registerStats();
		ModWorldGeneration.generateModWorldGen();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

}
