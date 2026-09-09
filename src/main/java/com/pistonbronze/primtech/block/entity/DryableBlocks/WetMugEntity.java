package com.pistonbronze.primtech.block.entity.DryableBlocks;

import com.pistonbronze.primtech.block.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public class WetMugEntity extends DryableBlockEntity {
    public WetMugEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.WET_MUG_ENTITY.get(), pos, state);
    }
}
