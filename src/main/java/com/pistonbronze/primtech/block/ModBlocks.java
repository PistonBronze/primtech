package com.pistonbronze.primtech.block;

import com.pistonbronze.primtech.PrimTech;
import com.pistonbronze.primtech.block.custom.*;
import com.pistonbronze.primtech.block.custom.drypottery.*;
import com.pistonbronze.primtech.block.custom.firedpottery.Basin;
import com.pistonbronze.primtech.block.custom.firedpottery.Mug;
import com.pistonbronze.primtech.block.custom.firedpottery.Pinchbowl;
import com.pistonbronze.primtech.block.custom.firedpottery.Pot;
import com.pistonbronze.primtech.block.custom.wetpottery.*;
import com.pistonbronze.primtech.datacomps.ModDataComponents;
import com.pistonbronze.primtech.datacomps.custom.FluidHolder;
import com.pistonbronze.primtech.fluid.ModFluids;
import com.pistonbronze.primtech.item.ModItems;
import com.pistonbronze.primtech.item.custom.FluidContainerBlockItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.transfer.fluid.FluidResource;

import java.util.function.Function;
import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(PrimTech.MODID);

    public static final DeferredBlock<Block> WET_BRICK_BLOCK = registerBlock("wet_brick", WetBrickBlockClass::new, () -> BlockBehaviour.Properties.of().strength(0.01f, 0.0f), 0);

    public static final DeferredBlock<Block> DRY_BRICK = registerBlock("dry_brick", DryBrick::new, () -> BlockBehaviour.Properties.of().strength(0.01f, 0.0f), 0);

    public static final DeferredBlock<Block> BRICK_KILN = registerBlock("brick_kiln", BrickKiln::new, () -> BlockBehaviour.Properties.of().strength(0.1f, 0.1f), 0);

    public static final DeferredBlock<Block> WET_PINCHBOWL = registerBlock("wet_pinchbowl", WetPinchbowl::new, () -> BlockBehaviour.Properties.of().strength(0.01f, 0.0f), 0);

    public static final DeferredBlock<Block> DRY_PINCHBOWL = registerBlock("dry_pinchbowl", DryPinchbowl::new, () -> BlockBehaviour.Properties.of().strength(0.01f, 0.0f), 100);

    public static final DeferredBlock<Block> WET_MUG = registerBlock("wet_mug", WetMug::new, () -> BlockBehaviour.Properties.of().strength(0.01f, 0.0f), 0);

    public static final DeferredBlock<Block> DRY_MUG = registerBlock("dry_mug", DryMug::new, () -> BlockBehaviour.Properties.of().strength(0.01f, 0.0f), 250);

    public static final DeferredBlock<Block> WET_BASIN = registerBlock("wet_basin", WetBasin::new, () -> BlockBehaviour.Properties.of().strength(0.01f, 0.0f), 0);

    public static final DeferredBlock<Block> DRY_BASIN = registerBlock("dry_basin", DryBasin::new, () -> BlockBehaviour.Properties.of().strength(0.01f, 0.0f), 500);

    public static final DeferredBlock<Block> WET_POT = registerBlock("wet_pot", WetPot::new, () -> BlockBehaviour.Properties.of().strength(0.01f, 0.0f), 0);

    public static final DeferredBlock<Block> DRY_POT = registerBlock("dry_pot", DryPot::new, () -> BlockBehaviour.Properties.of().strength(0.01f, 0.0f), 1000);

    public static final DeferredBlock<Block> PINCHBOWL = registerBlock("pinchbowl", Pinchbowl::new, () -> BlockBehaviour.Properties.of().strength(0.01f, 0.0f), 100);

    public static final DeferredBlock<Block> MUG = registerBlock("mug", Mug::new, () -> BlockBehaviour.Properties.of().strength(0.01f, 0.0f), 250);

    public static final DeferredBlock<Block> BASIN = registerBlock("basin", Basin::new, () -> BlockBehaviour.Properties.of().strength(0.01f, 0.0f), 500);

    public static final DeferredBlock<Block> POT = registerBlock("pot", Pot::new, () -> BlockBehaviour.Properties.of().strength(0.01f, 0.0f), 1000);


    public static final DeferredBlock<LiquidBlock> IRON_BACTERIA_WATER = registerBlock("iron_bacteria_water", properties -> new LiquidBlock(ModFluids.IRON_BACTERIA_WATER.get(), properties), () -> BlockBehaviour.Properties.of()
            .liquid()
            .noLootTable()
            .noCollision()
            .replaceable()
            .pushReaction(PushReaction.DESTROY)
            .sound(SoundType.EMPTY)
            .strength(100)
    , 0);

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block, int fluidCapacity) {
        if (fluidCapacity > 0){
            ModItems.ITEMS.registerItem(name, properties -> new FluidContainerBlockItem(block.get(), properties.useBlockDescriptionPrefix().component(ModDataComponents.FLUID_CONTENTS, new FluidHolder(FluidResource.EMPTY, 0, fluidCapacity))));
        }
        else{
            ModItems.ITEMS.registerItem(name, properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()));
        }
    }

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function, Supplier<BlockBehaviour.Properties> properties, int fluidCapacity) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function, properties);
        registerBlockItem(name, toReturn, fluidCapacity);
        return toReturn;
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}