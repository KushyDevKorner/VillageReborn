package com.kodarivr.villagereborn.block;

import com.kodarivr.villagereborn.block.entity.ShopBlockEntity;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockEntityProvider;
import net.minecraft.block.BlockState;
import net.minecraft.block.MapCodecs;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class ShopBlock extends Block implements BlockEntityProvider {

    public static final com.mojang.serialization.MapCodec<ShopBlock> CODEC = MapCodecs.createCodec(ShopBlock::new);

    public ShopBlock(AbstractBlock.Settings settings) {
        super(settings);
    }

    @Override
    public com.mojang.serialization.MapCodec<ShopBlock> getCodec() {
        return CODEC;
    }

    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new ShopBlockEntity(pos, state);
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos,
                                  PlayerEntity player, BlockHitResult hit) {
        if (world.isClient) return ActionResult.SUCCESS;
        if (world.getBlockEntity(pos) instanceof ShopBlockEntity shop) {
            player.openHandledScreen(shop);
        }
        return ActionResult.SUCCESS;
    }
}