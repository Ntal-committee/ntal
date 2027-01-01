package net.ntal.ntal.init.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.ntal.ntal.NtalMod;

import java.util.Optional;

/**
 * 青桐树苗使用的树生成器，指向 ntal:phoenix_tree 这个配置特征。
 */
public final class ModTreeGrowers {

    public static final ResourceKey<ConfiguredFeature<?, ?>> PHOENIX_TREE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    Identifier.fromNamespaceAndPath(NtalMod.MODID, "phoenix_tree"));

    public static final TreeGrower PHOENIX_TREE_GROWER =
            new TreeGrower("ntal:phoenix_tree", Optional.empty(), Optional.of(PHOENIX_TREE), Optional.empty());

    private ModTreeGrowers() {
    }
}
