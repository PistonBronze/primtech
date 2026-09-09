package com.pistonbronze.primtech.block.entity.renderer;

import com.pistonbronze.primtech.client.RenderFace;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluid;

public class FluidContainerRenderState extends BlockEntityRenderState {
    public boolean hasFluid;
    public Fluid fluid;
    public double fluidY;
    public int fluidColor;
    public float edge;
    public RenderFace solidsFace;
    public float solidsPercentage;
    public int solidsColor;
}
