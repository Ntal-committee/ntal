package net.ntal.ntal.client.tooltip;

import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import net.ntal.ntal.NtalMod;

@EventBusSubscriber(modid = NtalMod.MODID)
public class NtalTooltipHandler {

    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        if (stack.isEmpty()) {
            return;
        }

        NtalTooltipManager.addTooltips(stack, event.getToolTip());
    }
}