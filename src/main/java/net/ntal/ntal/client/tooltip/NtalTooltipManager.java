package net.ntal.ntal.client.tooltip;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.ntal.ntal.common.item.armor.*;
import net.ntal.ntal.init.component.data.BloodFuryState;
import net.ntal.ntal.init.component.data.BloodSilverEnergy;
import net.ntal.ntal.init.component.data.ToughnessSetBonus;
import net.ntal.ntal.init.component.data.UndeadWeaponEffect;
import net.ntal.ntal.init.component.type.ModDataComponents;

import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

import static net.minecraft.ChatFormatting.*;

public final class NtalTooltipManager {

    private NtalTooltipManager() {
    }

    public static void addTooltips(ItemStack stack, List<Component> tooltip) {
        addUndeadWeaponEffect(stack, tooltip);
        addBloodSilverEnergy(stack, tooltip);
        addBloodFuryState(stack, tooltip);
        addToughnessSetBonus(stack, tooltip);
    }

    private static void addUndeadWeaponEffect(ItemStack stack, List<Component> tooltip) {
        if (stack.get(ModDataComponents.UNDEAD_WEAPON_EFFECT.get()) == null) {
            return;
        }

        UndeadWeaponEffect effect = stack.get(ModDataComponents.UNDEAD_WEAPON_EFFECT.get());
        if (effect == null || effect.extraDamage() <= 0) {
            return;
        }

        tooltip.add(Component.translatable(
                "tooltip.ntal.undead_extra_damage",
                effect.extraDamage()
        ).withStyle(RED));

        if (!effect.effectId().isBlank() && effect.duration() > 0) {
            tooltip.add(Component.translatable(
                    "tooltip.ntal.undead_effect",
                    effectName(effect.effectId()),
                    effect.amplifier() + 1,
                    (effect.duration() + 19) / 20
            ).withStyle(RED));
        }
    }

    private static void addBloodSilverEnergy(ItemStack stack, List<Component> tooltip) {
        if (!(stack.getItem() instanceof BloodSilverArmorItem)) {
            return;
        }

        tooltip.add(Component.translatable(
                "tooltip.ntal.blood_silver_energy"
        ).withStyle(RED));
    }

    private static void addBloodFuryState(ItemStack stack, List<Component> tooltip) {
        if (!(stack.getItem() instanceof BloodSilverArmorItem)) {
            return;
        }

        tooltip.add(Component.translatable(
                "tooltip.ntal.blood_fury_active"
        ).withStyle(RED));
    }

    private static void addToughnessSetBonus(ItemStack stack, List<Component> tooltip) {
        if (!(stack.getItem() instanceof ToughnessArmorItem)) {
            return;
        }

        tooltip.add(Component.translatable(
                "tooltip.ntal.toughness_set_bonus"
        ).withStyle(DARK_GRAY));
    }

    private static Component effectName(String effectId) {
        Identifier id = Identifier.tryParse(effectId);
        if (id != null) {
            Optional<MobEffect> effect = BuiltInRegistries.MOB_EFFECT.getOptional(id);
            if (effect.isPresent()) {
                return effect.get().getDisplayName();
            }
        }
        return Component.literal(effectId);
    }
}