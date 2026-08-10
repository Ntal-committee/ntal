package net.ntal.ntal.common.item.tools.bloodsilver;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.ntal.ntal.NtalMod;

@EventBusSubscriber(modid = NtalMod.MODID)
public class BloodSilverHandler {

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!event.getEntity().level().isClientSide()) {
            BloodSilverAbilities.tickPlayer(event.getEntity());
        }
    }
}
