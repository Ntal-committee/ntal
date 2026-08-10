package net.ntal.ntal.common.item.tools.bloodsilver;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.ToolMaterial;
import net.ntal.ntal.init.registry.ModArmorMaterials;

/**
 * 26.1.2 中 Tier 已被 ToolMaterial 记录取代。
 * 攻击伤害加成取 3.0，与钻石一致，这样血银长矛可直接沿用钻石长矛属性。
 */
public final class BloodSilverToolMaterial {

    public static final ToolMaterial INSTANCE = new ToolMaterial(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
            834,
            8.0F,
            3.0F,
            12,
            ModArmorMaterials.REPAIRS_BLOOD_SILVER_ARMOR
    );

    private BloodSilverToolMaterial() {
    }
}
