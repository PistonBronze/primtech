package com.pistonbronze.primtech.fluid;

import net.minecraft.world.level.material.FluidState;
import net.neoforged.neoforge.client.fluid.FluidTintSource;

public final class IronBacteriaTintSource implements FluidTintSource {
    public static final IronBacteriaTintSource INSTANCE = new IronBacteriaTintSource();

    private IronBacteriaTintSource() {}

    @Override
    public int color(FluidState state) {
        return 0xffbf401d;
    }
}