package net.ntal.ntal.init.data.provider;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.ntal.ntal.NtalMod;
import net.ntal.ntal.init.registry.ModBlocks;
import net.ntal.ntal.init.registry.ModItems;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

/**
 * Ntal 方块战利品表 Provider。
 *
 * <p>模仿 {@code AvaritiaLootTableProvider}：为 ntal 命名空间下所有拥有方块物品的
 * 方块生成自爆战利品表，使方块被破坏时掉落自身。</p>
 */
public class NtalLootTableProvider extends LootTableProvider {

    public NtalLootTableProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(
                output,
                Set.of(),
                List.of(new LootTableProvider.SubProviderEntry(NtalBlockLootSubProvider::new, LootContextParamSets.BLOCK)),
                registries
        );
    }

    private static class NtalBlockLootSubProvider extends BlockLootSubProvider {

        protected NtalBlockLootSubProvider(HolderLookup.Provider registries) {
            super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
        }

        @Override
        protected void generate() {
            for (Block block : getKnownBlocks()) {
                String path = BuiltInRegistries.BLOCK.getKey(block).getPath();
                if (path.endsWith("_ore")) {
                    if (path.contains("nitre")) {
                        this.add(block, this::createNitreOreDrops);
                    } else if (path.equals("blood_silver_ore") || path.equals("deepslate_blood_silver_ore")) {
                        this.add(block, b -> this.createOreDrop(b, ModItems.RAW_BLOOD_SLIVER.get()));
                    } else {
                        this.add(block, b -> this.createOreDrop(b, oreItem(path)));
                    }
                } else if (path.equals("stemnquartz_bud")) {
                    this.add(block, this::createStemnquartzBudDrops);
                } else if (path.equals("toughness_sand_block")) {
                    this.add(block, this::createToughnessSandDrops);
                } else if (path.equals("slag_block")) {
                    this.add(block, this::createSlagDrops);
                } else if (path.equals("trace_fossil")) {
                    this.add(block, noDrop());
                } else if (path.equals("small_stemnquartz_bud")
                        || path.equals("large_stemnquartz_bud")
                        || path.equals("void_nettle_root")
                        || path.equals("void_nettle_stem")) {
                    this.add(block, noDrop());
                } else {
                    this.dropSelf(block);
                }
            }
        }

        private static Item oreItem(String path) {
            if (path.contains("coal")) return Items.COAL;
            if (path.contains("iron")) return Items.RAW_IRON;
            if (path.contains("copper")) return Items.RAW_COPPER;
            if (path.contains("gold")) return Items.RAW_GOLD;
            if (path.contains("redstone")) return Items.REDSTONE;
            if (path.contains("lapis")) return Items.LAPIS_LAZULI;
            if (path.contains("diamond")) return Items.DIAMOND;
            if (path.contains("emerald")) return Items.EMERALD;
            return Items.AIR;
        }

        private LootTable.Builder createNitreOreDrops(Block block) {
            return createSilkTouchDispatchTable(
                    block,
                    (LootPoolEntryContainer.Builder<?>) applyExplosionDecay(
                            block,
                            LootItem.lootTableItem(ModItems.NITRE.get())
                                    .apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 3.0F)))
                                    .apply(ApplyBonusCount.addOreBonusCount(
                                            this.registries.lookupOrThrow(Registries.ENCHANTMENT)
                                                    .getOrThrow(Enchantments.FORTUNE)
                                    ))
                    )
            );
        }

        private LootTable.Builder createStemnquartzBudDrops(Block block) {
            return createSilkTouchDispatchTable(
                    block,
                    (LootPoolEntryContainer.Builder<?>) applyExplosionDecay(
                            block,
                            LootItem.lootTableItem(ModItems.STEMQUARTZ.get())
                                    .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F)))
                                    .apply(ApplyBonusCount.addOreBonusCount(
                                            this.registries.lookupOrThrow(Registries.ENCHANTMENT)
                                                    .getOrThrow(Enchantments.FORTUNE)
                                    ))
                    )
            );
        }

        private LootTable.Builder createToughnessSandDrops(Block block) {
            return createSilkTouchDispatchTable(
                    block,
                    (LootPoolEntryContainer.Builder<?>) applyExplosionDecay(
                            block,
                            LootItem.lootTableItem(ModItems.TOUGHNESS_SAND.get())
                                    .apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 5.0F)))
                                    .apply(ApplyBonusCount.addOreBonusCount(
                                            this.registries.lookupOrThrow(Registries.ENCHANTMENT)
                                                    .getOrThrow(Enchantments.FORTUNE)
                                    ))
                    )
            );
        }

        private LootTable.Builder createSlagDrops(Block block) {
            return createSilkTouchDispatchTable(
                    block,
                    (LootPoolEntryContainer.Builder<?>) applyExplosionDecay(
                            block,
                            LootItem.lootTableItem(ModItems.SLAG.get())
                                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(4.0F)))
                    )
            );
        }

        @Override
        protected Iterable<Block> getKnownBlocks() {
            List<Block> blocks = new ArrayList<>();
            BuiltInRegistries.BLOCK.forEach(block -> {
                if (NtalMod.MODID.equals(BuiltInRegistries.BLOCK.getKey(block).getNamespace())) {
                    blocks.add(block);
                }
            });
            return blocks;
        }
    }
}
