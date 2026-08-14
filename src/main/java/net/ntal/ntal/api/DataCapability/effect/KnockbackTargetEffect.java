package net.ntal.ntal.api.DataCapability.effect;

import net.ntal.ntal.api.DataCapability.DataCapabilityContext;
import net.ntal.ntal.api.DataCapability.DataCapabilityEffect;

import java.util.List;

public final class KnockbackTargetEffect implements DataCapabilityEffect {

    private final String trigger;
    private final float strength;

    public KnockbackTargetEffect(String trigger, float strength) {
        this.trigger = trigger;
        this.strength = strength;
    }

    @Override
    public String getTrigger() {
        return trigger;
    }

    @Override
    public void apply(DataCapabilityContext context) {
        if (context.target() != null) {
            context.target().knockback(
                    strength,
                    context.user().getX() - context.target().getX(),
                    context.user().getZ() - context.target().getZ()
            );
        }
    }

    @Override
    public List<TooltipLine> getTooltipLines() {
        return List.of(TooltipLine.of(
                "capability.ntal.effect.knockback_target",
                DataCapabilityEffect.formatNumber(strength)
        ));
    }
}
