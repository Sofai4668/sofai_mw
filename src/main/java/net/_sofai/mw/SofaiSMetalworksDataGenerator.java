package net._sofai.mw;

import net._sofai.mw.datagen.ModBlockLootTableProvider;
import net._sofai.mw.datagen.ModBlockTagsProvider;
import net._sofai.mw.datagen.ModModelProvider;
import net._sofai.mw.datagen.ModRecipeProvider;
import net._sofai.mw.worldgen.ModFeature;
import net._sofai.mw.worldgen.ModPlacedFeature;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;

public class SofaiSMetalworksDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		var pack = fabricDataGenerator.createPack();

		pack.addProvider(ModModelProvider::new);
		pack.addProvider(ModBlockLootTableProvider::new);
		pack.addProvider(ModRecipeProvider::new);
		pack.addProvider(ModBlockTagsProvider::new);
	}

	@Override
	public void buildRegistry(RegistrySetBuilder registryBuilder) {
		registryBuilder.add(Registries.FEATURE, ModFeature::bootstrap);
		registryBuilder.add(Registries.PLACED_FEATURE, ModPlacedFeature::bootstrap);
	}
}
