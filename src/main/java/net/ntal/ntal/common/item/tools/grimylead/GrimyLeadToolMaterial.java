package net.ntal.ntal.common.item.tools.grimylead;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.ntal.ntal.NtalMod;

/**
 * 秽铅工具的材质。
 *
 * <p>挖掘等级、开采速度、伤害加成、附魔能力都与原版铁工具相同；
 * 只有耐久更低（232，原版铁为 250）。</p>
 *
 * <p>修复物品：秽铅锭（标签 {@code ntal:repairs_grimy_lead_tools}）。</p>
 */
public final class GrimyLeadToolMaterial {

    /** 能用哪些物品在铁砧上修复秽铅工具；由 NtalTagProvider 生成。 */
    public static final TagKey<Item> REPAIRS_GRIMY_LEAD_TOOLS =
            TagKey.create(Registries.ITEM,
                    Identifier.fromNamespaceAndPath(NtalMod.MODID, "repairs_grimy_lead_tools"));

    public static final ToolMaterial INSTANCE = new ToolMaterial(
            BlockTags.INCORRECT_FOR_IRON_TOOL, // 挖掘等级与铁相同
            232,                              // 耐久（低于铁的 250）
            6.0F,                             // 开采速度（同铁）
            2.0F,                             // 攻击伤害加成（同铁）
            14,                               // 附魔能力（同铁）
            REPAIRS_GRIMY_LEAD_TOOLS
    );

    private GrimyLeadToolMaterial() {
    }
}
