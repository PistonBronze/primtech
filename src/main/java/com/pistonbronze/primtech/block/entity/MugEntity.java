package com.pistonbronze.primtech.block.entity;

import com.pistonbronze.primtech.PrimTech;
import com.pistonbronze.primtech.block.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.transfer.fluid.FluidStacksResourceHandler;

@EventBusSubscriber(modid = PrimTech.MODID)
public class MugEntity extends FluidContainerEntity {



    public MugEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.MUG_ENTITY.get() ,pos, state);
        this.fluid_bottom = 0.0625;
        this.fluid_top = 0.625;
        this.edge = 6.0f;
        this.fluidHandler = new FluidStacksResourceHandler(1, 250){
            @Override
            protected void onContentsChanged(int slot, FluidStack prevCont){
                setChanged();
                if(!level.isClientSide()){
                    level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), 1);
                }
            }
        };
    }


}
