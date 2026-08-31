package com.pistonbronze.primtech.fluid;

import com.pistonbronze.primtech.PrimTech;
import com.pistonbronze.primtech.block.ModBlocks;
import com.pistonbronze.primtech.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import static com.pistonbronze.primtech.fluid.ModFluidTypes.IRON_BACTERIA_WATER_TYPE;

public class ModFluids {
    public static final DeferredRegister<Fluid> FLUIDS =
            DeferredRegister.create(Registries.FLUID, PrimTech.MODID);

    public static final DeferredHolder<Fluid, BaseFlowingFluid.Source> IRON_BACTERIA_WATER = FLUIDS.register(
            "iron_bacteria_water",
            () -> new BaseFlowingFluid.Source(ModFluids.IRON_BACTERIA_WATER_PROPERTIES));

    public static final DeferredHolder<Fluid, BaseFlowingFluid.Flowing> FLOWING_IRON_BACTERIA_WATER = FLUIDS.register(
            "flowing_iron_bacteria_water",
            () -> new BaseFlowingFluid.Flowing(ModFluids.IRON_BACTERIA_WATER_PROPERTIES));

    public static final BaseFlowingFluid.Properties IRON_BACTERIA_WATER_PROPERTIES =
            new BaseFlowingFluid.Properties(IRON_BACTERIA_WATER_TYPE, IRON_BACTERIA_WATER, FLOWING_IRON_BACTERIA_WATER)
                    .block(ModBlocks.IRON_BACTERIA_WATER)
                    .bucket(ModItems.IRON_BACTERIA_BUCKET);

    public static void register(IEventBus eventBus) {
        FLUIDS.register(eventBus);
    }
}
