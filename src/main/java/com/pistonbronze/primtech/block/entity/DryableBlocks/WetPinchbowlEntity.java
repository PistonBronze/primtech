package com.pistonbronze.primtech.block.entity.DryableBlocks;

import com.pistonbronze.primtech.block.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public class WetPinchbowlEntity extends DryableBlockEntity {
    public WetPinchbowlEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.WET_PINCHBOWL_ENTITY.get(), pos, state);
    }
}
