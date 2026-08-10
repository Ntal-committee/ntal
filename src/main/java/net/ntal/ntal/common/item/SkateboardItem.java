package net.ntal.ntal.common.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.ntal.ntal.common.entity.SkateboardEntity;
import net.ntal.ntal.init.registry.ModEntities;

public class SkateboardItem extends Item {

    public SkateboardItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        BlockHitResult hit = Item.getPlayerPOVHitResult(level, player, ClipContext.Fluid.NONE);
        if (hit.getType() == HitResult.Type.MISS) {
            return InteractionResult.FAIL;
        }

        if (!(level instanceof ServerLevel serverLevel)) {
            return InteractionResult.SUCCESS;
        }

        SkateboardEntity skateboard = new SkateboardEntity(ModEntities.SKATEBOARD.get(), level);
        skateboard.setPos(hit.getLocation().x, hit.getLocation().y, hit.getLocation().z);
        skateboard.setYRot(player.getYRot());
        skateboard.setXRot(0.0F);
        if (serverLevel.addFreshEntity(skateboard)) {
            if (!player.isCreative()) {
                stack.shrink(1);
            }
            player.swing(hand);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }
}
