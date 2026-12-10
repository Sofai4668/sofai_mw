package net._sofai.mw.datagen;

import net._sofai.mw.block.ModBlocks;
import net._sofai.mw.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.world.level.block.Blocks;

public class ModModelProvider extends FabricModelProvider {
    public  ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createTrivialCube(ModBlocks.IRON_GRATE);
        blockModelGenerators.createTrapdoor(ModBlocks.IRON_GRATE_TRAPDOOR);
        blockModelGenerators.createDoor(ModBlocks.IRON_GRATE_DOOR);

        blockModelGenerators.family(ModBlocks.CUT_IRON)
                .stairs(ModBlocks.CUT_IRON_STAIRS)
                .slab(ModBlocks.CUT_IRON_SLAB)
                ;
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {}
}
