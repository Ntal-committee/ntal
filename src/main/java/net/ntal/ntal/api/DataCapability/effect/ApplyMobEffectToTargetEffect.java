package net.ntal.ntal.api.DataCapability.effect;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.ntal.ntal.api.DataCapability.DataCapabilityContext;
import net.ntal.ntal.api.DataCapability.DataCapabilityEffect;

import java.util.List;

public final class ApplyMobEffectToTargetEffect implements DataCapabilityEffect {

    private final String trigger;
    private final Holder<MobEffect> effect;
    private final ValueRange duration;
    private final ValueRange amplifier;
    private final EntityFilter filter;

    public ApplyMobEffectToTargetEffect(String trigger, String effectId, ValueRange duration,
                                        ValueRange amplifier, EntityFilter filter) {
        this.trigger = trigger;
        this.effect = BuiltInRegistries.MOB_EFFECT.get(Identifier.parse(effectId)).orElseThrow();
        this.duration = duration;
        this.amplifier = amplifier;
        this.filter = filter;
    }

    @Override
    public String getTrigger() {
        return trigger;
    }

    @Override
    public void apply(DataCapabilityContext context) {
        if (context.target() != null && filter.matches(context.target())) {
            context.target().addEffect(new MobEffectInstance(
                    effect,
                    duration.rollInt(context.random()),
                    amplifier.rollInt(context.random())
            ));
        }
    }

    @Override
    public List<TooltipLine> getTooltipLines() {
        return List.of(TooltipLine.of(
                "capability.ntal.effect.apply_mob_effect_to_target",
                effect.value().getDisplayName(),
                DataCapabilityEffect.formatAmplifier(amplifier),
                DataCapabilityEffect.formatRange(duration, 20.0F)
        ));
    }
}
