package com.pistonbronze.primtech;

import com.pistonbronze.primtech.block.ModBlocks;
import com.pistonbronze.primtech.block.ModBlockEntities;
import com.pistonbronze.primtech.creativemodetab.ModCreativeModTab;
import com.pistonbronze.primtech.datacomps.ModDataComponents;
import com.pistonbronze.primtech.fluid.ModFluidTypes;
import com.pistonbronze.primtech.fluid.ModFluids;
import com.pistonbronze.primtech.item.ModItems;
import com.pistonbronze.primtech.recipe.ModRecipes;
import com.pistonbronze.primtech.screen.ModMenuTypes;
import com.pistonbronze.primtech.screen.custom.BrickKilnScreen;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(PrimTech.MODID)
public class PrimTech {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "primtech";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    public PrimTech(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        ModCreativeModTab.register(modEventBus);

        ModFluids.register(modEventBus);

        ModFluidTypes.register(modEventBus);

        ModItems.register(modEventBus);

        ModBlocks.register(modEventBus);

        ModBlockEntities.register(modEventBus);

        ModMenuTypes.register(modEventBus);

        ModRecipes.register(modEventBus);

        ModDataComponents.register(modEventBus);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (PrimTech) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);
        modEventBus.addListener(this::registerScreens);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {

    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }

    public void registerScreens(RegisterMenuScreensEvent event){
        event.register(ModMenuTypes.BRICK_KILN_MENU.get(), BrickKilnScreen::new);
    }

    public static Identifier prefix(String str) {
        return Identifier.fromNamespaceAndPath(MODID, str);
    }

    public static Identifier loc(String menuProperty) {
        return Identifier.fromNamespaceAndPath(MODID, menuProperty);
    }
}
