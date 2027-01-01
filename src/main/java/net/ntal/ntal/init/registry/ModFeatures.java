package net.ntal.ntal.init.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.ntal.ntal.NtalMod;
import net.ntal.ntal.common.worldgen.PhoenixTreeFeature;

public final class ModFeatures {

    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(Registries.FEATURE, NtalMod.MODID);

    public static final DeferredHolder<Feature<?>, PhoenixTreeFeature> PHOENIX_TREE =
            FEATURES.register("phoenix_tree", () -> new PhoenixTreeFeature(NoneFeatureConfiguration.CODEC));

    private ModFeatures() {
    }
}
