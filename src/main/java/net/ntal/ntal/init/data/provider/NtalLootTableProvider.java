package net.ntal.ntal.init.data.provider;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.EnchantedCountIncreaseFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemKilledByPlayerCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.ntal.ntal.NtalMod;
import net.ntal.ntal.init.registry.ModBlockItems;
import net.ntal.ntal.init.registry.ModBlocks;
import net.ntal.ntal.init.registry.ModItems;

import java.util.ArrayList;
import java.util.function.BiConsumer;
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
                List.of(
                        new LootTableProvider.SubProviderEntry(NtalBlockLootSubProvider::new, LootContextParamSets.BLOCK),
                        new LootTableProvider.SubProviderEntry(NtalAdditionalLootSubProvider::new, LootContextParamSets.ENTITY)
                ),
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
                    } else if (path.equals("grimy_lead_ore")) {
                        this.add(block, b -> this.createOreDrop(b, ModItems.RAW_GRIMY_LEAD.get()));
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
                } else if (path.equals("phoenix_tree_leaves") || path.equals("flowering_phoenix_tree_leaves")) {
                    this.add(block, this::createPhoenixTreeLeavesDrops);
                } else if (path.equals("phoenix_tree_wall_sign")) {
                    // 墙上告示牌没有对应物品，掉落普通告示牌
                    this.add(block, this.createSingleItemTable(ModBlockItems.PHOENIX_TREE_SIGN.get()));
                } else if (path.equals("phoenix_tree_wall_hanging_sign")) {
                    this.add(block, this.createSingleItemTable(ModBlockItems.PHOENIX_TREE_HANGING_SIGN.get()));
                } else {
                    this.dropSelf(block);
                }
            }
        }

        /**
         * 青桐树叶掉落：剪刀/精准采集掉自身；否则
         * 10% 木棍、10% 青桐树苗、5% 刺柑。
         */
        private LootTable.Builder createPhoenixTreeLeavesDrops(Block block) {
            return this.createSilkTouchOrShearsDispatchTable(
                    block,
                    this.applyExplosionCondition(block, LootItem.lootTableItem(ModBlockItems.PHOENIX_SAPLING.get()))
                            .when(LootItemRandomChanceCondition.randomChance(0.10F))
            ).withPool(
                    LootPool.lootPool()
                            .setRolls(ConstantValue.exactly(1.0F))
                            .when(this.noShearsOrSilkTouch())
                            .add(this.applyExplosionDecay(block, LootItem.lootTableItem(Items.STICK))
                                    .when(LootItemRandomChanceCondition.randomChance(0.10F)))
            ).withPool(
                    LootPool.lootPool()
                            .setRolls(ConstantValue.exactly(1.0F))
                            .when(this.noShearsOrSilkTouch())
                            .add(this.applyExplosionDecay(block, LootItem.lootTableItem(ModItems.THORNY_ORANGE.get()))
                                    .when(LootItemRandomChanceCondition.randomChance(0.05F)))
            );
        }

        private LootItemCondition.Builder noShearsOrSilkTouch() {
            return this.hasSilkTouch().or(this.hasShears()).invert();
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

    /**
     * 额外战利品表：供 GlobalLootModifier 追加到原版生物掉落上。
     * <p>幻翼肋骨：玩家击杀时 50% 概率尝试掉落 0–2 个，受抢夺附魔影响（每级额外 0–1 个）。</p>
     */
    private static class NtalAdditionalLootSubProvider implements LootTableSubProvider {

        private final HolderLookup.Provider registries;

        private NtalAdditionalLootSubProvider(HolderLookup.Provider registries) {
            this.registries = registries;
        }

        @Override
        public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> output) {
            output.accept(
                    ResourceKey.create(Registries.LOOT_TABLE,
                            Identifier.fromNamespaceAndPath(NtalMod.MODID, "entities/phantom_rib")),
                    LootTable.lootTable().withPool(
                            LootPool.lootPool()
                                    .setRolls(ConstantValue.exactly(1.0F))
                                    .when(LootItemRandomChanceCondition.randomChance(0.5F))
                                    .when(LootItemKilledByPlayerCondition.killedByPlayer())
                                    .add(LootItem.lootTableItem(ModItems.PHANTOM_RIB.get())
                                            .apply(SetItemCountFunction.setCount(
                                                    UniformGenerator.between(0.0F, 2.0F)))
                                            .apply(EnchantedCountIncreaseFunction.lootingMultiplier(
                                                    this.registries,
                                                    UniformGenerator.between(0.0F, 1.0F))))
                    )
            );
        }
    }
}
