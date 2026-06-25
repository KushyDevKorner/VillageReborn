package com.kodarivr.villagereborn;

import net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.village.TradeOffer;
import net.minecraft.village.TradedItem;
import net.minecraft.village.VillagerProfession;

import java.util.Optional;

public class ModTrades {

    private static final RegistryKey<VillagerProfession> WEAPONSMITH_KEY =
            RegistryKey.of(RegistryKeys.VILLAGER_PROFESSION, Identifier.of("minecraft", "weaponsmith"));

    private static final RegistryKey<VillagerProfession> TOOLSMITH_KEY =
            RegistryKey.of(RegistryKeys.VILLAGER_PROFESSION, Identifier.of("minecraft", "toolsmith"));

    private static final RegistryKey<VillagerProfession> ARMORER_KEY =
            RegistryKey.of(RegistryKeys.VILLAGER_PROFESSION, Identifier.of("minecraft", "armorer"));

    public static void initialize() {
        // Weaponsmith sells Valite Sword for coins
        TradeOfferHelper.registerVillagerOffers(WEAPONSMITH_KEY, 4, factories ->
                factories.add((entity, random) -> new TradeOffer(
                        new TradedItem(ModItems.VALITE_COIN, 25),
                        Optional.empty(),
                        new ItemStack(ModItems.VALITE_SWORD),
                        5, 20, 0.05f
                )));

        // Toolsmith sells Valite Pickaxe / Axe
        TradeOfferHelper.registerVillagerOffers(TOOLSMITH_KEY, 4, factories -> {
            factories.add((entity, random) -> new TradeOffer(
                    new TradedItem(ModItems.VALITE_COIN, 20),
                    Optional.empty(),
                    new ItemStack(ModItems.VALITE_PICKAXE),
                    5, 20, 0.05f
            ));
            factories.add((entity, random) -> new TradeOffer(
                    new TradedItem(ModItems.VALITE_COIN, 20),
                    Optional.empty(),
                    new ItemStack(ModItems.VALITE_AXE),
                    5, 20, 0.05f
            ));
        });

        // Armorer sells Valite Armor pieces
        TradeOfferHelper.registerVillagerOffers(ARMORER_KEY, 4, factories -> {
            factories.add((entity, random) -> new TradeOffer(
                    new TradedItem(ModItems.VALITE_COIN, 15),
                    Optional.empty(),
                    new ItemStack(ModItems.VALITE_HELMET),
                    3, 25, 0.05f
            ));
            factories.add((entity, random) -> new TradeOffer(
                    new TradedItem(ModItems.VALITE_COIN, 25),
                    Optional.empty(),
                    new ItemStack(ModItems.VALITE_CHESTPLATE),
                    3, 25, 0.05f
            ));
        });

        // General merchants trade valite ingots for coins
        TradeOfferHelper.registerVillagerOffers(WEAPONSMITH_KEY, 2, factories ->
                factories.add((entity, random) -> new TradeOffer(
                        new TradedItem(ModItems.VALITE_INGOT, 3),
                        Optional.empty(),
                        new ItemStack(ModItems.VALITE_COIN, 10),
                        16, 5, 0.05f
                )));
    }
}