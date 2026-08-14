package net.ntal.ntal.api.DataCapability;

import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

public interface DataCapabilityDamageEffect extends DataCapabilityEffect {

    void applyDamage(DataCapabilityContext context, LivingIncomingDamageEvent event);
}
