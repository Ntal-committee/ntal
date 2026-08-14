package net.ntal.ntal.common.item.tools.bloodsilver;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.level.Level;

public class BloodSilverShovelItem extends ShovelItem {

    public BloodSilverShovelItem(net.minecraft.world.item.Item.Properties properties) {
        super(BloodSilverToolMaterial.INSTANCE, -1.0F, -3.0F, properties);
    }

    @Override
    public void hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        super.hurtEnemy(stack, target, attacker);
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
