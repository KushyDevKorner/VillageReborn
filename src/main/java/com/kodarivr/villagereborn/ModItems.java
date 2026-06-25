package com.kodarivr.villagereborn;

import net.minecraft.item.ArmorItem;
import net.minecraft.item.Item;
import net.minecraft.item.ToolMaterial;
import net.minecraft.item.equipment.ArmorMaterial;
import net.minecraft.item.equipment.EquipmentAsset;
import net.minecraft.item.equipment.EquipmentAssetKeys;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;

import java.util.Map;
import java.util.function.Function;

public class ModItems {

    // ── Equipment asset key for armor texture ──────────────────────────────
    public static final RegistryKey<EquipmentAsset> VALITE_EQUIPMENT_ASSET =
            EquipmentAssetKeys.register(Identifier.of(VillageReborn.MOD_ID, "valite"));

    // ── Tool material ──────────────────────────────────────────────────────
    public static final ToolMaterial VALITE_TOOL_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL,   // diamond-tier (same as netherite)
            1800,                                    // durability (between diamond 1561 & netherite 2031)
            9.0f,                                    // mining speed (netherite level)
            3.5f,                                    // attack damage bonus
            12,                                      // enchantability
            ModTags.Items.REPAIRS_VALITE
    );

    // ── Armor material ────────────────────────────────────────────────────
    public static final ArmorMaterial VALITE_ARMOR_MATERIAL = new ArmorMaterial(
            25,
            Map.of(
                    ArmorItem.Type.HELMET, 3,
                    ArmorItem.Type.CHESTPLATE, 8,
                    ArmorItem.Type.LEGGINGS, 6,
                    ArmorItem.Type.BOOTS, 3
            ),
            12,
            SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND,
            2.0f,
            0.05f,
            ModTags.Items.REPAIRS_VALITE,
            VALITE_EQUIPMENT_ASSET
    );

    // ── Raw materials ──────────────────────────────────────────────────────
    public static final Item VALITE_COIN    = register("valite_coin",    Item::new, new Item.Settings().maxCount(64));
    public static final Item RAW_VALITE     = register("raw_valite",     Item::new, new Item.Settings());
    public static final Item VALITE_INGOT   = register("valite_ingot",   Item::new, new Item.Settings());
    public static final Item VALITE_NUGGET  = register("valite_nugget",  Item::new, new Item.Settings());

    // ── Tools ──────────────────────────────────────────────────────────────
    public static final Item VALITE_SWORD   = register("valite_sword",   Item::new,
            new Item.Settings().sword(VALITE_TOOL_MATERIAL, 3.5f, -2.4f));
    public static final Item VALITE_PICKAXE = register("valite_pickaxe", Item::new,
            new Item.Settings().pickaxe(VALITE_TOOL_MATERIAL, 1.0f, -2.8f));
    public static final Item VALITE_AXE     = register("valite_axe",     Item::new,
            new Item.Settings().axe(VALITE_TOOL_MATERIAL, 6.0f, -3.0f));
    public static final Item VALITE_SHOVEL  = register("valite_shovel",  Item::new,
            new Item.Settings().shovel(VALITE_TOOL_MATERIAL, 1.5f, -3.0f));
    public static final Item VALITE_HOE     = register("valite_hoe",     Item::new,
            new Item.Settings().hoe(VALITE_TOOL_MATERIAL, -3.0f, 0.0f));

    // ── Armor ──────────────────────────────────────────────────────────────
    public static final Item VALITE_HELMET = register("valite_helmet",
            s -> new ArmorItem(VALITE_ARMOR_MATERIAL, ArmorItem.Type.HELMET, s),
            new Item.Settings().maxDamage(ArmorItem.Type.HELMET.getMaxDamage(25)));
    public static final Item VALITE_CHESTPLATE = register("valite_chestplate",
            s -> new ArmorItem(VALITE_ARMOR_MATERIAL, ArmorItem.Type.CHESTPLATE, s),
            new Item.Settings().maxDamage(ArmorItem.Type.CHESTPLATE.getMaxDamage(25)));
    public static final Item VALITE_LEGGINGS = register("valite_leggings",
            s -> new ArmorItem(VALITE_ARMOR_MATERIAL, ArmorItem.Type.LEGGINGS, s),
            new Item.Settings().maxDamage(ArmorItem.Type.LEGGINGS.getMaxDamage(25)));
    public static final Item VALITE_BOOTS = register("valite_boots",
            s -> new ArmorItem(VALITE_ARMOR_MATERIAL, ArmorItem.Type.BOOTS, s),
            new Item.Settings().maxDamage(ArmorItem.Type.BOOTS.getMaxDamage(25)));

    // ── Registration helper ────────────────────────────────────────────────
    private static Item register(String name, Function<Item.Settings, Item> factory, Item.Settings settings) {
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(VillageReborn.MOD_ID, name));
        Item item = factory.apply(settings.registryKey(key));
        return Registry.register(Registries.ITEM, key, item);
    }

    public static void initialize() {
        LOGGER.info("VillageReborn items registered.");
    }

    private static final org.slf4j.Logger LOGGER = org.slf4j.LoggerFactory.getLogger(VillageReborn.MOD_ID);
}