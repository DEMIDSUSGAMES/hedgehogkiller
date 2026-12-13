package com.hedgehogkiller;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;

/** Ежиная булава: кровотечение + разлёт колючек по врагам рядом. */
public class HedgehogMaceItem extends Item {

    public HedgehogMaceItem(Item.Properties properties) {
        super(properties);
    }

    @Override
    public void postHurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (!(target.level() instanceof ServerLevel level)) {
            return;
        }

        // кровотечение на цель
        target.addEffect(new MobEffectInstance(ModContent.BLEEDING, 100, 0), attacker);

        // разлёт колючек: бьёт только враждебных мобов рядом
        AABB area = target.getBoundingBox().inflate(3.0);
        for (LivingEntity other : level.getEntitiesOfClass(LivingEntity.class, area,
                e -> e != attacker && e != target && e.isAlive() && e instanceof Enemy)) {
            other.hurtServer(level, level.damageSources().thorns(attacker), 4.0f);
            other.addEffect(new MobEffectInstance(ModContent.BLEEDING, 60, 0), attacker);
        }

        level.sendParticles(ParticleTypes.CRIT,
                target.getX(), target.getY(0.5), target.getZ(),
                25, 0.6, 0.4, 0.6, 0.35);
        level.playSound(null, target.blockPosition(), SoundEvents.ARROW_HIT, SoundSource.PLAYERS, 1.0f, 0.7f);
    }
}
