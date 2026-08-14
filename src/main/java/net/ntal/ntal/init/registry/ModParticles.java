package net.ntal.ntal.init.registry;

import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.ntal.ntal.NtalMod;

public class ModParticles {

    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES =
            DeferredRegister.create(Registries.PARTICLE_TYPE, NtalMod.MODID);

    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> WHIP_SWEEP =
            PARTICLE_TYPES.register("whip_sweep", () -> new SimpleParticleType(true));
}