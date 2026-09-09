package com.pistonbronze.primtech.datacomps.custom;

import com.google.common.hash.HashCode;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.pistonbronze.primtech.recipe.types.AirDryingRecipe;
import io.netty.buffer.ByteBuf;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import org.intellij.lang.annotations.Identifier;

import java.util.function.Consumer;

public record FluidHolder(FluidResource fluid, int amount, int max) implements TooltipProvider {
    public static final Codec<FluidHolder> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    FluidResource.CODEC.fieldOf("fluid").forGetter(FluidHolder::fluid),
                    Codec.INT.fieldOf("amount").forGetter(FluidHolder::amount),
                    Codec.INT.fieldOf("max").forGetter(FluidHolder::max)
            ).apply(instance, FluidHolder::new)
    );
    public static final StreamCodec<RegistryFriendlyByteBuf, FluidHolder> STREAM_CODEC = StreamCodec.composite(
            FluidResource.STREAM_CODEC, FluidHolder::fluid,
            ByteBufCodecs.INT, FluidHolder::amount,
            ByteBufCodecs.INT, FluidHolder::max,
            FluidHolder::new
    );

    public FluidResource getFluid(){
        return this.fluid;
    }
    public int getAmount(){
        return this.amount;
    }

    @Override
    public void addToTooltip(Item.TooltipContext tooltipContext, Consumer<Component> consumer, TooltipFlag tooltipFlag, DataComponentGetter dataComponentGetter) {
        consumer.accept(Component.literal(String.valueOf(this.amount)).append("/").append(String.valueOf(this.max)).withStyle(ChatFormatting.GRAY));
        consumer.accept(Component.translatable(this.getFluid().getFluidType().getDescriptionId()).withStyle(ChatFormatting.GRAY));
    }
}