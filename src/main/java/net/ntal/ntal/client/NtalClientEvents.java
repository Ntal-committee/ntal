package net.ntal.ntal.client;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.*;
import net.ntal.ntal.NtalMod;
import net.ntal.ntal.client.entities.model.*;
import net.ntal.ntal.client.renderer.*;
import net.ntal.ntal.init.registry.ModEntities;

@EventBusSubscriber(modid = NtalMod.MODID, value = Dist.CLIENT)
public final class NtalClientEvents {

    private NtalClientEvents() {
    }

    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(SkateboardModel.LAYER_LOCATION, SkateboardModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.SKATEBOARD.get(), SkateboardRenderer::new);
    }
}
