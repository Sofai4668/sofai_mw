package net._sofai.mw.block;

import net._sofai.mw.SofaiSMetalworks;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

import java.util.function.Function;

public class ModBlocks {
    //other

    public static final Block CUT_IRON = registerBlock("cut_iron",
            properties -> new Block(properties.mapColor(MapColor.METAL).instrument(NoteBlockInstrument.IRON_XYLOPHONE).requiresCorrectToolForDrops().strength(5.0F, 6.0F).sound(BlockSoundSets.IRON)));
    public static final Block CUT_IRON_STAIRS = registerBlock("cut_iron_stairs",
            properties -> new StairBlock(ModBlocks.CUT_IRON.defaultBlockState(),properties.mapColor(MapColor.METAL).instrument(NoteBlockInstrument.IRON_XYLOPHONE).requiresCorrectToolForDrops().strength(5.0F, 6.0F).sound(BlockSoundSets.IRON)));
    public static final Block CUT_IRON_SLAB = registerBlock("cut_iron_slab",
            properties -> new SlabBlock(properties.mapColor(MapColor.METAL).instrument(NoteBlockInstrument.IRON_XYLOPHONE).requiresCorrectToolForDrops().strength(5.0F, 6.0F).sound(BlockSoundSets.IRON)));


    public static final Block IRON_GRATE = registerBlock("iron_grate",
            properties -> new WaterloggedTransparentBlock(properties.strength(3.0F, 6.0F).sound(BlockSoundSets.COPPER_GRATE).mapColor(MapColor.STONE).noOcclusion().requiresCorrectToolForDrops().isValidSpawn(Blocks::never).isRedstoneConductor(Blocks::never).isSuffocating(Blocks::never)));
    public static final Block IRON_GRATE_DOOR = registerBlock("iron_grate_door",
            properties -> new DoorBlock(ModBlockSetType.METAL_GRATE.toBlockSetType(),properties.sound(BlockSoundSets.COPPER_GRATE).mapColor(MapColor.STONE).requiresCorrectToolForDrops().strength(5.0F).noOcclusion().isValidSpawn(Blocks::never)));
    public static final Block IRON_GRATE_TRAPDOOR = registerBlock("iron_grate_trapdoor",
            properties -> new TrapDoorBlock(ModBlockSetType.METAL_GRATE.toBlockSetType(),properties.sound(BlockSoundSets.COPPER_GRATE).mapColor(MapColor.STONE).requiresCorrectToolForDrops().strength(5.0F).noOcclusion().isValidSpawn(Blocks::never)));

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(SofaiSMetalworks.MOD_ID, name))));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(SofaiSMetalworks.MOD_ID, name), toRegister);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(SofaiSMetalworks.MOD_ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(SofaiSMetalworks.MOD_ID, name)))));
    }

    private static Block registerBlockWithoutBlockItem(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(SofaiSMetalworks.MOD_ID, name))));
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(SofaiSMetalworks.MOD_ID, name), toRegister);
    }

    public static void registerModBlocks() {
        SofaiSMetalworks.LOGGER.info("Registering Blocks for " + SofaiSMetalworks.MOD_ID);
        //tabs and placement
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(output -> {
            output.insertAfter(Items.IRON_BLOCK, IRON_GRATE, IRON_GRATE_DOOR, IRON_GRATE_TRAPDOOR, CUT_IRON, CUT_IRON_STAIRS, CUT_IRON_SLAB);
        });
    }

    public static ResourceKey<Block> getRK(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }

}
