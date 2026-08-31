package com.pistonbronze.primtech.recipe.types;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.pistonbronze.primtech.recipe.ModRecipes;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.level.Level;

import java.util.List;

public class AirDryingRecipe implements Recipe<AirDryingRecipeInput> {
    private final CommonInfo commonInfo;
    private final CraftingRecipe.CraftingBookInfo bookInfo;
    private final Ingredient inputItem;
    private final ItemStackTemplate result;
    private final Long maxticks;
    private PlacementInfo placementInfo;

    public AirDryingRecipe(CommonInfo commonInfo, CraftingRecipe.CraftingBookInfo bookInfo, Ingredient inputItem, ItemStackTemplate result, Long maxticks) {
        this.commonInfo = commonInfo;
        this.bookInfo = bookInfo;
        this.inputItem = inputItem;
        this.result = result;
        this.maxticks = maxticks;
    }

    public static final MapCodec<AirDryingRecipe> MAP_CODEC = RecordCodecBuilder.mapCodec((i) -> {
        return i.group(CommonInfo.MAP_CODEC.forGetter((o) -> {
            return o.commonInfo;
        }), CraftingRecipe.CraftingBookInfo.MAP_CODEC.forGetter((o) -> {
            return o.bookInfo;
        }), Ingredient.CODEC.fieldOf("input").forGetter((o) -> {
            return o.inputItem;
        }), ItemStackTemplate.CODEC.fieldOf("result").forGetter((o) -> {
            return o.result;
        }), Codec.LONG.optionalFieldOf("maxticks", 0L).forGetter((o) ->{
            return o.maxticks;
        })).apply(i, AirDryingRecipe::new);
    });

    public static final StreamCodec<RegistryFriendlyByteBuf, AirDryingRecipe> STREAM_CODEC = StreamCodec.<RegistryFriendlyByteBuf, AirDryingRecipe, CommonInfo, CraftingRecipe.CraftingBookInfo, Ingredient, ItemStackTemplate, Long>composite(CommonInfo.STREAM_CODEC, (o) -> {
        return o.commonInfo;
    }, CraftingRecipe.CraftingBookInfo.STREAM_CODEC, (o) -> {
        return o.bookInfo;
    }, Ingredient.CONTENTS_STREAM_CODEC, (o) -> {
        return o.inputItem;
    }, ItemStackTemplate.STREAM_CODEC, (o) -> {
        return o.result;
    }, ByteBufCodecs.LONG, (o) -> {
        return o.maxticks;
    }, AirDryingRecipe::new);

    public static final RecipeSerializer<AirDryingRecipe> SERIALIZER = new RecipeSerializer(MAP_CODEC, STREAM_CODEC);

    public ItemStackTemplate output() {
        return this.result;
    }

    public Long maxticks() {
        return this.maxticks;
    }

    @Override
    public boolean matches(AirDryingRecipeInput brickKilnRecipeInput, Level level) {
        if (level.isClientSide()) {
            return false;
        }

        return inputItem.test(brickKilnRecipeInput.getItem(0));
    }

    @Override
    public ItemStack assemble(AirDryingRecipeInput brickKilnRecipeInput) {
        return this.result.create().copy();
    }

    @Override
    public boolean isSpecial() {
        return false;
    }

    @Override
    public boolean showNotification() {
        return false;
    }

    @Override
    public String group() {
        return "";
    }

    @Override
    public RecipeSerializer<? extends Recipe<AirDryingRecipeInput>> getSerializer() {
        return ModRecipes.AIR_DRYING_SERIALIZER.get();
    }

    @Override
    public RecipeType<? extends Recipe<AirDryingRecipeInput>> getType() {
        return ModRecipes.AIR_DRYING_TYPE.get();
    }

    @Override
    public final PlacementInfo placementInfo() {
        if (this.placementInfo == null) {
            this.placementInfo = this.createPlacementInfo();
        }

        return this.placementInfo;
    }

    @Override
    public List<RecipeDisplay> display() {
        return Recipe.super.display();
    }

    @Override
    public RecipeBookCategory recipeBookCategory() {
        return null;
    }

    protected PlacementInfo createPlacementInfo() {
        return PlacementInfo.create(this.inputItem);
    }
}

