package net.ntal.ntal.api.DataCapability;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;
import net.ntal.ntal.NtalMod;
import org.jetbrains.annotations.Nullable;

@EventBusSubscriber(modid = NtalMod.MODID)
public final class DataCapabilityEventHandler {

    private DataCapabilityEventHandler() {
    }

    @SubscribeEvent
    public static void onAttack(LivingIncomingDamageEvent event) {
        LivingEntity attacker = resolveAttacker(event);
        if (attacker == null || attacker.level().isClientSide()) {
            return;
        }

        ItemStack stack = attacker.getMainHandItem();
        DataCapabilityContext context = new DataCapabilityContext(
                attacker,
                event.getEntity(),
                stack,
                null,
                attacker.getRandom()
        );

        for (DataCapability capability : DataCapabilityRegistry.getCapabilitiesFor(stack)) {
            for (DataCapabilityEffect effect : capability.effectsFor(stack)) {
                if (!matchesTrigger(effect.getTrigger(), "attack")) {
                    continue;
                }
                if (effect instanceof DataCapabilityDamageEffect damageEffect) {
                    damageEffect.applyDamage(context, event);
                } else {
                    effect.apply(context);
                }
            }
        }
    }

    @SubscribeEvent
    public static void onKill(LivingDeathEvent event) {
        if (event.getSource().getDirectEntity() instanceof LivingEntity attacker
                && !attacker.level().isClientSide()) {
            handleTrigger(
                    "kill",
                    attacker,
                    event.getEntity(),
                    attacker.getMainHandItem(),
                    null
            );
        }
    }

    @SubscribeEvent
    public static void onBlockBreak(BreakBlockEvent event) {
        if (event.getPlayer().level().isClientSide()) {
            return;
        }
        handleTrigger(
                "block_break",
                event.getPlayer(),
                null,
                event.getPlayer().getMainHandItem(),
                event.getState()
        );
    }

    private static void handleTrigger(String trigger, LivingEntity user, @Nullable LivingEntity target,
                                      ItemStack stack, @Nullable BlockState brokenBlock) {
        DataCapabilityContext context = new DataCapabilityContext(
                user,
                target,
                stack,
                brokenBlock,
                user.getRandom()
        );

        for (DataCapability capability : DataCapabilityRegistry.getCapabilitiesFor(stack)) {
            for (DataCapabilityEffect effect : capability.effectsFor(stack)) {
                if (matchesTrigger(effect.getTrigger(), trigger)) {
                    effect.apply(context);
                }
            }
        }
    }

    private static boolean matchesTrigger(String effectTrigger, String eventTrigger) {
        return effectTrigger.equals(eventTrigger) || effectTrigger.equals("always");
    }

    private static LivingEntity resolveAttacker(LivingIncomingDamageEvent event) {
        if (event.getSource().getDirectEntity() instanceof LivingEntity direct) {
            return direct;
        }
        if (event.getSource().getEntity() instanceof LivingEntity source) {
            return source;
        }
        return null;
    }
}
