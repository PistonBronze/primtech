package com.example.primtech.datagen;

import com.example.primtech.PrimTech;
import com.example.primtech.block.ModBlocks;
import com.example.primtech.item.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.renderer.block.model.BlockModel;
import net.minecraft.data.PackOutput;

public class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output, PrimTech.MODID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels){
        itemModels.generateFlatItem(ModItems.SHARP_FLINT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.FLINT_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);

        blockModels.createNonTemplateModelBlock(ModBlocks.WET_BRICK_BLOCK.get());
        blockModels.createNonTemplateModelBlock(ModBlocks.DRY_BRICK.get());
    }
}
