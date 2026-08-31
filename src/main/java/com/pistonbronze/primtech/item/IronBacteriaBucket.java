package com.pistonbronze.primtech.item;

import com.pistonbronze.primtech.PrimTech;
import net.minecraft.world.level.block.DispenserBlock;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.transfer.fluid.DispenseFluidContainer;

@EventBusSubscriber(modid = PrimTech.MODID)
public class IronBacteriaBucket {
    @SubscribeEvent // on the mod event bus
    private static void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> DispenserBlock.registerBehavior(ModItems.IRON_BACTERIA_BUCKET, DispenseFluidContainer.getInstance()));
    }
}
