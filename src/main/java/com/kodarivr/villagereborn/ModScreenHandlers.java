package com.kodarivr.villagereborn;

import com.kodarivr.villagereborn.screen.ShopScreenHandler;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;

public class ModScreenHandlers {

    public static final ScreenHandlerType<ShopScreenHandler> SHOP = Registry.register(
            Registries.SCREEN_HANDLER,
            Identifier.of(VillageReborn.MOD_ID, "shop"),
            new ScreenHandlerType<>(ShopScreenHandler::new, FeatureFlags.VANILLA_FEATURES)
    );

    public static void initialize() {}
}