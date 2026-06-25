package com.kodarivr.villagereborn;

import com.kodarivr.villagereborn.block.ShopBlock;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSoundGroup;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public class ModBlocks {

    public static final Block VALITE_ORE = register("valite_ore", Block::new,
            AbstractBlock.Settings.create()
                    .strength(3.5f, 3.0f)
                    .sounds(BlockSoundGroup.STONE)
                    .requiresTool());

    public static final Block DEEPSLATE_VALITE_ORE = register("deepslate_valite_ore", Block::new,
            AbstractBlock.Settings.create()
                    .strength(4.5f, 3.0f)
                    .sounds(BlockSoundGroup.DEEPSLATE)
                    .requiresTool());

    public static final Block VALITE_BLOCK = register("valite_block", Block::new,
            AbstractBlock.Settings.create()
                    .strength(5.0f, 6.0f)
                    .sounds(BlockSoundGroup.METAL)
                    .requiresTool());

    public static final Block SHOP_BLOCK = register("shop_block", ShopBlock::new,
            AbstractBlock.Settings.create()
                    .strength(2.5f, 6.0f)
                    .sounds(BlockSoundGroup.WOOD));

    private static Block register(String name, Function<AbstractBlock.Settings, Block> factory,
                                  AbstractBlock.Settings settings) {
        RegistryKey<Block> blockKey = RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(VillageReborn.MOD_ID, name));
        Block block = factory.apply(settings.registryKey(blockKey));

        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(VillageReborn.MOD_ID, name));
        BlockItem blockItem = new BlockItem(block, new Item.Settings().registryKey(itemKey).useBlockPrefixedTranslationKey());
        Registry.register(Registries.ITEM, itemKey, blockItem);

        return Registry.register(Registries.BLOCK, blockKey, block);
    }

    public static void initialize() {}
}