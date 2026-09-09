
package com.pistonbronze.primtech.datagen;

import com.pistonbronze.primtech.block.ModBlocks;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

import java.util.Set;

public class ModLootTableProvider extends BlockLootSubProvider {
    public ModLootTableProvider(HolderLookup.Provider registries){
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }
    @Override
    protected void generate(){
        add(ModBlocks.WET_BRICK_BLOCK.get(), createSingleItemTable(Items.CLAY_BALL));
        dropSelf(ModBlocks.DRY_BRICK.get());
        this.add(ModBlocks.BRICK_KILN.get(), createSingleItemTable(ModBlocks.DRY_BRICK.get(), ConstantValue.exactly(12.0F)));
        this.add(ModBlocks.WET_PINCHBOWL.get(), createSingleItemTable(Items.CLAY_BALL, ConstantValue.exactly(4.0f)));
        dropSelf(ModBlocks.DRY_PINCHBOWL.get());
        this.add(ModBlocks.WET_MUG.get(), createSingleItemTable(Items.CLAY_BALL, ConstantValue.exactly(8.0f)));
        dropSelf(ModBlocks.DRY_MUG.get());
        this.add(ModBlocks.WET_BASIN.get(), createSingleItemTable(Items.CLAY_BALL, ConstantValue.exactly(18.0f)));
        dropSelf(ModBlocks.DRY_BASIN.get());
        this.add(ModBlocks.WET_POT.get(), createSingleItemTable(Items.CLAY_BALL, ConstantValue.exactly(34.0f)));
        dropSelf(ModBlocks.DRY_POT.get());
        dropSelf(ModBlocks.PINCHBOWL.get());
        dropSelf(ModBlocks.MUG.get());
        dropSelf(ModBlocks.BASIN.get());
        dropSelf(ModBlocks.POT.get());

    }


    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}