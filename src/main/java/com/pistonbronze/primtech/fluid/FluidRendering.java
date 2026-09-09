package com.pistonbronze.primtech.fluid;

import com.pistonbronze.primtech.PrimTech;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.Level;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterFluidModelsEvent;
import net.neoforged.neoforge.client.fluid.FluidTintSource;
import net.neoforged.neoforge.client.fluid.FluidTintSources;

@EventBusSubscriber(modid = PrimTech.MODID, value = Dist.CLIENT)
public class FluidRendering {
    @SubscribeEvent // on the mod event bus only on the physical client
    private static void registerFluidModels(RegisterFluidModelsEvent event) {
        event.register(new FluidModel.Unbaked(
                        new Material(Identifier.fromNamespaceAndPath("minecraft", "block/water_still")),
                        new Material(Identifier.fromNamespaceAndPath("minecraft", "block/water_flow")),
                        new Material(Identifier.fromNamespaceAndPath("minecraft", "block/water_overlay")),
                        FluidTintSources.constant(0xffbf401d),
                        null),
                ModFluids.IRON_BACTERIA_WATER,
                ModFluids.FLOWING_IRON_BACTERIA_WATER
        );
    }
}
