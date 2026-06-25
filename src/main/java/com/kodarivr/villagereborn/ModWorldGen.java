package com.kodarivr.villagereborn;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.feature.PlacedFeature;

public class ModWorldGen {

    public static final RegistryKey<PlacedFeature> VALITE_ORE_PLACED = RegistryKey.of(
            RegistryKeys.PLACED_FEATURE, Identifier.of(VillageReborn.MOD_ID, "valite_ore"));

    public static final RegistryKey<PlacedFeature> DEEPSLATE_VALITE_ORE_PLACED = RegistryKey.of(
            RegistryKeys.PLACED_FEATURE, Identifier.of(VillageReborn.MOD_ID, "deepslate_valite_ore"));

    public static void initialize() {
        BiomeModifications.addFeature(
                BiomeSelectors.foundInOverworld(),
                GenerationStep.Feature.UNDERGROUND_ORES,
                VALITE_ORE_PLACED);

        BiomeModifications.addFeature(
                BiomeSelectors.foundInOverworld(),
                GenerationStep.Feature.UNDERGROUND_ORES,
                DEEPSLATE_VALITE_ORE_PLACED);
    }
}