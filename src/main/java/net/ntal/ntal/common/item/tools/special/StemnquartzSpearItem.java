package net.ntal.ntal.common.item.tools.special;

import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwingAnimationType;
import net.minecraft.world.item.component.AttackRange;
import net.minecraft.world.item.component.BlocksAttacks;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.KineticWeapon;
import net.minecraft.world.item.component.PiercingWeapon;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.item.component.UseEffects;
import net.minecraft.world.item.component.Weapon;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.living.LivingKnockBackEvent;
import net.ntal.ntal.init.component.data.BraceState;
import net.ntal.ntal.init.component.type.ModDataComponents;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Optional;

/**
 * 刚镁镗：可架起格挡、推开前方生物，并在移动冲刺时钩住前方生物。
 */
public class StemnquartzSpearItem extends Item {

    private static final float PUSH_RANGE = 2.5F;
    private static final float PUSH_ANGLE = 30.0F;
    private static final float PUSH_STRENGTH = 0.4F;
    private static final float HOOK_RANGE = 3.0F;
    private static final float HOOK_SPEED_THRESHOLD = 0.08F;
    private static final float HOOK_ANCHOR_DISTANCE = 1.75F;
    private static final int HOOK_DURATION_TICKS = 35;
    private static final int HOOK_DURABILITY_COST = 4;

    static {
        NeoForge.EVENT_BUS.addListener(StemnquartzSpearItem::onKnockback);
    }

