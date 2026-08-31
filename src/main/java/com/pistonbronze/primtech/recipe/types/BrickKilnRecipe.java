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

public class BrickKilnRecipe implements Recipe<BrickKilnRecipeInput> {
    private final CommonInfo commonInfo;
    private final CraftingRecipe.CraftingBookInfo bookInfo;
    private final Ingredient inputItem;
    private final ItemStackTemplate result;
    private final Float experience;
    private final int failureChance;
    private final ItemStackTemplate failureResult;
    private PlacementInfo placementInfo;

    public BrickKilnRecipe(CommonInfo commonInfo, CraftingRecipe.CraftingBookInfo bookInfo, Ingredient inputItem, ItemStackTemplate result, Float experience, int failureChance, ItemStackTemplate failureResult) {
        this.commonInfo = commonInfo;
        this.bookInfo = bookInfo;
        this.inputItem = inputItem;
        this.result = result;
        this.experience = experience;
        this.failureChance = failureChance;
        this.failureResult = failureResult;
    }

    public static final MapCodec<BrickKilnRecipe> MAP_CODEC = RecordCodecBuilder.mapCodec((i) -> {
        return i.group(CommonInfo.MAP_CODEC.forGetter((o) -> {
            return o.commonInfo;
        }), CraftingRecipe.CraftingBookInfo.MAP_CODEC.forGetter((o) -> {
            return o.bookInfo;
        }), Ingredient.CODEC.fieldOf("input").forGetter((o) -> {
            return o.inputItem;
        }), ItemStackTemplate.CODEC.fieldOf("result").forGetter((o) -> {
            return o.result;
        }), Codec.FLOAT.optionalFieldOf("experience", 0.0f).forGetter((o) ->{
            return o.experience;
        }), Codec.INT.optionalFieldOf("failure_chance", 0).forGetter((o) ->{
            return o.failureChance;
        }), ItemStackTemplate.CODEC.fieldOf("failure_result").forGetter((o) ->{
            return o.failureResult;
        })).apply(i, BrickKilnRecipe::new);
    });

    public static final StreamCodec<RegistryFriendlyByteBuf, BrickKilnRecipe> STREAM_CODEC = StreamCodec.<RegistryFriendlyByteBuf, BrickKilnRecipe, CommonInfo, CraftingRecipe.CraftingBookInfo, Ingredient, ItemStackTemplate, Float, Integer, ItemStackTemplate>composite(CommonInfo.STREAM_CODEC, (o) -> {
        return o.commonInfo;
    }, CraftingRecipe.CraftingBookInfo.STREAM_CODEC, (o) -> {
        return o.bookInfo;
    }, Ingredient.CONTENTS_STREAM_CODEC, (o) -> {
        return o.inputItem;
    }, ItemStackTemplate.STREAM_CODEC, (o) -> {
        return o.result;
    }, ByteBufCodecs.FLOAT, (o) -> {
        return o.experience;
    }, ByteBufCodecs.INT, (o) -> {
        return o.failureChance;
    }, ItemStackTemplate.STREAM_CODEC, (o) -> {
        return o.failureResult;
    }, BrickKilnRecipe::new);

    public static final RecipeSerializer<BrickKilnRecipe> SERIALIZER = new RecipeSerializer(MAP_CODEC, STREAM_CODEC);


    public ItemStackTemplate output() {
        return this.result;
    }

    public Ingredient input() {
        return this.inputItem;
    }

    public Float experience() {
        return this.experience;
    }

    public int failureChance(){return this.failureChance;}

    public ItemStackTemplate failureResult(){return this.failureResult;}


    protected Recipe.CommonInfo commonInfo() {
        return this.commonInfo;
    }

    private CraftingRecipe.CraftingBookInfo bookInfo(){
        return this.bookInfo;
    }

    @Override
    public boolean matches(BrickKilnRecipeInput brickKilnRecipeInput, Level level) {
        if (level.isClientSide()) {
            return false;
        }

        return inputItem.test(brickKilnRecipeInput.getItem(0));
    }

    @Override
    public ItemStack assemble(BrickKilnRecipeInput brickKilnRecipeInput) {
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
    public RecipeSerializer<? extends Recipe<BrickKilnRecipeInput>> getSerializer() {
        return ModRecipes.BRICK_KILN_SERIALIZER.get();
    }

    @Override
    public RecipeType<? extends Recipe<BrickKilnRecipeInput>> getType() {
        return ModRecipes.BRICK_KILN_TYPE.get();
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

