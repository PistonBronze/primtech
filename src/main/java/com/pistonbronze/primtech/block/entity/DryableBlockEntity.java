package com.pistonbronze.primtech.block.entity;

import com.pistonbronze.primtech.block.BlockEntities;
import com.pistonbronze.primtech.block.ModBlocks;
import com.pistonbronze.primtech.recipe.ModRecipes;
import com.pistonbronze.primtech.recipe.types.AirDryingRecipe;
import com.pistonbronze.primtech.recipe.types.AirDryingRecipeInput;
import com.pistonbronze.primtech.recipe.types.BrickKilnRecipe;
import com.pistonbronze.primtech.recipe.types.BrickKilnRecipeInput;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import java.util.Optional;

public abstract class DryableBlockEntity extends BlockEntity {
    public int dryingProgress;

    public DryableBlockEntity(BlockEntityType<?> type, BlockPos worldPosition, BlockState blockState) {
        super(type, worldPosition, blockState);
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

    public static void tickServer(Level level, BlockPos pos, BlockState state, DryableBlockEntity blockentity){
        if (level instanceof ServerLevel){
            if(level.isBrightOutside()){
                blockentity.dryingProgress += 1;
                ((ServerLevel) level).sendParticles(ParticleTypes.WHITE_SMOKE, pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, 1, 0.1, 0.1, 0.1, 0.1);
                if (blockentity.dryingProgress >= getCurrentRecipe(level, pos).get().value().maxticks()){
                    BlockState oldState = level.getBlockState(pos);
                    BlockState newState = ((BlockItem) getCurrentRecipe(level, pos).get().value().output().create().getItem()).getBlock().defaultBlockState();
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

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return this.saveWithoutMetadata(registries);
    }

    // Handle a received update tag here. The default implementation calls #loadWithComponents here,
    // so you do not need to override this method if you don't plan to do anything beyond that.
    @Override
    public void handleUpdateTag(ValueInput input) {
        super.handleUpdateTag(input);
    }

    private static Optional<RecipeHolder<AirDryingRecipe>> getCurrentRecipe(Level level, BlockPos pos) {
        RecipeManager repMan = ((ServerLevel) level).recipeAccess();
        return repMan.getRecipeFor(ModRecipes.AIR_DRYING_TYPE.get(), new AirDryingRecipeInput(new ItemStack(level.getBlockState(pos).getBlock().asItem())), level);
    }
}
