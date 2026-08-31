package com.pistonbronze.primtech.fluid;

import com.pistonbronze.primtech.PrimTech;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Util;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class ModFluidTypes {

    public static final DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(NeoForgeRegistries.FLUID_TYPES, PrimTech.MODID);

    public static final DeferredHolder<FluidType, FluidType> IRON_BACTERIA_WATER_TYPE = FLUID_TYPES.register(
            "iron_bacteria_water",
            id -> new FluidType(FluidType.Properties.create()
                    .descriptionId(Util.makeDescriptionId("fluid", id))
                    .sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL)
                    .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)
                    .canDrown(true)
                    .canSwim(true)
                    .supportsBoating(true)
                    .isWaterLike(true)
            ));
    public static void register(IEventBus eventBus) {
        FLUID_TYPES.register(eventBus);
    }
}
