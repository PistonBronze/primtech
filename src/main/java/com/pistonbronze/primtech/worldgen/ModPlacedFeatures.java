package com.pistonbronze.primtech.worldgen;

import com.pistonbronze.primtech.PrimTech;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;

public class ModPlacedFeatures {

    public static final ResourceKey<PlacedFeature> IRON_BACTERIA_LAKE_PLACED_KEY = registerKey("iron_bacteria_lake");

    public static final List<PlacementModifier> IRON_BACTERIA_LAKE_PLACEMENT = List.of(
            CountPlacement.of(1),
            RarityFilter.onAverageOnceEvery(16),
            HeightmapPlacement.onHeightmap(Heightmap.Types.WORLD_SURFACE),
            BiomeFilter.biome()

    );

    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        var configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);

        register(context, IRON_BACTERIA_LAKE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.IRON_BACTERIA_LAKE_KEY), IRON_BACTERIA_LAKE_PLACEMENT);
    }

    private static ResourceKey<PlacedFeature> registerKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(PrimTech.MODID, name));
    }

    private static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key, Holder<ConfiguredFeature<?, ?>> configuration,
                                 List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }
}
