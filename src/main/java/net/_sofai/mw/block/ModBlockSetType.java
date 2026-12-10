package net._sofai.mw.block;

import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.properties.BlockSetType;

public record ModBlockSetType(boolean canOpenByHand, boolean canOpenByWindCharge, boolean canButtonBeActivatedByArrows,
                              BlockSetType.PressurePlateSensitivity pressurePlateSensitivity, ResourceKey<BlockSoundSet> blockSoundSet,
                              SoundEvent doorClose, SoundEvent doorOpen, SoundEvent trapdoorClose, SoundEvent trapdoorOpen,
                              SoundEvent pressurePlateClickOff, SoundEvent pressurePlateClickOn, SoundEvent buttonClickOff,
                              SoundEvent buttonClickOn) {

    public static final ModBlockSetType METAL_GRATE;
    private static final java.util.Map<String, BlockSetType> REGISTERED = new java.util.HashMap<>();

    static {
        METAL_GRATE = new ModBlockSetType(true, false, false, BlockSetType.PressurePlateSensitivity.EVERYTHING, BlockSoundSets.COPPER, SoundEvents.COPPER_DOOR_CLOSE, SoundEvents.COPPER_DOOR_OPEN, SoundEvents.COPPER_TRAPDOOR_CLOSE, SoundEvents.COPPER_TRAPDOOR_OPEN, SoundEvents.METAL_PRESSURE_PLATE_CLICK_OFF, SoundEvents.METAL_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON);


    }
    public BlockSetType toBlockSetType() {
        return new BlockSetType(
                canOpenByHand,
                canOpenByWindCharge,
                canButtonBeActivatedByArrows,
                pressurePlateSensitivity,
                blockSoundSet,
                doorClose,
                doorOpen,
                trapdoorClose,
                trapdoorOpen,
                pressurePlateClickOff,
                pressurePlateClickOn,
                buttonClickOff,
                buttonClickOn
        );
    }

}