    public StemnquartzSpearItem(Properties properties) {
        super(properties
                .durability(532)
                .stacksTo(1)
                .component(ModDataComponents.BRACE_STATE.get(), BraceState.INITIAL)
                .component(DataComponents.BLOCKS_ATTACKS, createBlocksAttacks())
                .component(DataComponents.KINETIC_WEAPON, createKineticWeapon())
                .component(DataComponents.PIERCING_WEAPON,
                        new PiercingWeapon(
                                true,
                                false,
                                Optional.of(SoundEvents.SPEAR_ATTACK),
                                Optional.of(SoundEvents.SPEAR_HIT)
                        ))
                .component(DataComponents.ATTACK_RANGE,
                        new AttackRange(2.0F, 4.5F, 2.0F, 6.5F, 0.125F, 0.5F))
                .component(DataComponents.MINIMUM_ATTACK_CHARGE, 1.0F)
                .component(DataComponents.SWING_ANIMATION,
                        new SwingAnimation(SwingAnimationType.STAB, 21))
                .component(DataComponents.USE_EFFECTS, new UseEffects(true, false, 1F))
                .component(DataComponents.WEAPON, new Weapon(1))
                .attributes(ItemAttributeModifiers.builder()
                        .add(Attributes.ATTACK_DAMAGE,
                                new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, 2.0, AttributeModifier.Operation.ADD_VALUE),
                                EquipmentSlotGroup.MAINHAND)
                        .add(Attributes.ATTACK_SPEED,
                                new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, -2.4, AttributeModifier.Operation.ADD_VALUE),
                                EquipmentSlotGroup.MAINHAND)
                        .build()));
    }

    private static BlocksAttacks createBlocksAttacks() {
        return new BlocksAttacks(
                0.25F,
                1.0F,
                List.of(new BlocksAttacks.DamageReduction(90.0F, Optional.empty(), 0.0F, 0.4F)),
                new BlocksAttacks.ItemDamageFunction(1.0F, 1.0F, 0.0F),
                Optional.empty(),
                Optional.of(SoundEvents.SHIELD_BLOCK),
                Optional.of(SoundEvents.SHIELD_BREAK)
        );
    }
    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 72000;  // 持续使用，类似盾牌
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        // 只在服务端设置初始状态
        if (!level.isClientSide()) {
            BraceState current = stack.getOrDefault(ModDataComponents.BRACE_STATE.get(), BraceState.INITIAL);
            if (!current.isBracing()) {
                stack.set(ModDataComponents.BRACE_STATE.get(), current.startBrace(level.getGameTime()));
            }
        }
        player.startUsingItem(hand);  // 关键：开始使用
        return InteractionResult.CONSUME;
    }

    @Override
    public void onUseTick(Level level, LivingEntity livingEntity, ItemStack stack, int ticksRemaining) {
        if (level.isClientSide() || !(livingEntity instanceof Player player) || !(level instanceof ServerLevel serverLevel)) {
            return;
        }

        BraceState state = stack.getOrDefault(ModDataComponents.BRACE_STATE.get(), BraceState.INITIAL);
        if (!state.isBracing()) {
            return;  // 不是架起状态直接返回
        }

        if (state.hookedEntityId() != -1) {
            updateHook(serverLevel, player, stack, state);
        } else {
            pushEntities(serverLevel, player, stack);
            tryStartHook(serverLevel, player, stack, state);
        }
    }
    private static KineticWeapon createKineticWeapon() {
        return new KineticWeapon(
                10,
                2,
                KineticWeapon.Condition.ofAttackerSpeed(100, 13.0F),
                KineticWeapon.Condition.ofAttackerSpeed(200, 5.1F),
                KineticWeapon.Condition.ofRelativeSpeed(300, 4.6F),
                0.38F,
                1.0F,
                Optional.of(SoundEvents.SPEAR_USE),
                Optional.of(SoundEvents.SPEAR_HIT)
        );
    }

    private static void onKnockback(LivingKnockBackEvent event) {
        if (!(event.getEntity() instanceof Player player)) {
            return;
        }
        if (!player.isBlocking()) {
            return;
        }
        ItemStack stack = player.getUseItem();
        if (!(stack.getItem() instanceof StemnquartzSpearItem)) {
            return;
        }
        event.setStrength(event.getStrength() * 0.35F);
    }



    @Override
    public boolean releaseUsing(ItemStack stack, Level level, LivingEntity entity, int remainingTime) {
        if (level instanceof ServerLevel serverLevel && entity instanceof Player player) {
            releaseHookAndClear(stack, serverLevel, player, false);
        } else {
            stack.set(ModDataComponents.BRACE_STATE.get(), BraceState.INITIAL);
        }
        return false;
    }



    @Override
    public void inventoryTick(ItemStack stack, ServerLevel level, Entity entity, @Nullable EquipmentSlot slot) {
        super.inventoryTick(stack, level, entity, slot);
        if (!(entity instanceof Player player)) {
            return;
        }

        BraceState state = stack.getOrDefault(ModDataComponents.BRACE_STATE.get(), BraceState.INITIAL);
        if (!state.isBracing() && state.hookedEntityId() == -1) {
            return;
        }

        boolean holding = slot == EquipmentSlot.MAINHAND || slot == EquipmentSlot.OFFHAND;
        boolean stillUsing = player.isUsingItem() && player.getUseItem() == stack;
        if (!player.isAlive() || !holding || !stillUsing) {
            releaseHookAndClear(stack, level, player, false);
        }
    }

    private void pushEntities(ServerLevel level, Player player, ItemStack stack) {
        Vec3 look = player.getLookAngle();
        Vec3 lookHorizontal = new Vec3(look.x, 0.0, look.z);
        if (lookHorizontal.lengthSqr() < 1.0E-4) {
            return;
        }
        lookHorizontal = lookHorizontal.normalize();

        AABB box = player.getBoundingBox().inflate(3.0, 2.0, 3.0);
        for (LivingEntity entity : level.getEntitiesOfClass(
                LivingEntity.class,
                box,
                entity -> entity != player && entity.isAlive() && !entity.isAlliedTo(player) && !isBoss(entity)
        )) {
            Vec3 toEntity = new Vec3(entity.getX() - player.getX(), 0.0, entity.getZ() - player.getZ());
            if (toEntity.lengthSqr() > PUSH_RANGE * PUSH_RANGE || toEntity.lengthSqr() < 1.0E-4) {
                continue;
            }
            double angle = Math.toDegrees(Math.acos(
                    Mth.clamp(toEntity.normalize().dot(lookHorizontal), -1.0, 1.0)
            ));
            if (angle > PUSH_ANGLE) {
                continue;
            }

            Vec3 push = new Vec3(-lookHorizontal.x, 0.0, -lookHorizontal.z);
            entity.knockback(PUSH_STRENGTH, push.x, push.z);
            entity.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 20, 0), player);
            stack.hurtAndBreak(1, level, player, item -> {
            });
        }
    }

    private void tryStartHook(ServerLevel level, Player player, ItemStack stack, BraceState state) {
        if (player.getDeltaMovement().horizontalDistance() < HOOK_SPEED_THRESHOLD) {
            return;
        }

        LivingEntity target = findHookTarget(level, player);
        if (target == null) {
            return;
        }

        long hookEndTime = level.getGameTime() + HOOK_DURATION_TICKS;
        stack.set(ModDataComponents.BRACE_STATE.get(), state.hookEntity(target.getId(), hookEndTime));
        stack.hurtAndBreak(HOOK_DURABILITY_COST, level, player, item -> {
        });
        player.setDeltaMovement(player.getDeltaMovement().add(player.getLookAngle().scale(0.12)));
    }

    @Nullable
    private LivingEntity findHookTarget(ServerLevel level, Player player) {
        Vec3 look = player.getLookAngle();
        Vec3 lookHorizontal = new Vec3(look.x, 0.0, look.z);
        if (lookHorizontal.lengthSqr() < 1.0E-4) {
            return null;
        }
        lookHorizontal = lookHorizontal.normalize();

        AABB box = player.getBoundingBox().inflate(4.0, 2.0, 4.0);
        for (LivingEntity entity : level.getEntitiesOfClass(
                LivingEntity.class,
                box,
                entity -> entity != player && entity.isAlive() && !entity.isAlliedTo(player) && !isBoss(entity)
        )) {
            Vec3 toEntity = new Vec3(entity.getX() - player.getX(), 0.0, entity.getZ() - player.getZ());
            if (toEntity.lengthSqr() > HOOK_RANGE * HOOK_RANGE || toEntity.lengthSqr() < 1.0E-4) {
                continue;
            }
            double angle = Math.toDegrees(Math.acos(
                    Mth.clamp(toEntity.normalize().dot(lookHorizontal), -1.0, 1.0)
            ));
            if (angle <= 30.0 && player.hasLineOfSight(entity)) {
                return entity;
            }
        }
        return null;
    }

    private void updateHook(ServerLevel level, Player player, ItemStack stack, BraceState state) {
        Entity entity = level.getEntity(state.hookedEntityId());
        if (!(entity instanceof LivingEntity hooked) || !hooked.isAlive() || hooked.level() != level) {
            releaseHookAndClear(stack, level, player, false);
            return;
        }

        if (level.getGameTime() >= state.hookEndTime() || player.distanceToSqr(hooked) > 100.0) {
            releaseHookAndClear(stack, level, player, true);
            return;
        }

        Vec3 look = player.getLookAngle();
        Vec3 horizontal = new Vec3(look.x, 0.0, look.z);
        if (horizontal.lengthSqr() < 1.0E-4) {
            horizontal = Vec3.ZERO;
        } else {
            horizontal = horizontal.normalize().scale(HOOK_ANCHOR_DISTANCE);
        }
        Vec3 anchor = new Vec3(player.getX() + horizontal.x, hooked.getY(), player.getZ() + horizontal.z);
        hooked.teleportTo(anchor.x, anchor.y, anchor.z);
        hooked.setDeltaMovement(Vec3.ZERO);
        hooked.setYRot(player.getYRot());
        hooked.setYHeadRot(player.getYRot());
        hooked.setYBodyRot(player.getYRot());
        hooked.setXRot(player.getXRot());
        if (hooked instanceof Mob mob) {
            mob.getNavigation().stop();
        }
    }

    private void releaseHookAndClear(ItemStack stack, ServerLevel level, Player player, boolean knockback) {
        BraceState state = stack.getOrDefault(ModDataComponents.BRACE_STATE.get(), BraceState.INITIAL);
        if (state.hookedEntityId() != -1
                && level.getEntity(state.hookedEntityId()) instanceof LivingEntity hooked
                && hooked.isAlive()
                && hooked.level() == level) {
            if (knockback) {
                Vec3 away = player.getLookAngle().scale(-1.0);
                hooked.knockback(0.9, away.x, away.z);
            }
        }
        stack.set(ModDataComponents.BRACE_STATE.get(), BraceState.INITIAL);
    }

    private static boolean isBoss(LivingEntity entity) {
        return entity instanceof EnderDragon || entity instanceof WitherBoss;
    }
}
