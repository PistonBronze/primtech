package com.pistonbronze.primtech.block.custom.firedpottery;

import com.mojang.serialization.MapCodec;
import com.pistonbronze.primtech.block.entity.BasinEntity;
import com.pistonbronze.primtech.block.entity.PinchbowlEntity;
import com.pistonbronze.primtech.block.entity.PotEntity;
import com.pistonbronze.primtech.datacomps.ModDataComponents;
import com.pistonbronze.primtech.datacomps.custom.FluidHolder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.SupportType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.redstone.Orientation;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;

public class Basin extends HorizontalDirectionalBlock implements EntityBlock {
    public static final MapCodec<Basin> CODEC = simpleCodec(Basin::new);


    public static final VoxelShape SHAPE = Shapes.join(HorizontalDirectionalBlock.box(0, 0.00, 0, 16, 6.00, 16), Block.column(13.0, 13.0, 1.0, 16.0), BooleanOp.ONLY_FIRST);

    public Basin(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, @Nullable Orientation orientation, boolean movedByPiston) {
        if (!state.canSurvive(level, pos)) {
            BlockEntity blockEntity = state.hasBlockEntity() ? level.getBlockEntity(pos) : null;
            dropResources(state, level, pos, blockEntity);
            level.removeBlock(pos, false);
            Direction[] dirs = Direction.values();
            int dirlen = dirs.length;

            for(int i = 0; i < dirlen; ++i) {
                Direction direction = dirs[i];
                level.updateNeighborsAt(pos.relative(direction), this);
            }
        }
    }

    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockPos belowPos = pos.below();
        return this.canSurviveOn(level, belowPos, level.getBlockState(belowPos));
    }

    protected boolean canSurviveOn(LevelReader level, BlockPos neightborPos, BlockState neighborState) {
        return neighborState.isFaceSturdy(level, neightborPos, Direction.UP, SupportType.RIGID);
    }

    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return CODEC;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack itemStack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (!level.isClientSide()) {
            if (itemStack.has(ModDataComponents.FLUID_CONTENTS) && itemStack.get(ModDataComponents.FLUID_CONTENTS).getAmount() >= 50) {
                var blockEntity = level.getBlockEntity(pos);
                if (blockEntity instanceof BasinEntity basinEntity && !basinEntity.isFull()){
                    itemStack.set(ModDataComponents.FLUID_CONTENTS.get(), new FluidHolder(itemStack.get(ModDataComponents.FLUID_CONTENTS).fluid(), itemStack.get(ModDataComponents.FLUID_CONTENTS).amount() - 50, itemStack.get(ModDataComponents.FLUID_CONTENTS).max()));
                    basinEntity.pourInAmount(50, itemStack.get(ModDataComponents.FLUID_CONTENTS).fluid());
                    return InteractionResult.SUCCESS;
                }
            }
        }
        return InteractionResult.PASS;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new BasinEntity(blockPos, blockState);
    }
}
