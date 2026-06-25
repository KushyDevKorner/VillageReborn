package com.kodarivr.villagereborn.block.entity;

import com.kodarivr.villagereborn.ModBlockEntities;
import com.kodarivr.villagereborn.ModItems;
import com.kodarivr.villagereborn.screen.ShopScreenHandler;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;

public class ShopBlockEntity extends BlockEntity implements NamedScreenHandlerFactory {

    public record ShopEntry(Item item, int coinPrice) {}

    public static final ShopEntry[] OFFERS = {
        new ShopEntry(ModItems.VALITE_INGOT, 5),
        new ShopEntry(Items.DIAMOND,         12),
        new ShopEntry(Items.EMERALD,          3),
        new ShopEntry(Items.EXPERIENCE_BOTTLE, 2)
    };

    public ShopBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.SHOP_BLOCK_ENTITY, pos, state);
    }

    @Override
    public Text getDisplayName() {
        return Text.translatable("block.villagereborn.shop_block");
    }

    @Override
    public ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) {
        return new ShopScreenHandler(syncId, playerInventory);
    }

    @Override
    protected void readData(ReadView view) {
        super.readData(view);
    }

    @Override
    protected void writeData(WriteView view) {
        super.writeData(view);
    }
}