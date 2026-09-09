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
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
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
import org.jspecify.annotations.Nullable;

@EventBusSubscriber(modid = PrimTech.MODID)
public abstract class FluidContainerEntity extends BlockEntity {

    public double fluid_bottom;
    public double fluid_top;
    public float edge;

    public FluidStacksResourceHandler fluidHandler;

    protected final ContainerData data;

    public FluidContainerEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        data = new ContainerData() {
            @Override
            public int get(int i) {
                return switch(i){
                    default -> 0;
                };
            }

            @Override
            public void set(int i, int value) {
                ;
            }

            @Override
            public int getCount() {
                return 0;
            }
        };
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        fluidHandler.deserialize(input);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        fluidHandler.serialize(output);
        super.saveAdditional(output);
    }

    public boolean isEmpty(){
        return fluidHandler.getAmountAsInt(0) == 0;
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return this.saveWithoutMetadata(registries);
    }

    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    // Handle a received update tag here. The default implementation calls #loadWithComponents here,
    // so you do not need to override this method if you don't plan to do anything beyond that.
    @Override
    public void handleUpdateTag(ValueInput input) {
        super.handleUpdateTag(input);
    }

    protected void applyImplicitComponents(DataComponentGetter components) {
        super.applyImplicitComponents(components);
        FluidStack fluid = new FluidStack(components.get(ModDataComponents.FLUID_CONTENTS).fluid().getFluid(), components.get(ModDataComponents.FLUID_CONTENTS).amount());
        if (fluid != null) {
            this.fluidHandler.set(0, FluidResource.of(fluid.getFluid()), fluid.getAmount());
        }

    }

    protected void collectImplicitComponents(DataComponentMap.Builder components) {
        super.collectImplicitComponents(components);
        if (this.fluidHandler.getResource(0) != FluidResource.EMPTY) {
            components.set(ModDataComponents.FLUID_CONTENTS, new FluidHolder(this.fluidHandler.getResource(0), this.fluidHandler.getAmountAsInt(0), this.fluidHandler.getCapacityAsInt(0, FluidResource.EMPTY)));
        }

    }

    public void removeComponentsFromTag(ValueOutput output) {
        super.removeComponentsFromTag(output);
        output.discard("FluidContents");
    }

    public FluidStacksResourceHandler getFluidStorage(){
        return this.fluidHandler;
    }

    @SubscribeEvent
    private static void registerTooltips(RegisterTooltipAppendersEvent event) {
        event.registerAppender(TooltipLocation.TAIL, TooltipAppender.createComponentAppender(ModDataComponents.FLUID_CONTENTS.get()));
    }

    public int getSolids() {
        return 1;
    }

    public Block getLastMelted() {
        return Blocks.GLAZED_TERRACOTTA.lime();
    }

    public Block getDefaultMeltBlock() {
        return Blocks.GLAZED_TERRACOTTA.lime();
    }

    public void pourInAmount(int amount, FluidResource fluid) {
        fluidHandler.set(0, fluid, fluidHandler.getAmountAsInt(0) + amount);
    }
    public boolean isFull(){
        return fluidHandler.getAmountAsInt(0) == fluidHandler.getCapacityAsInt(0, fluidHandler.getResource(0));
    }
}
