package net.ntal.ntal.api.DataCapability.effect;

import net.minecraft.tags.EntityTypeTags;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.ntal.ntal.api.DataCapability.DataCapabilityContext;
import net.ntal.ntal.api.DataCapability.DataCapabilityDamageEffect;
import net.ntal.ntal.api.DataCapability.DataCapabilityEffect;

import java.util.List;

public final class ExtraDamageToUndeadEffect implements DataCapabilityDamageEffect {

    private final String trigger;
    private final float amount;

    public ExtraDamageToUndeadEffect(String trigger, float amount) {
        this.trigger = trigger;
        this.amount = amount;
    }

    @Override
    public String getTrigger() {
        return trigger;
    }

    @Override
    public void apply(DataCapabilityContext context) {
        // 伤害加成在 applyDamage 里处理
    }

    @Override
    public void applyDamage(DataCapabilityContext context, LivingIncomingDamageEvent event) {
        if (context.target() != null
                && context.target().getType().builtInRegistryHolder().is(EntityTypeTags.UNDEAD)) {
            event.setAmount(event.getAmount() + amount);
        }
    }

    @Override
    public List<TooltipLine> getTooltipLines() {
        return List.of(TooltipLine.of(
                "capability.ntal.effect.extra_damage_to_undead",
                DataCapabilityEffect.formatNumber(amount)
        ));
    }
}
