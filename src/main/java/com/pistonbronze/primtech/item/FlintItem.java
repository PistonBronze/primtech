package com.pistonbronze.primtech.item;

import com.pistonbronze.primtech.PrimTech;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@EventBusSubscriber(modid = PrimTech.MODID)
public class FlintItem extends Item {

    public FlintItem(Properties properties) {super(properties);}

    @SubscribeEvent
    public static void onLeftClickBlock(PlayerInteractEvent.LeftClickBlock event) {
        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        ItemStack heldItem = event.getItemStack();

        if (!level.isClientSide() && heldItem.getItem() == Items.FLINT.asItem() && level.getBlockState(pos).is(Tags.Blocks.STONES)) {
            if(level.getRandom().nextInt(4) > 2) {
                Player player = event.getEntity();
                ItemStack craftedItem = new ItemStack(ModItems.SHARP_FLINT.get());
                ItemEntity itemEntity = new ItemEntity(level, pos.getX(), pos.getY() + 1.1, pos.getZ(), craftedItem);
                level.addFreshEntity(itemEntity);

                if (!player.getAbilities().instabuild) {
                    heldItem.shrink(1);
                }

                level.playSound(null, pos, SoundEvents.STONE_BREAK, SoundSource.BLOCKS, 1.0F, 1.0F);
                player.swing(event.getHand());
            }
        }
    }
}
