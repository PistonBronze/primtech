package com.pistonbronze.primtech.block.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.pistonbronze.primtech.block.entity.FluidContainerEntity;
import com.pistonbronze.primtech.client.RenderFace;
import com.pistonbronze.primtech.client.RenderUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.fluids.FluidStack;
import org.jspecify.annotations.Nullable;

public class FluidContainerRenderer implements BlockEntityRenderer<FluidContainerEntity, FluidContainerRenderState> {

    public FluidContainerRenderer(BlockEntityRendererProvider.Context context){

    }

    @Override
    public FluidContainerRenderState createRenderState() {
        return new FluidContainerRenderState();
    }

    @Override
    public void extractRenderState(FluidContainerEntity blockEntity, FluidContainerRenderState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        BlockEntityRenderer.super.extractRenderState(blockEntity, state, partialTicks, cameraPosition, breakProgress);


        state.hasFluid = false;
        state.fluid = null;

        var tank = blockEntity.getFluidStorage();
        var level = blockEntity.getLevel();
        if (level == null) {
            return;
        }

        var fluidStack = new FluidStack(tank.getResource(0).getFluid(), tank.getAmountAsInt(0));
        var liquid = (float) fluidStack.getAmount() / (float) tank.getCapacityAsInt(0, tank.getResource(0));

        if (!fluidStack.isEmpty() && liquid != 0) {
            var fluid = fluidStack.getFluid();
            var color = RenderUtil.getFluidColor(fluidStack.getFluid(), level, blockEntity.getBlockPos());
            state.hasFluid = true;
            state.fluid = fluid;
            state.fluidY = Mth.lerp(liquid, blockEntity.fluid_bottom, blockEntity.fluid_top);
            state.edge = blockEntity.edge;
            state.fluidColor = color == -1 ? 0xFFFFFFFF : color;
        }
    }

    @Override
    public void submit(FluidContainerRenderState state, PoseStack stack, SubmitNodeCollector collector, CameraRenderState cameraRenderState) {
        stack.pushPose();
        if (state.hasFluid && state.fluid != null) {
            int r = (state.fluidColor >> 16) & 0xff;
            int g = (state.fluidColor >> 8) & 0xff;
            int b = state.fluidColor & 0xff;
            collector.submitCustomGeometry(stack, RenderUtil.getFluidRenderType(state.fluid), (pose, buffer) ->
                    RenderUtil.renderFlatFluidSprite(buffer, pose, (float) state.fluidY, state.edge, state.lightCoords, r, g, b, state.fluid)
            );
        }
        stack.popPose();
    }
}

