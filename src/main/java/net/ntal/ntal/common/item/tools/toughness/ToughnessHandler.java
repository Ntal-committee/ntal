package net.ntal.ntal.common.item.tools.toughness;

import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.ntal.ntal.NtalMod;
import net.ntal.ntal.init.component.data.ToughnessSetBonus;

/**
 * ToughnessHandler类，用于处理 toughness（韧性）相关的游戏事件
 * 通过@EventBusSubscriber注解注册为事件订阅者，监听模组NtalMod的事件
 */
@EventBusSubscriber(modid = NtalMod.MODID)
public class ToughnessHandler {

    /**
     * 处理玩家游戏刻事件
     * 在每个游戏刻结束时触发，用于更新玩家的韧性能力状态
     * @param event 玩家游戏刻事件
     */
    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        // 判断事件是否发生在服务器端，避免在客户端执行
        if (!event.getEntity().level().isClientSide()) {
            // 调用ToughnessAbilities的tickPlayer方法更新玩家能力
            ToughnessAbilities.tickPlayer(event.getEntity());
        }
    }

    /**
     * 处理生物受到伤害前的事件
     * 用于检查玩家是否穿戴完整的韧性装备，并相应地调整受到的伤害
     * @param event 生物受到伤害事件
     */
    @SubscribeEvent
    public static void onLivingDamage(LivingDamageEvent.Pre event) {
        // 检查受伤实体是否为玩家
        if (!(event.getEntity() instanceof Player player)) {
            return; // 如果不是玩家，直接返回
        }
        // 检查玩家是否穿戴完整的韧性装备，并且当前伤害大于最大承受伤害
        if (ToughnessAbilities.isFullSet(player) && event.getNewDamage() > ToughnessSetBonus.MAX_DAMAGE) {
            // 将伤害值调整为最大承受伤害值
            event.setNewDamage(ToughnessSetBonus.MAX_DAMAGE);
        }
    }
}
