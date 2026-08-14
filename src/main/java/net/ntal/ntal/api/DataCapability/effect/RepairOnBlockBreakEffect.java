package net.ntal.ntal.api.DataCapability.effect;

import net.ntal.ntal.api.DataCapability.DataCapabilityContext;
import net.ntal.ntal.api.DataCapability.DataCapabilityEffect;

import java.util.List;

public final class RepairOnBlockBreakEffect implements DataCapabilityEffect {

    private final String trigger;
    private final BlockFilter filter;
    private final int amount;

    public RepairOnBlockBreakEffect(String trigger, BlockFilter filter, int amount) {
        this.trigger = trigger;
        this.filter = filter;
        this.amount = amount;
    }

    @Override
    public String getTrigger() {
        return trigger;
    }

    @Override
    public void apply(DataCapabilityContext context) {
        if (context.stack().isDamaged()
                && context.brokenBlock() != null
                && filter.matches(context.brokenBlock())) {
            context.stack().setDamageValue(
                    Math.max(0, context.stack().getDamageValue() - amount)
            );
        }
    }

    @Override
    public List<TooltipLine> getTooltipLines() {
        return List.of(TooltipLine.of(
                "capability.ntal.effect.repair_on_block_break",
                amount
        ));
    }
}
