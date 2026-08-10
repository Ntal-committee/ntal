package net.ntal.ntal.common.item.tools.toughness;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.ToolMaterial;
import net.ntal.ntal.init.registry.ModArmorMaterials;

/**
 * 韧性系列工具材料，供后续韧铁/韧性工具扩展使用。
 */
public final class ToughnessToolMaterial {

    public static final ToolMaterial INSTANCE = new ToolMaterial(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
            1200,
            8.5F,
            5.5F,
            14,
            ModArmorMaterials.REPAIRS_TOUGHNESS_ARMOR
    );

    private ToughnessToolMaterial() {
    }
}
