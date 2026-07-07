package com.example.primtech.creativemodetab;

import com.example.primtech.PrimTech;
import com.example.primtech.block.ModBlocks;
import com.example.primtech.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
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

                    }).build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}