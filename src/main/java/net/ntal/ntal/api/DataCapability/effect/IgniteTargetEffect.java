package net.ntal.ntal.api.DataCapability.effect;

import net.ntal.ntal.api.DataCapability.DataCapabilityContext;
import net.ntal.ntal.api.DataCapability.DataCapabilityEffect;

import java.util.List;

public final class IgniteTargetEffect implements DataCapabilityEffect {

    private final String trigger;
    private final ValueRange seconds;

    public IgniteTargetEffect(String trigger, ValueRange seconds) {
        this.trigger = trigger;
        this.seconds = seconds;
    }

    @Override
    public String getTrigger() {
        return trigger;
    }

    @Override
    public void apply(DataCapabilityContext context) {
        if (context.target() != null) {
            context.target().igniteForTicks(seconds.rollInt(context.random()) * 20);
        }
    }

    @Override
    public List<TooltipLine> getTooltipLines() {
        return List.of(TooltipLine.of(
                "capability.ntal.effect.ignite_target",
                DataCapabilityEffect.formatRange(seconds, 1.0F)
        ));
    }
}
