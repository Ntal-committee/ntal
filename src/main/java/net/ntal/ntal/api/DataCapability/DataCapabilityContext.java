package net.ntal.ntal.api.DataCapability;

import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public record DataCapabilityContext(
        LivingEntity user,
        @Nullable LivingEntity target,
        ItemStack stack,
        @Nullable BlockState brokenBlock,
        RandomSource random
) {
}
