package net.ntal.ntal.api.DataCapability;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import net.ntal.ntal.NtalMod;

@EventBusSubscriber(value = Dist.CLIENT, modid = NtalMod.MODID)
public final class DataCapabilityTooltipHandler {

    private DataCapabilityTooltipHandler() {
    }

/**
 * 处理物品提示框事件的静态方法
 * 当鼠标悬停在物品上时触发，用于添加自定义的物品描述信息
 *
 * @param event 物品提示框事件，包含物品和提示信息
 */
    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
    // 获取鼠标悬停的物品堆栈
        ItemStack stack = event.getItemStack();
    // 如果物品堆栈为空，则直接返回，不进行任何处理
        if (stack.isEmpty()) {
            return;
        }

    // 遍历该物品拥有的所有数据能力
        for (DataCapability capability : DataCapabilityRegistry.getCapabilitiesFor(stack)) {
        // 获取该能力的显示信息
            DataCapabilityDisplay display = capability.displayFor(stack);
        // 添加一个空行作为分隔
        //    event.getToolTip().add(Component.empty());
        // 添加能力的名称，使用指定的颜色样式
            event.getToolTip().add(
                    Component.translatable(display.nameKey()).withStyle(display.nameColor())
            );
        // 添加能力的所有描述信息
            for (DataCapabilityDisplay.Description description : display.descriptions()) {
                event.getToolTip().add(
                        Component.translatable(description.key(), description.args().toArray())
                                .withStyle(description.color())
                );
            }

        // 添加该能力产生的所有效果提示
            for (DataCapabilityEffect effect : capability.effectsFor(stack)) {
            // 遍历效果的所有提示行
                for (DataCapabilityEffect.TooltipLine line : effect.getTooltipLines()) {
                    event.getToolTip().add(
                            Component.translatable(line.key(), line.args().toArray())
                                    .withStyle(effect.getTooltipConfig().color())
                    );
                }
            }
        }
    }
}
