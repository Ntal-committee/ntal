package net.ntal.ntal.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.BrushableBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BrushableBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootTable;
import net.ntal.ntal.NtalMod;
import net.ntal.ntal.init.registry.ModBlocks;

public class TraceFossilBlock extends BrushableBlock {

    public TraceFossilBlock(Properties properties) {
        super(ModBlocks.STEMQUARTZ_SAND.get(), SoundEvents.BRUSH_SAND, SoundEvents.BRUSH_SAND, properties);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        BrushableBlockEntity entity = new BrushableBlockEntity(pos, state);
        entity.setLootTable(
                ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(NtalMod.MODID, "archaeology/trace_fossil")),
                0L
        );
        return entity;
    }
}
