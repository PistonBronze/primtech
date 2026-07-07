package com.example.primtech.datagen;

import com.example.primtech.PrimTech;
import com.example.primtech.item.ModItems;
import com.example.primtech.tags.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {
        public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
            super(output, lookupProvider, PrimTech.MODID);
        }

        @Override
        protected void addTags(HolderLookup.Provider registries) {
            this.tag(ModTags.Items.FLINT_REPAIRABLE)
                    .add(ModItems.SHARP_FLINT.getKey());

            tag(ItemTags.AXES).add(ModItems.FLINT_AXE.getKey());

        }
}
