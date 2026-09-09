package com.pistonbronze.primtech;

import com.pistonbronze.primtech.block.ModBlockEntities;
import com.pistonbronze.primtech.block.entity.FluidContainerEntity;
import com.pistonbronze.primtech.block.entity.renderer.FluidContainerRenderer;
import com.pistonbronze.primtech.client.RenderUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.AddClientReloadListenersEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = PrimTech.MODID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = PrimTech.MODID, value = Dist.CLIENT)
public class PrimTechClient {
    public PrimTechClient(ModContainer container) {
        // Allows NeoForge to create a config screen for this mod's configs.
        // The config screen is accessed by going to the Mods screen > clicking on your mod > clicking on config.
        // Do not forget to add translations for your config options to the en_us.json file.
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    public static void registerBER(EntityRenderersEvent.RegisterRenderers event){
        event.registerBlockEntityRenderer(ModBlockEntities.POT_ENTITY.get(), FluidContainerRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.BASIN_ENTITY.get(), FluidContainerRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.MUG_ENTITY.get(), FluidContainerRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.PINCHBOWL_ENTITY.get(), FluidContainerRenderer::new);
    }

    @SubscribeEvent
    private static void addClientReloadListeners(AddClientReloadListenersEvent event) {
        event.addListener(PrimTech.loc("render_util"), (ResourceManagerReloadListener) _ -> RenderUtil.reload());
    }
}
