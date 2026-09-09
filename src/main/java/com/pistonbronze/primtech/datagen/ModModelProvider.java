package com.pistonbronze.primtech.datagen;

import com.pistonbronze.primtech.PrimTech;
import com.pistonbronze.primtech.block.ModBlocks;
import com.pistonbronze.primtech.fluid.ModFluids;
import com.pistonbronze.primtech.item.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.client.model.item.DynamicFluidContainerModel;

import java.util.Optional;

public class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output, PrimTech.MODID);
    }
/*
    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels){
        itemModels.generateFlatItem(ModItems.SHARP_FLINT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLINT_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.itemModelOutput.accept(ModItems.IRON_BACTERIA_BUCKET.get(), new DynamicFluidContainerModel.Unbaked(
                new DynamicFluidContainerModel.Textures(
                        Optional.of(new Material(Identifier.withDefaultNamespace("item/bucket"))),
                        Optional.of(new Material(Identifier.withDefaultNamespace("item/bucket"))),
                        Optional.of(new Material(Identifier.fromNamespaceAndPath("neoforge", "item/mask/bucket_fluid"))),
                        Optional.empty()
                ),
                ModFluids.IRON_BACTERIA_WATER.get(),
                false,
                true,
                false));
        itemModels.generateFlatItem(ModItems.CRACKED_BRICK.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.CLAY_SEGMENT.get(), ModelTemplates.FLAT_HANDHELD_ITEM);

        blockModels.createNonTemplateModelBlock(ModBlocks.WET_BRICK_BLOCK.get());
        blockModels.createNonTemplateModelBlock(ModBlocks.DRY_BRICK.get());
        blockModels.createNonTemplateModelBlock(ModBlocks.BRICK_KILN.get());
        blockModels.createNonTemplateModelBlock(ModBlocks.IRON_BACTERIA_WATER.get());
    }*/
}
