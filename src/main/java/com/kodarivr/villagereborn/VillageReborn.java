package com.kodarivr.villagereborn;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class VillageReborn implements ModInitializer {

    public static final String MOD_ID = "villagereborn";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModItems.initialize();
        ModBlocks.initialize();
        ModBlockEntities.initialize();
        ModScreenHandlers.initialize();
        ModItemGroups.initialize();
        ModWorldGen.initialize();
        ModNetworking.initialize();
        ModGameplay.initialize();
        ModTrades.initialize();
    }
}