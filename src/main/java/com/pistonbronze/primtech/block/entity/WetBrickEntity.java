package com.pistonbronze.primtech.block.entity;

import com.pistonbronze.primtech.block.BlockEntities;
import com.pistonbronze.primtech.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class WetBrickEntity extends DryableBlockEntity {
    public WetBrickEntity(BlockPos pos, BlockState state) {
        super(BlockEntities.WET_BRICK_ENTITY.get(), pos, state);
    }
}
