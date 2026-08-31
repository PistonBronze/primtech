package com.pistonbronze.primtech.block.entity;

import com.pistonbronze.primtech.block.BlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public class WetBasinEntity extends DryableBlockEntity {
    public WetBasinEntity(BlockPos pos, BlockState state) {
        super(BlockEntities.WET_BASIN_ENTITY.get(), pos, state);
    }
}
