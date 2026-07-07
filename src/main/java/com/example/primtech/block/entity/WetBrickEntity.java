package com.example.primtech.block.entity;

import com.example.primtech.BlockEntities;
import com.example.primtech.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class WetBrickEntity extends BlockEntity {
    public int dryingProgress;

    public WetBrickEntity(BlockPos pos, BlockState state) {
        super(BlockEntities.WET_BRICK_ENTITY.get(), pos, state);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        this.dryingProgress = input.getIntOr("drying_progress", (short)0);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.putInt("drying_progress", this.dryingProgress);
    }

    public static void tickServer(Level level, BlockPos pos, BlockState state, WetBrickEntity blockentity){
        if (level instanceof ServerLevel){
            if(level.isBrightOutside() && level.canSeeSky(pos)){
                blockentity.dryingProgress += 1;
                ((ServerLevel) level).sendParticles(ParticleTypes.WHITE_SMOKE, pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, 1, 0.1, 0.1, 0.1, 0.1);
                if (blockentity.dryingProgress >= 12000){
                    BlockState oldState = level.getBlockState(pos);
                    BlockState newState = ModBlocks.DRY_BRICK.get().defaultBlockState();
                    for (Property<?> property : oldState.getProperties()) {
                        if (newState.hasProperty(property)) {
                            newState = copyStateProperty(newState, oldState, property);
                        }
                    }
                    level.setBlockAndUpdate(pos, newState);
                }
            }
        }
    }
    private static <T extends Comparable<T>> BlockState copyStateProperty(BlockState targetState, BlockState oldState, Property<T> property) {
        return targetState.setValue(property, oldState.getValue(property));
    }
}
