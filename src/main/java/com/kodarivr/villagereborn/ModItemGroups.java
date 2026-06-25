package com.kodarivr.villagereborn;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {

    public static final RegistryKey<ItemGroup> VILLAGEREBORN_GROUP_KEY = RegistryKey.of(
            RegistryKeys.ITEM_GROUP, Identifier.of(VillageReborn.MOD_ID, "main"));

    public static final ItemGroup VILLAGEREBORN_GROUP = FabricItemGroup.builder()
            .icon(() -> new ItemStack(ModItems.VALITE_INGOT))
            .displayName(Text.translatable("itemGroup.villagereborn.main"))
            .entries((ctx, entries) -> {
                entries.add(ModItems.VALITE_COIN);
                entries.add(ModItems.RAW_VALITE);
                entries.add(ModItems.VALITE_INGOT);
                entries.add(ModItems.VALITE_NUGGET);
                entries.add(ModBlocks.VALITE_ORE);
                entries.add(ModBlocks.DEEPSLATE_VALITE_ORE);
                entries.add(ModBlocks.VALITE_BLOCK);
                entries.add(ModBlocks.SHOP_BLOCK);
                entries.add(ModItems.VALITE_SWORD);
                entries.add(ModItems.VALITE_PICKAXE);
                entries.add(ModItems.VALITE_AXE);
                entries.add(ModItems.VALITE_SHOVEL);
                entries.add(ModItems.VALITE_HOE);
                entries.add(ModItems.VALITE_HELMET);
                entries.add(ModItems.VALITE_CHESTPLATE);
                entries.add(ModItems.VALITE_LEGGINGS);
                entries.add(ModItems.VALITE_BOOTS);
            })
            .build();

    public static void initialize() {
        Registry.register(Registries.ITEM_GROUP, VILLAGEREBORN_GROUP_KEY, VILLAGEREBORN_GROUP);
    }
}