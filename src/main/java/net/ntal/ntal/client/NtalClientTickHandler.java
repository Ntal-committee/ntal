package net.ntal.ntal.client;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.ntal.ntal.NtalMod;

@EventBusSubscriber(modid = NtalMod.MODID, value = Dist.CLIENT)
public final class NtalClientTickHandler {

    private NtalClientTickHandler() {
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        ClientKeyStates.update();
    }
}
