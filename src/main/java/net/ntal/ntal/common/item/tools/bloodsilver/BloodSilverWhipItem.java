package net.ntal.ntal.common.item.tools.bloodsilver;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.item.component.Weapon;
import net.minecraft.world.level.Level;
import net.ntal.ntal.common.item.tools.WhipItem;
import net.ntal.ntal.init.properties.WhipProperties;
import net.ntal.ntal.init.registry.ModArmorMaterials;

import java.util.List;

/**
 * 血银鞭物品类，继承自Item类
 * 这个类实现了一个名为"血银鞭"的武器物品，具有特定的属性和功能
 */
public class BloodSilverWhipItem extends WhipItem {

    public BloodSilverWhipItem(Item.Properties properties) {
        super(properties
                        .durability(834)
                        .repairable(ModArmorMaterials.REPAIRS_BLOOD_SILVER_ARMOR)
                        .enchantable(12)
                        .component(DataComponents.WEAPON, new Weapon(2, 0.0F))
                        .component(DataComponents.TOOL, new Tool(List.of(), 1.0F, 2, false))
                        .attributes(ItemAttributeModifiers.builder()
                                .add(Attributes.ATTACK_DAMAGE,
                                        new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, 4.0, AttributeModifier.Operation.ADD_VALUE),
                                        EquipmentSlotGroup.MAINHAND)
                                .add(Attributes.ATTACK_SPEED,
                                        new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, -2.8, AttributeModifier.Operation.ADD_VALUE),
                                        EquipmentSlotGroup.MAINHAND)
                                .build()),
                new WhipProperties(1.5F));
    }

    @Override
    protected void onWhipHurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        BloodSilverWeapon.onHurtEnemy(stack, target, attacker);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (!level.isClientSide() && BloodSilverAbilities.activateFury(player)) {
            return InteractionResult.SUCCESS;
        }
        return super.use(level, player, hand);
    }
}
