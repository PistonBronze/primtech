package com.example.primtech;

import com.example.primtech.block.ModBlocks;
import com.example.primtech.block.entity.WetBrickEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class BlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, PrimTech.MODID);

    public static final Supplier<BlockEntityType<WetBrickEntity>> WET_BRICK_ENTITY = BLOCK_ENTITIES.register("wet_brick_entity", () -> new BlockEntityType<>(WetBrickEntity::new, false, ModBlocks.WET_BRICK_BLOCK.get()));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
