package com.pistonbronze.primtech.item.custom;

import com.pistonbronze.primtech.datacomps.ModDataComponents;
import com.pistonbronze.primtech.datacomps.custom.FluidHolder;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.neoforge.transfer.fluid.FluidResource;

public class FluidContainerBlockItem extends BlockItem {
    public FluidContainerBlockItem(Block block, Properties properties) {
        super(block, properties);
        this.fluidOffset = 50;
    }

    int fluidOffset = 0;



    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        BlockHitResult hitResult = getPlayerPOVHitResult(level, player, ClipContext.Fluid.ANY);
        ItemStack stack = player.getItemInHand(hand);
        if (hand == InteractionHand.OFF_HAND) {
            return InteractionResult.PASS;
        }
        if (hitResult.getType() == HitResult.Type.MISS) {
            return InteractionResult.PASS;
        } else {
            if (hitResult.getType() == HitResult.Type.BLOCK) {
                BlockPos pos = hitResult.getBlockPos();
                if (!level.mayInteract(player, pos)) {
                    return InteractionResult.PASS;
                }

                if (!level.getFluidState(pos).isEmpty()) {
                    level.playSound(player, player.getX(), player.getY(), player.getZ(), SoundEvents.BOTTLE_FILL, SoundSource.NEUTRAL, 1.0F, 1.0F);
                    level.gameEvent(player, GameEvent.FLUID_PICKUP, pos);
                    if (!level.isClientSide()) {
                        int newValue = stack.get(ModDataComponents.FLUID_CONTENTS).getAmount();
                        if (stack.get(ModDataComponents.FLUID_CONTENTS).amount() < stack.get(ModDataComponents.FLUID_CONTENTS).max()){
                            stack.set(ModDataComponents.FLUID_CONTENTS, new FluidHolder(FluidResource.of(level.getFluidState(pos).getType()), newValue + this.fluidOffset, stack.get(ModDataComponents.FLUID_CONTENTS).max()));
                        }

                    }
                    return InteractionResult.SUCCESS;
                }
            }
        }
            return super.use(level, player, hand);
    }
}
