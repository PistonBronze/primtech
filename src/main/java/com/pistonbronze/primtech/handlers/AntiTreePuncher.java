package com.pistonbronze.primtech.handlers;

import com.pistonbronze.primtech.PrimTech;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;

@EventBusSubscriber(modid = PrimTech.MODID)
public class AntiTreePuncher {
    @SubscribeEvent
    public static void onBlockBreak(BreakBlockEvent event) {
        if (event.getState().is(BlockTags.LOGS)) {

            ItemStack heldItem = event.getPlayer().getMainHandItem();
            if (!(heldItem.getItem() instanceof AxeItem)) {

                if (event.getLevel() instanceof net.minecraft.world.level.Level level) {
                    event.setCanceled(true);
                    level.destroyBlock(event.getPos(), false);
                }
            }
        }
    }
}
