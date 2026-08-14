package net.ntal.ntal.client.tooltip;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.ntal.ntal.common.item.armor.*;
import net.ntal.ntal.init.component.data.BloodFuryState;
import net.ntal.ntal.init.component.data.BloodSilverEnergy;
import net.ntal.ntal.init.component.data.ToughnessSetBonus;

import java.util.List;

import static net.minecraft.ChatFormatting.*;

public final class NtalTooltipManager {

    private NtalTooltipManager() {
    }

    public static void addTooltips(ItemStack stack, List<Component> tooltip) {
        addBloodSilverEnergy(stack, tooltip);
        addBloodFuryState(stack, tooltip);
        addToughnessSetBonus(stack, tooltip);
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

}
