package com.kodarivr.villagereborn;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class ModTags {

    public static class Items {
        public static final TagKey<Item> REPAIRS_VALITE =
                TagKey.of(RegistryKeys.ITEM, Identifier.of(VillageReborn.MOD_ID, "repairs_valite"));
    }

    public static class Blocks {
        public static final TagKey<Block> VALITE_ORES =
                TagKey.of(RegistryKeys.BLOCK, Identifier.of(VillageReborn.MOD_ID, "valite_ores"));
    }
}