package com.pistonbronze.primtech.item.custom;

import com.pistonbronze.primtech.datacomps.ModDataComponents;
import com.pistonbronze.primtech.datacomps.custom.FluidHolder;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import org.jspecify.annotations.Nullable;

public class LeakyFluidContainerBlockItem extends FluidContainerBlockItem {
    public LeakyFluidContainerBlockItem(Block block, Properties properties) {
        super(block, properties);
        this.fluidOffset = 0;
    }

    int fluidOffset = 0;

    @Override
    public void inventoryTick(ItemStack itemStack, ServerLevel level, Entity owner, @Nullable EquipmentSlot slot) {
        this.fluidOffset -= 5;
        super.inventoryTick(itemStack, level, owner, slot);
    }
}
