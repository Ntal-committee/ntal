package net.ntal.ntal.api.DataCapability.effect;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.ntal.ntal.api.DataCapability.DataCapabilityContext;
import net.ntal.ntal.api.DataCapability.DataCapabilityEffect;

import java.util.List;

public final class DamageTargetEffect implements DataCapabilityEffect {

    private final String trigger;
    private final String damageTypeId;
    private final ValueRange amount;

    public DamageTargetEffect(String trigger, String damageTypeId, ValueRange amount) {
        this.trigger = trigger;
        this.damageTypeId = damageTypeId;
        this.amount = amount;
    }

    @Override
    public String getTrigger() {
        return trigger;
    }

    @Override
    public void apply(DataCapabilityContext context) {
        if (context.target() == null) {
            return;
        }

        Registry<DamageType> registry = context.user().level().registryAccess()
                .lookupOrThrow(Registries.DAMAGE_TYPE);
        Holder<DamageType> damageType = registry.get(Identifier.parse(damageTypeId)).orElseThrow();
        context.target().hurt(
                new DamageSource(damageType, context.user()),
                amount.roll(context.random())
        );
    }

    @Override
    public List<TooltipLine> getTooltipLines() {
        return List.of(TooltipLine.of(
                "capability.ntal.effect.damage_target",
                DataCapabilityEffect.formatRange(amount, 1.0F)
        ));
    }
}
