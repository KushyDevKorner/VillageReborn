package com.kodarivr.villagereborn;

import com.kodarivr.villagereborn.block.entity.ShopBlockEntity;
import com.kodarivr.villagereborn.network.ShopBuyPayload;
import com.kodarivr.villagereborn.screen.ShopScreenHandler;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;

public class ModNetworking {

    public static void initialize() {
        PayloadTypeRegistry.playC2S().register(ShopBuyPayload.ID, ShopBuyPayload.CODEC);

        ServerPlayNetworking.registerGlobalReceiver(ShopBuyPayload.ID, (payload, context) ->
                context.server().execute(() -> {
                    ServerPlayerEntity player = context.player();

                    if (!(player.currentScreenHandler instanceof ShopScreenHandler)) return;

                    int index = payload.itemIndex();
                    if (index < 0 || index >= ShopBlockEntity.OFFERS.length) return;

                    ShopBlockEntity.ShopEntry offer = ShopBlockEntity.OFFERS[index];
                    int price = offer.coinPrice();

                    if (!deductCoins(player, price)) {
                        player.sendMessage(
                                Text.translatable("villagereborn.shop.not_enough_coins", price), true);
                        return;
                    }

                    Item soldItem = offer.item();
                    player.giveItemStack(new ItemStack(soldItem, 1));
                    player.getServerWorld().playSound(null,
                            player.getBlockPos(),
                            SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP,
                            SoundCategory.PLAYERS, 1.0f, 1.2f);
                    player.sendMessage(
                            Text.translatable("villagereborn.shop.purchased",
                                    new ItemStack(soldItem).getName(), price), true);
                }));
    }

    private static boolean deductCoins(ServerPlayerEntity player, int amount) {
        int remaining = amount;
        var inventory = player.getInventory();
        for (int i = 0; i < inventory.size() && remaining > 0; i++) {
            ItemStack stack = inventory.getStack(i);
            if (!stack.isEmpty() && stack.getItem() == ModItems.VALITE_COIN) {
                int take = Math.min(stack.getCount(), remaining);
                stack.decrement(take);
                remaining -= take;
                if (stack.isEmpty()) inventory.setStack(i, ItemStack.EMPTY);
            }
        }
        return remaining == 0;
    }
}