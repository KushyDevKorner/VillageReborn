package com.kodarivr.villagereborn;

import com.kodarivr.villagereborn.client.screen.ShopScreen;
import com.kodarivr.villagereborn.network.ShopBuyPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.client.gui.screen.ingame.HandledScreens;

public class VillageRebornClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        PayloadTypeRegistry.playC2S().register(ShopBuyPayload.ID, ShopBuyPayload.CODEC);
        HandledScreens.register(ModScreenHandlers.SHOP, ShopScreen::new);
    }
}