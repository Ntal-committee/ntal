package net.ntal.ntal.init.registry;

import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

/**
 * Ntal 自定义木种。
 *
 * <p>青桐使用独立的 WoodType，这样告示牌/悬挂告示牌的渲染纹理才能指向
 * {@code assets/ntal/textures/entity/signs/phoenix_tree.png}。</p>
 */
public final class ModWoodTypes {

    public static final WoodType PHOENIX_TREE =
            WoodType.register(new WoodType("ntal:phoenix_tree", BlockSetType.OAK));

    private ModWoodTypes() {
    }
}
