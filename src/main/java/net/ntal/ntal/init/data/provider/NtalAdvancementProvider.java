package net.ntal.ntal.init.data.provider;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.criterion.InventoryChangeTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.advancements.AdvancementProvider;
import net.minecraft.data.advancements.AdvancementSubProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.ntal.ntal.NtalMod;
import net.ntal.ntal.init.registry.ModItems;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

/**
 * Ntal 进度 Provider。
 *
 * <p>生成血银与韧性两条实际进度。</p>
 */
public class NtalAdvancementProvider implements AdvancementSubProvider {

    public static AdvancementProvider create(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        return new AdvancementProvider(output, registries, List.of(new NtalAdvancementProvider()));
    }

    @Override
    public void generate(HolderLookup.Provider registries, Consumer<AdvancementHolder> writer) {
        AdvancementHolder root = Advancement.Builder.advancement()
                .display(
                        ModItems.BLOOD_SILVER_SWORD.get(),
                        Component.translatable("advancements.ntal.main.root.title"),
                        Component.translatable("advancements.ntal.main.root.desc"),
                        null,
                        AdvancementType.TASK,
                        false,
                        false,
                        false
                )
                .addCriterion("has_blood_silver_sword",
                        InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.BLOOD_SILVER_SWORD.get()))
                .requirements(AdvancementRequirements.Strategy.OR)
                .save(writer, NtalMod.MODID + ":main/root");

        Advancement.Builder.advancement()
                .display(
                        ModItems.TOUGHNESS_HELMET.get(),
                        Component.translatable("advancements.ntal.main.toughness.title"),
                        Component.translatable("advancements.ntal.main.toughness.desc"),
                        null,
                        AdvancementType.TASK,
                        true,
                        true,
                        true
                )
                .parent(root)
                .addCriterion("has_toughness_helmet",
                        InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.TOUGHNESS_HELMET.get()))
                .requirements(AdvancementRequirements.Strategy.OR)
                .save(writer, NtalMod.MODID + ":main/toughness");
    }
}
