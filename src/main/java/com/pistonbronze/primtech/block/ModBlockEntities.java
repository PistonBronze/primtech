package com.pistonbronze.primtech.block;

import com.pistonbronze.primtech.PrimTech;
import com.pistonbronze.primtech.block.entity.*;
import com.pistonbronze.primtech.block.entity.DryableBlocks.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, PrimTech.MODID);

    public static final Supplier<BlockEntityType<WetBrickEntity>> WET_BRICK_ENTITY = BLOCK_ENTITIES.register("wet_brick_entity", () -> new BlockEntityType<>(WetBrickEntity::new, false, ModBlocks.WET_BRICK_BLOCK.get()));

    public static final Supplier<BlockEntityType<BrickKilnEntity>> BRICK_KILN_ENTITY = BLOCK_ENTITIES.register("brick_kiln_entity", () -> new BlockEntityType<>(BrickKilnEntity::new, false, ModBlocks.BRICK_KILN.get()));

    public static final Supplier<BlockEntityType<WetPinchbowlEntity>> WET_PINCHBOWL_ENTITY = BLOCK_ENTITIES.register("wet_pinchbowl_entity", () -> new BlockEntityType<>(WetPinchbowlEntity::new, false, ModBlocks.WET_PINCHBOWL.get()));

    public static final Supplier<BlockEntityType<WetMugEntity>> WET_MUG_ENTITY = BLOCK_ENTITIES.register("wet_mug_entity", () -> new BlockEntityType<>(WetMugEntity::new, false, ModBlocks.WET_MUG.get()));

    public static final Supplier<BlockEntityType<WetBasinEntity>> WET_BASIN_ENTITY = BLOCK_ENTITIES.register("wet_basin_entity", () -> new BlockEntityType<>(WetBasinEntity::new, false, ModBlocks.WET_BASIN.get()));

    public static final Supplier<BlockEntityType<WetPotEntity>> WET_POT_ENTITY = BLOCK_ENTITIES.register("wet_pot_entity", () -> new BlockEntityType<>(WetPotEntity::new, false, ModBlocks.WET_POT.get()));

    public static final Supplier<BlockEntityType<FluidContainerEntity>> POT_ENTITY = BLOCK_ENTITIES.register("pot_entity", () -> new BlockEntityType<>(PotEntity::new, false, ModBlocks.POT.get()));

    public static final Supplier<BlockEntityType<FluidContainerEntity>> BASIN_ENTITY = BLOCK_ENTITIES.register("basin_entity", () -> new BlockEntityType<>(BasinEntity::new, false, ModBlocks.BASIN.get()));

    public static final Supplier<BlockEntityType<FluidContainerEntity>> MUG_ENTITY = BLOCK_ENTITIES.register("mug_entity", () -> new BlockEntityType<>(MugEntity::new, false, ModBlocks.MUG.get()));

    public static final Supplier<BlockEntityType<FluidContainerEntity>> PINCHBOWL_ENTITY = BLOCK_ENTITIES.register("pinchbowl_entity", () -> new BlockEntityType<>(PinchbowlEntity::new, false, ModBlocks.PINCHBOWL.get()));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
