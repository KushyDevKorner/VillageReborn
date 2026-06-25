package com.kodarivr.villagereborn;

import com.kodarivr.villagereborn.block.entity.ShopBlockEntity;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlockEntities {

    public static final BlockEntityType<ShopBlockEntity> SHOP_BLOCK_ENTITY =
            Registry.register(
                    Registries.BLOCK_ENTITY_TYPE,
                    Identifier.of(VillageReborn.MOD_ID, "shop_block_entity"),
                    FabricBlockEntityTypeBuilder.create(ShopBlockEntity::new, ModBlocks.SHOP_BLOCK).build()
            );

    public static void initialize() {}
}