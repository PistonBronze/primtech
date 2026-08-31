package com.pistonbronze.primtech.item;

import com.pistonbronze.primtech.PrimTech;
import com.pistonbronze.primtech.fluid.ModFluids;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(PrimTech.MODID);

    public static final DeferredItem<Item> SHARP_FLINT = ITEMS.registerSimpleItem("sharp_flint");
    public static final DeferredItem<AxeItem> FLINT_AXE = ITEMS.registerItem("flint_axe", properties -> new AxeItem(ModToolTiers.FLINT, 3, -3.2f, properties));

    public static final DeferredItem<BucketItem> IRON_BACTERIA_BUCKET = ITEMS.registerItem(
            "iron_bacteria_water_bucket",
            properties -> new BucketItem(ModFluids.IRON_BACTERIA_WATER.get(), properties),
            () -> new Item.Properties().stacksTo(1).craftRemainder(Items.BUCKET)
    );

    public static final DeferredItem<Item> CRACKED_BRICK = ITEMS.registerSimpleItem("cracked_brick");

    public static final DeferredItem<Item> CLAY_SEGMENT = ITEMS.registerSimpleItem("clay_segment");

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
