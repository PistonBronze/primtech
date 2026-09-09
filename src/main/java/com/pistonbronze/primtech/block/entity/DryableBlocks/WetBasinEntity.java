package com.pistonbronze.primtech.block.entity.DryableBlocks;

import com.pistonbronze.primtech.block.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public class WetBasinEntity extends DryableBlockEntity {
    public WetBasinEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.WET_BASIN_ENTITY.get(), pos, state);
    }
}
