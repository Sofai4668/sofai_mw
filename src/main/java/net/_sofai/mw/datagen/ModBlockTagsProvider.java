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

        tag(BlockTags.INCORRECT_FOR_WOODEN_TOOL)
                .add(ModBlocks.getRK(ModBlocks.IRON_GRATE))
                .add(ModBlocks.getRK(ModBlocks.IRON_GRATE_TRAPDOOR))
        ;
        tag(BlockTags.INCORRECT_FOR_GOLD_TOOL)
                .add(ModBlocks.getRK(ModBlocks.IRON_GRATE))
                .add(ModBlocks.getRK(ModBlocks.IRON_GRATE_TRAPDOOR))
        ;
        tag(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.getRK(ModBlocks.IRON_GRATE))
                .add(ModBlocks.getRK(ModBlocks.IRON_GRATE_TRAPDOOR))
        ;
        tag(BlockTags.BLOCKS_LAVA_FIRE_SPREAD)
                .add(ModBlocks.getRK(ModBlocks.IRON_GRATE))
                .add(ModBlocks.getRK(ModBlocks.IRON_GRATE_DOOR))
                .add(ModBlocks.getRK(ModBlocks.IRON_GRATE_TRAPDOOR))
        ;
        tag(BlockTags.ICE_MELTS_WHEN_DESTROYED_ABOVE)
                .add(ModBlocks.getRK(ModBlocks.IRON_GRATE))
                .add(ModBlocks.getRK(ModBlocks.IRON_GRATE_DOOR))
        ;
        tag(BlockTags.BLOCKS_MOTION_IN_HEIGHTMAP_NO_LEAVES)
                .add(ModBlocks.getRK(ModBlocks.IRON_GRATE))
                .add(ModBlocks.getRK(ModBlocks.IRON_GRATE_DOOR))
        ;
        tag(BlockTags.BLOCKS_DOLPHIN_JUMP)
                .add(ModBlocks.getRK(ModBlocks.IRON_GRATE_DOOR))
                .add(ModBlocks.getRK(ModBlocks.IRON_GRATE_TRAPDOOR))
        ;
        tag(BlockTags.CAUSES_SUFFOCATION)
                .add(ModBlocks.getRK(ModBlocks.IRON_GRATE))
                .add(ModBlocks.getRK(ModBlocks.IRON_GRATE_DOOR))
                .add(ModBlocks.getRK(ModBlocks.IRON_GRATE_TRAPDOOR))
        ;
        tag(BlockTags.BLOCKS_MOTION)
                .add(ModBlocks.getRK(ModBlocks.IRON_GRATE))
                .add(ModBlocks.getRK(ModBlocks.IRON_GRATE_DOOR))
        ;
        tag(BlockTags.ENTITIES_CAN_TELEPORT_TO)
                .add(ModBlocks.getRK(ModBlocks.IRON_GRATE))
                .add(ModBlocks.getRK(ModBlocks.IRON_GRATE_DOOR))
                .add(ModBlocks.getRK(ModBlocks.IRON_GRATE_TRAPDOOR))
        ;
        tag(BlockTags.BLOCKS_FLUID_FLOW)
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