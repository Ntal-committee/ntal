package net.ntal.ntal.init.data.provider;

import java.util.concurrent.CompletableFuture;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.AddTableLootModifier;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootTableIdCondition;
import net.ntal.ntal.NtalMod;

/**
 * Ntal 全局战利品修饰器 Provider。
 *
 * <p>目前只做一件事：给原版幻翼（{@code minecraft:entities/phantom}）的掉落表追加
 * 一张子战利品表，内容为「幻翼肋骨」。</p>
 */
public class NtalGlobalLootModifierProvider extends GlobalLootModifierProvider {

    public NtalGlobalLootModifierProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, NtalMod.MODID);
    }

    @Override
    protected void start() {
        add("phantom_rib", new AddTableLootModifier(
                new LootItemCondition[]{
                        LootTableIdCondition.builder(
                                Identifier.fromNamespaceAndPath("minecraft", "entities/phantom")).build()
                },
                IGlobalLootModifier.DEFAULT_PRIORITY,
                ResourceKey.create(Registries.LOOT_TABLE,
                        Identifier.fromNamespaceAndPath(NtalMod.MODID, "entities/phantom_rib"))
        ));
    }
}
