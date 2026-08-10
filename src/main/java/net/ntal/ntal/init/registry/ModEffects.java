package net.ntal.ntal.init.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.ntal.ntal.NtalMod;

public class ModEffects {

    public static final DeferredRegister<MobEffect> EFFECTS =
            DeferredRegister.create(Registries.MOB_EFFECT, NtalMod.MODID);

    // ===== 自定义药水效果 =====
    // public static final DeferredHolder<MobEffect, MobEffect> CUSTOM_EFFECT =
    //         EFFECTS.register("custom_effect",
    //                 () -> new CustomEffect(MobEffectCategory.BENEFICIAL, 0x00FF00)
    //         );
}