package net.ntal.ntal.common.item.tools.special;

import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.Weapon;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.ExplosionDamageCalculator;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.ntal.ntal.common.entity.projectile.NitreBlastHammerEntity;
import net.ntal.ntal.init.component.data.NitreBlastHammerState;
import net.ntal.ntal.init.component.type.ModDataComponents;
import net.ntal.ntal.init.registry.ModEntities;

/**
 * 硝青爆破锤。
 * 近战累计 6 连击进入阴燃，阴燃状态每次命中触发小范围爆炸；右键可把锤子投掷出去并飞回。
 */
public class NitreBlastHammerItem extends Item {

    private static final float THROW_SPEED = 1.2F;
    private static final float MELEE_EXPLOSION_RADIUS = 1.8F;
    private static final float THROWN_EXPLOSION_RADIUS = 2.2F;

    public NitreBlastHammerItem(Properties properties) {
        super(properties
                .stacksTo(1)
                .durability(532)
                .component(ModDataComponents.NITRE_BLAST_HAMMER_STATE.get(), NitreBlastHammerState.INITIAL)
                .component(DataComponents.WEAPON, new Weapon(2, 0.0F))
                .attributes(ItemAttributeModifiers.builder()
                        .add(Attributes.ATTACK_DAMAGE,
                                new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, 5.0, AttributeModifier.Operation.ADD_VALUE),
                                EquipmentSlotGroup.MAINHAND)
                        .add(Attributes.ATTACK_SPEED,
                                new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, -2.8, AttributeModifier.Operation.ADD_VALUE),
                                EquipmentSlotGroup.MAINHAND)
                        .build()));
    }

    @Override
    public void hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        super.hurtEnemy(stack, target, attacker);
        if (attacker.level().isClientSide()) {
            return;
        }
        handleAttack(stack, attacker, target);
    }

    private void handleAttack(ItemStack stack, LivingEntity attacker, LivingEntity target) {
        NitreBlastHammerState state = stack.getOrDefault(
                ModDataComponents.NITRE_BLAST_HAMMER_STATE.get(),
                NitreBlastHammerState.INITIAL
        );
        long gameTime = attacker.level().getGameTime();

        if (state.isSmolderExpired(gameTime)) {
            state = state.reset(gameTime);
        }
        if (state.shouldResetCombo(gameTime)) {
            state = state.reset(gameTime);
        }

        if (state.smoldering()) {
            if (attacker.level() instanceof ServerLevel serverLevel) {
                performSafeExplosion(serverLevel, target.position(), attacker, attacker, MELEE_EXPLOSION_RADIUS);
                target.knockback(1.6, target.getX() - attacker.getX(), target.getZ() - attacker.getZ());
            }
            state = state.incrementSmolderAttack(gameTime);
        } else {
            state = state.incrementCombo(gameTime);
        }

        stack.set(ModDataComponents.NITRE_BLAST_HAMMER_STATE.get(), state);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        NitreBlastHammerState state = stack.getOrDefault(
                ModDataComponents.NITRE_BLAST_HAMMER_STATE.get(),
                NitreBlastHammerState.INITIAL
        );
        if (level.isClientSide()) {
            return state.smoldering() ? InteractionResult.SUCCESS : InteractionResult.PASS;
        }

        if (!state.smoldering() || !(level instanceof ServerLevel serverLevel)) {
            return InteractionResult.PASS;
        }

        NitreBlastHammerEntity projectile = new NitreBlastHammerEntity(ModEntities.NITRE_BLAST_HAMMER.get(), level);
        projectile.setOwner(player);
        projectile.setPos(player.getX(), player.getEyeY() - 0.2, player.getZ());
        projectile.setThrowOrigin(player.position());
        projectile.setThrowDirection(player.getLookAngle());
        projectile.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, THROW_SPEED, 1.0F);

        state = state.reset(level.getGameTime());
        stack.set(ModDataComponents.NITRE_BLAST_HAMMER_STATE.get(), state);
        projectile.setThrownItem(stack.copy());
        if (!serverLevel.addFreshEntity(projectile)) {
            return InteractionResult.FAIL;
        }
        player.setItemInHand(hand, ItemStack.EMPTY);

        level.playSound(
                null,
                player.getX(),
                player.getY(),
                player.getZ(),
                SoundEvents.TRIDENT_THROW,
                SoundSource.PLAYERS,
                1.0F,
                0.9F
        );
        return InteractionResult.SUCCESS;
    }

    /**
     * 无方块破坏、不会伤害使用者的爆炸辅助方法。
     */
    public static void performSafeExplosion(
            ServerLevel level,
            Vec3 center,
            Entity source,
            Entity excluded,
            float radius
    ) {
        ExplosionDamageCalculator calculator = new ExplosionDamageCalculator() {
            @Override
            public boolean shouldDamageEntity(Explosion explosion, Entity entity) {
                return entity != excluded && entity != source;
            }

            @Override
            public float getKnockbackMultiplier(Entity entity) {
                return entity == excluded || entity == source ? 0.0F : 1.0F;
            }
        };

        level.explode(
                source,
                Explosion.getDefaultDamageSource(level, source),
                calculator,
                center.x(),
                center.y(),
                center.z(),
                radius,
                false,
                Level.ExplosionInteraction.NONE
        );

        for (LivingEntity entity : level.getEntitiesOfClass(
                LivingEntity.class,
                AABB.ofSize(center, radius * 3.0, radius * 3.0, radius * 3.0),
                entity -> entity.isAlive() && entity != excluded && entity != source
        )) {
            Vec3 away = entity.position().subtract(center);
            double distanceSqr = away.lengthSqr();
            if (distanceSqr > 1.0E-4 && distanceSqr < radius * radius) {
                entity.knockback(0.5F, away.x, away.z);
            }
        }
    }
}
