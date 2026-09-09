package com.pistonbronze.primtech.creativemodetab;

import com.pistonbronze.primtech.PrimTech;
import com.pistonbronze.primtech.block.ModBlocks;
import com.pistonbronze.primtech.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModTab {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, PrimTech.MODID);

    public static final Supplier<CreativeModeTab> PRIMTECH_ITEMS_TAB = CREATIVE_MODE_TABS.register("primtech_items_tabs",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.FLINT_AXE.get()))
                    .title(Component.translatable("creativetab.primtech.items"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.SHARP_FLINT);
                        output.accept(ModItems.FLINT_AXE);
                        output.accept(ModBlocks.WET_BRICK_BLOCK);
                        output.accept(ModBlocks.DRY_BRICK);
                        output.accept(ModBlocks.BRICK_KILN);
                        output.accept(ModItems.CRACKED_BRICK);
                        output.accept(ModBlocks.WET_PINCHBOWL);
                        output.accept(ModBlocks.WET_MUG);
                        output.accept(ModBlocks.WET_BASIN);
                        output.accept(ModBlocks.WET_POT);
                        output.accept(ModBlocks.POT);
                        output.accept(ModBlocks.BASIN);
                        output.accept(ModBlocks.MUG);
                        output.accept(ModBlocks.PINCHBOWL);

                    }).build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}