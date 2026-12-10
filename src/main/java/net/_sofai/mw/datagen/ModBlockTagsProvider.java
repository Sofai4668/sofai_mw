package net._sofai.mw.datagen;

import net._sofai.mw.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.getRK(ModBlocks.IRON_GRATE))
                .add(ModBlocks.getRK(ModBlocks.IRON_GRATE_DOOR))
                .add(ModBlocks.getRK(ModBlocks.IRON_GRATE_TRAPDOOR))
        ;
        tag(BlockTags.DOORS)
                .add((ModBlocks.getRK(ModBlocks.IRON_GRATE_DOOR)))
        ;
        tag(BlockTags.MOB_INTERACTABLE_DOORS)
                .add((ModBlocks.getRK(ModBlocks.IRON_GRATE_DOOR)))
        ;
        tag(BlockTags.TRAPDOORS)
                .add((ModBlocks.getRK(ModBlocks.IRON_GRATE_TRAPDOOR)))
        ;
    }
}