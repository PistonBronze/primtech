package com.pistonbronze.primtech.recipe;

import com.pistonbronze.primtech.PrimTech;
import com.pistonbronze.primtech.recipe.types.AirDryingRecipe;
import com.pistonbronze.primtech.recipe.types.BrickKilnRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, PrimTech.MODID);
    public static final DeferredRegister<RecipeType<?>> TYPES =
            DeferredRegister.create(Registries.RECIPE_TYPE, PrimTech.MODID);


    public static final DeferredHolder<RecipeType<?>, RecipeType<BrickKilnRecipe>> BRICK_KILN_TYPE = TYPES.register("brick_kiln", () -> RecipeType.simple(PrimTech.prefix("brick_kiln")));
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<BrickKilnRecipe>> BRICK_KILN_SERIALIZER = SERIALIZERS.register("brick_kiln", () -> new RecipeSerializer<BrickKilnRecipe>(BrickKilnRecipe.MAP_CODEC, BrickKilnRecipe.STREAM_CODEC));

    public static final DeferredHolder<RecipeType<?>, RecipeType<AirDryingRecipe>> AIR_DRYING_TYPE = TYPES.register("air_drying", () -> RecipeType.simple(PrimTech.prefix("air_drying")));
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<AirDryingRecipe>> AIR_DRYING_SERIALIZER = SERIALIZERS.register("air_drying", () -> new RecipeSerializer<AirDryingRecipe>(AirDryingRecipe.MAP_CODEC, AirDryingRecipe.STREAM_CODEC));


    public static void register(IEventBus eventBus) {
        SERIALIZERS.register(eventBus);
        TYPES.register(eventBus);
    }
}
