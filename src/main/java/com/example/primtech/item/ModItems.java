package com.example.primtech.item;

import com.example.primtech.PrimTech;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(PrimTech.MODID);

    public static final DeferredItem<Item> SHARP_FLINT = ITEMS.registerSimpleItem("sharp_flint");
    public static final DeferredItem<AxeItem> FLINT_AXE = ITEMS.registerItem("flint_axe", properties -> new AxeItem(ModToolTiers.FLINT, 3, -3.2f, properties));

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
