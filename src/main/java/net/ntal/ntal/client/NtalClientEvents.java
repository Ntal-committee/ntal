package net.ntal.ntal.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.AttackSweepParticle;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.HitResult;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.*;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.common.NeoForge;
import net.ntal.ntal.NtalMod;
import net.ntal.ntal.client.entities.model.*;
import net.ntal.ntal.client.renderer.*;
import net.ntal.ntal.common.item.tools.WhipItem;
import net.ntal.ntal.init.registry.ModEntities;
import net.ntal.ntal.init.registry.ModParticles;
import net.ntal.ntal.network.EmptyWhipSweepPayload;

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
        event.registerEntityRenderer(
                ModEntities.NITRE_BLAST_HAMMER.get(),
                context -> new ThrownItemRenderer<>(context, 0.9F, false)
        );
    }

    @SubscribeEvent
    public static void registerParticleProviders(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(ModParticles.WHIP_SWEEP.get(), AttackSweepParticle.Provider::new);
    }

    static {
        NeoForge.EVENT_BUS.addListener(NtalClientEvents::onClickInput);
    }

    private static void onClickInput(InputEvent.InteractionKeyMappingTriggered event) {
        if (!event.isAttack() || event.getHand() != InteractionHand.MAIN_HAND) {
            return;
        }

        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || minecraft.hitResult == null) {
            return;
        }

        if (minecraft.hitResult.getType() != HitResult.Type.MISS) {
            return;
        }

        if (!(minecraft.player.getMainHandItem().getItem() instanceof WhipItem)) {
            return;
        }

        float scale = minecraft.player.getAttackStrengthScale(0.5F);
        ClientPacketDistributor.sendToServer(new EmptyWhipSweepPayload(scale));
    }
}
