package net._sofai.mw.datagen;

import net._sofai.mw.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootSubProvider {
    public ModBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {

        dropSelf(ModBlocks.IRON_GRATE);
        dropSelf(ModBlocks.IRON_GRATE_TRAPDOOR);
        add(ModBlocks.IRON_GRATE_DOOR, this::createDoorTable);
        dropSelf(ModBlocks.CUT_IRON);
        dropSelf(ModBlocks.CUT_IRON_STAIRS);
        add(ModBlocks.CUT_IRON_SLAB, this::createSlabItemTable);


    }
}
