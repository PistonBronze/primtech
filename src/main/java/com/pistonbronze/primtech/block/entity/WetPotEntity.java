package com.pistonbronze.primtech.block.entity;

import com.pistonbronze.primtech.block.BlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public class WetPotEntity extends DryableBlockEntity {
    public WetPotEntity(BlockPos pos, BlockState state) {
        super(BlockEntities.WET_POT_ENTITY.get(), pos, state);
    }
}
