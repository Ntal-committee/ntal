package net.ntal.ntal.init.registry;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.ntal.ntal.NtalMod;
import net.ntal.ntal.common.entity.SkateboardEntity;
import net.ntal.ntal.common.entity.projectile.NitreBlastHammerEntity;

public class ModEntities {

    public static final DeferredRegister.Entities ENTITIES = DeferredRegister.createEntities(NtalMod.MODID);

    public static final DeferredHolder<EntityType<?>, EntityType<SkateboardEntity>> SKATEBOARD =
            ENTITIES.registerEntityType(
                    "skateboard",
                    SkateboardEntity::new,
                    MobCategory.MISC,
                    builder -> builder
                            .sized(1.5F, 0.4F)
                            .eyeHeight(0.3F)
                            .clientTrackingRange(10)
                            .updateInterval(3)
            );

    public static final DeferredHolder<EntityType<?>, EntityType<NitreBlastHammerEntity>> NITRE_BLAST_HAMMER =
            ENTITIES.registerEntityType(
                    "nitre_blast_hammer",
                    NitreBlastHammerEntity::new,
                    MobCategory.MISC,
                    builder -> builder
                            .sized(0.5F, 0.5F)
                            .eyeHeight(0.25F)
                            .clientTrackingRange(8)
                            .updateInterval(2)
            );
}
