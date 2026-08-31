package com.pistonbronze.primtech.block.entity;

import com.pistonbronze.primtech.block.BlockEntities;
import com.pistonbronze.primtech.recipe.types.BrickKilnRecipe;
import com.pistonbronze.primtech.recipe.types.BrickKilnRecipeInput;
import com.pistonbronze.primtech.recipe.ModRecipes;
import com.pistonbronze.primtech.screen.custom.BrickKilnMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.Containers;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import org.jspecify.annotations.Nullable;

import java.util.Optional;
import java.util.Random;

public class BrickKilnEntity extends BlockEntity implements MenuProvider {
    public final ItemStacksResourceHandler itemHandler = new ItemStacksResourceHandler(10){
        @Override
        protected void onContentsChanged(int slot, ItemStack prevCont){
            setChanged();
            if(!level.isClientSide()){
                level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), 3);
            }
        }
        @Override
        public boolean isValid(int index, ItemResource resource){
            return switch(index){
                case 0 -> resource.is(Items.OAK_LOG) || resource.is(Tags.Items.STRIPPED_LOGS);
                case 1 -> false;
                default -> true;
            };
        }
    };

    private static final int FUEL_INPUT = 0;
    private static final int FUEL_OUTPUT = 1;
    private static final int WARECHAMBER_1 = 2;
    private static final int WARECHAMBER_2 = 3;
    private static final int WARECHAMBER_3 = 4;
    private static final int WARECHAMBER_4 = 5;
    private static final int WARECHAMBER_5 = 6;
    private static final int WARECHAMBER_6 = 7;
    private static final int WARECHAMBER_7 = 8;
    private static final int WARECHAMBER_8 = 9;

    protected final ContainerData data;
    private int fuel_progress = 0;
    private int max_fuel_progress = 60;
    private boolean recipeStarted = false;

    public BrickKilnEntity(BlockPos pos, BlockState state) {
        super(BlockEntities.BRICK_KILN_ENTITY.get(), pos, state);
        data = new ContainerData() {
            @Override
            public int get(int i) {
                return switch(i){
                    case 0 -> BrickKilnEntity.this.fuel_progress;
                    case 1 -> BrickKilnEntity.this.max_fuel_progress;
                    default -> 0;
                };
            }

            @Override
            public void set(int i, int value) {
                switch (i){
                    case 0: BrickKilnEntity.this.fuel_progress = value;
                    case 1: BrickKilnEntity.this.max_fuel_progress = value;
                }
            }

            @Override
            public int getCount() {
                return 2;
            }
        };
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);

        itemHandler.deserialize(input);
        fuel_progress = input.getIntOr("brick_kiln.progress", 0);
        max_fuel_progress = input.getIntOr("brick_kiln.max_progress", 6000);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        itemHandler.serialize(output);
        output.putInt("brick_kiln.progress", fuel_progress);
        output.putInt("brick_kiln.max_progress", max_fuel_progress);
        super.saveAdditional(output);
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.primtech.brick_kiln");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int i, Inventory inventory, Player player) {
        return new BrickKilnMenu(i, inventory, this, this.data);
    }

    public void tick(Level blockLevel, BlockPos blockPos, BlockState blockState) {
        if(gotWood() && !recipeStarted){
            extractWood();
            startRecipe();
        }
        if (recipeStarted){
            increaseProgress();
            setChanged(blockLevel, blockPos, blockState);
            if(hasFinishedBurning()){
                produceAsh();
                fireWares(blockLevel, blockPos);
                resetProgress();

            }
        }
    }

    private void startRecipe() {
        recipeStarted = true;
    }

    private void extractWood() {
        itemHandler.set(FUEL_INPUT, itemHandler.getResource(FUEL_INPUT),itemHandler.getAmountAsInt(FUEL_INPUT) - 5);
    }

    private void produceAsh() {
        itemHandler.set(FUEL_OUTPUT, ItemResource.of(Items.GUNPOWDER), itemHandler.getAmountAsInt(FUEL_OUTPUT) + 5);
    }

    private void fireWares(Level blockLevel, BlockPos blockPos) {
        for(int i = 2; i <= 9; i++){
            Optional<RecipeHolder<BrickKilnRecipe>> recipe = getCurrentRecipe(i);
            if (recipe.isEmpty()){
                continue;
            }
            ItemStackTemplate output = recipe.get().value().output();
            ItemStackTemplate failOutput = recipe.get().value().failureResult();
            if (blockLevel.getRandom().nextInt(101) < recipe.get().value().failureChance()){
                itemHandler.set(i, ItemResource.of(failOutput), 1);
            }
            else{
                itemHandler.set(i, ItemResource.of(output), 1);
            }
            if (blockLevel instanceof ServerLevel) {
                createExperience((ServerLevel) blockLevel, Vec3.atCenterOf(blockPos), 1, recipe.get().value().experience());
            }
        }

    }

    private Optional<RecipeHolder<BrickKilnRecipe>> getCurrentRecipe(int i) {
        RecipeManager repMan = ((ServerLevel)this.level).recipeAccess();
        return repMan.getRecipeFor(ModRecipes.BRICK_KILN_TYPE.get(), new BrickKilnRecipeInput(itemHandler.getResource(i).toStack(itemHandler.getAmountAsInt(i))), level);
    }

    private void resetProgress() {
        fuel_progress = 0;
        max_fuel_progress = 60;
        recipeStarted = false;
    }

    private boolean hasFinishedBurning() {
        return this.fuel_progress >= this.max_fuel_progress;
    }

    private void increaseProgress() {
        fuel_progress++;
    }

    private boolean gotWood() {
        ItemStack output = new ItemStack(Items.GUNPOWDER);
        return ((itemHandler.getResource(FUEL_INPUT).is(ItemTags.LOGS_THAT_BURN))
                && canInsertAsh(output.getCount()) && itemHandler.getAmountAsInt(FUEL_INPUT) >= 5);
    }

    private boolean canInsertAsh(int count) {
        return count + 5 < 64;
    }

    public void drops(){
        SimpleContainer inventory = new SimpleContainer(itemHandler.size());
        for(int i = 0; i < itemHandler.size(); i++){
            inventory.setItem(i, itemHandler.getResource(i).toStack(itemHandler.getAmountAsInt(i)));
        }
        Containers.dropContents(this.level, this.worldPosition, inventory);
    }

    private static void createExperience(ServerLevel level, Vec3 position, int amount, float value) {
        int xpReward = Mth.floor((float)amount * value);
        float xpFraction = Mth.frac((float)amount * value);
        if (xpFraction != 0.0F && level.getRandom().nextFloat() < xpFraction) {
            ++xpReward;
        }

        ExperienceOrb.award(level, position, xpReward);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return this.saveWithoutMetadata(registries);
    }

    // Handle a received update tag here. The default implementation calls #loadWithComponents here,
    // so you do not need to override this method if you don't plan to do anything beyond that.
    @Override
    public void handleUpdateTag(ValueInput input) {
        super.handleUpdateTag(input);
    }


}
