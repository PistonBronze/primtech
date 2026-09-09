package com.pistonbronze.primtech.datagen;

import com.pistonbronze.primtech.block.ModBlocks;
import com.pistonbronze.primtech.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {

    public ModRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    public static class Runner extends RecipeProvider.Runner {
        public Runner(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registries) {
            super(packOutput, registries);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
            return new ModRecipeProvider(registries, output);
        }

        @Override
        public String getName() {
            return "TutorialMod Recipes";
        }
    }

    @Override
    protected void buildRecipes() {
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WET_BRICK_BLOCK.get(), 1)
                .requires(Items.CLAY_BALL)
                .unlockedBy(getHasName(Items.CLAY_BALL), has(Items.CLAY_BALL))
                .group("claywork")
                .save(output);
        shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.CLAY_SEGMENT.get(), 1)
                .pattern("CC")
                .define('C', Items.CLAY_BALL)
                .unlockedBy(getHasName(Items.CLAY_BALL), has(Items.CLAY_BALL))
                .save(output);
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WET_PINCHBOWL.get(), 1)
                .pattern("CC")
                .pattern("CC")
                .define('C', Items.CLAY_BALL)
                .unlockedBy(getHasName(Items.CLAY_BALL), has(Items.CLAY_BALL))
                .save(output);
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WET_MUG.get(), 1)
                .pattern("CC")
                .pattern("CC")
                .define('C', ModItems.CLAY_SEGMENT)
                .unlockedBy(getHasName(Items.CLAY_BALL), has(Items.CLAY_BALL))
                .save(output);
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WET_BASIN.get(), 1)
                .pattern("MCM")
                .define('M', ModBlocks.WET_MUG)
                .define('C', ModItems.CLAY_SEGMENT)
                .unlockedBy(getHasName(Items.CLAY_BALL), has(Items.CLAY_BALL))
                .save(output);
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WET_POT.get(), 1)
                .pattern("B")
                .pattern("B")
                .define('B', ModBlocks.WET_BASIN)
                .unlockedBy(getHasName(Items.CLAY_BALL), has(Items.CLAY_BALL))
                .save(output);
    }
}
