package com.pistonbronze.primtech.block.entity;

import com.pistonbronze.primtech.block.BlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public class WetMugEntity extends DryableBlockEntity {
    public WetMugEntity(BlockPos pos, BlockState state) {
        super(BlockEntities.WET_MUG_ENTITY.get(), pos, state);
    }
}
