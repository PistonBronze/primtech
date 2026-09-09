package com.pistonbronze.primtech.block.entity;

import com.pistonbronze.primtech.PrimTech;
import com.pistonbronze.primtech.block.ModBlockEntities;
import com.pistonbronze.primtech.datacomps.ModDataComponents;
import com.pistonbronze.primtech.datacomps.custom.FluidHolder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.tooltip.TooltipAppender;
import net.neoforged.neoforge.common.tooltip.TooltipLocation;
import net.neoforged.neoforge.event.RegisterTooltipAppendersEvent;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.fluid.FluidStacksResourceHandler;

@EventBusSubscriber(modid = PrimTech.MODID)
public class PotEntity extends FluidContainerEntity {



    public PotEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.POT_ENTITY.get() ,pos, state);
        this.fluid_bottom = 0.0625;
        this.fluid_top = 1;
        this.edge = 3.0f;
        this.fluidHandler = new FluidStacksResourceHandler(1, 1000){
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
