package com.pistonbronze.primtech.block.entity;

import com.pistonbronze.primtech.block.BlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public class WetPinchbowlEntity extends DryableBlockEntity {
    public WetPinchbowlEntity(BlockPos pos, BlockState state) {
        super(BlockEntities.WET_PINCHBOWL_ENTITY.get(), pos, state);
    }
}
