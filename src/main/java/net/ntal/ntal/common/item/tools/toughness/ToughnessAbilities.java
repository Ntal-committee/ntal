package net.ntal.ntal.common.item.tools.toughness;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.ntal.ntal.common.item.armor.ToughnessArmorItem;
import net.ntal.ntal.init.component.data.ToughnessSetBonus;
import net.ntal.ntal.init.component.type.ModDataComponents;

/**
 * ToughnessAbilities 类，用于处理玩家的韧性能力相关逻辑
 * 该类包含检查玩家是否穿戴完整韧性套装以及更新玩家韧性加成的方法
 */
public final class ToughnessAbilities {

    /**
     * 私有构造函数，防止该类被实例化
     * 因为这是一个工具类，所有方法都是静态的，不需要创建实例
     */
    private ToughnessAbilities() {
    }

    /**
     * 检查玩家是否穿戴了完整的韧性套装
     * @param player 要检查的玩家对象
     * @return 如果玩家穿戴了完整的韧性套装（头盔、胸甲、护腿和靴子）则返回true，否则返回false
     */
    public static boolean isFullSet(Player player) {
        // 遍历所有装备槽位，检查是否都装备了韧性盔甲
        for (EquipmentSlot slot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            ItemStack stack = player.getItemBySlot(slot);
            // 检查当前槽位的物品是否是ToughnessArmorItem的实例
            if (!(stack.getItem() instanceof ToughnessArmorItem)) {
                return false;
            }
        }
        return true;
    }

    /**
     * 更新玩家的韧性套装加成状态
     * 根据玩家是否穿戴完整套装来设置相应的韧性加成
     * @param player 要更新的玩家对象
     */
    public static void tickPlayer(Player player) {
        // 设置玩家的韧性套装加成组件
        // 如果玩家穿戴了完整套装，则设置最大韧性加成，否则使用默认值
        player.setComponent(ModDataComponents.TOUGHNESS_SET_BONUS.get(),
                isFullSet(player)
                        ? new ToughnessSetBonus(true, ToughnessSetBonus.MAX_DAMAGE)
                        : ToughnessSetBonus.DEFAULT);
    }
}
