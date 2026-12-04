/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.planets.venus.entities;

import micdoodle8.mods.galacticraft.core.entities.IBreathableEntity;
import micdoodle8.mods.galacticraft.planets.venus.VenusEntities;
import micdoodle8.mods.galacticraft.planets.venus.VenusItems;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Tier 3 Venus Dungeon Boss: Spider Queen (150 HP, purple boss bar, web shots, Juicer summons, drops Tier 3 Key).
 */
public class SpiderQueenEntity extends Monster implements IBreathableEntity {
    private final ServerBossEvent bossEvent = new ServerBossEvent(
            this.getDisplayName(), BossEvent.BossBarColor.PURPLE, BossEvent.BossBarOverlay.PROGRESS);

    private int webCooldown = 50;
    private boolean spawnedPhase1Minions = false;
    private boolean spawnedPhase2Minions = false;

    public SpiderQueenEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.xpReward = 120;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 150.0)
                .add(Attributes.ATTACK_DAMAGE, 9.0)
                .add(Attributes.MOVEMENT_SPEED, 0.30)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.7)
                .add(Attributes.FOLLOW_RANGE, 32.0);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.05, false));
        this.goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, 0.8));
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 12.0F));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        this.bossEvent.addPlayer(player);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        this.bossEvent.removePlayer(player);
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        this.bossEvent.setProgress(this.getHealth() / this.getMaxHealth());

        if (!this.spawnedPhase1Minions && this.getHealth() <= this.getMaxHealth() * 0.66F) {
            this.spawnedPhase1Minions = true;
            this.summonJuicers(2);
        }
        if (!this.spawnedPhase2Minions && this.getHealth() <= this.getMaxHealth() * 0.33F) {
            this.spawnedPhase2Minions = true;
            this.summonJuicers(3);
        }

        LivingEntity target = this.getTarget();
        if (target != null && this.hasLineOfSight(target) && --this.webCooldown <= 0) {
            this.webCooldown = 60;
            WebShotEntity shot = new WebShotEntity(VenusEntities.WEB_SHOT.get(), this.level());
            shot.setOwner(this);
            shot.setPos(this.getX(), this.getEyeY() - 0.1, this.getZ());
            Vec3 dir = target.position().add(0.0, target.getBbHeight() * 0.5, 0.0)
                    .subtract(shot.position()).normalize();
            shot.shoot(dir.x, dir.y, dir.z, 1.35F, 1.0F);
            this.level().addFreshEntity(shot);
        }
    }

    private void summonJuicers(int count) {
        if (!(this.level() instanceof ServerLevel sl)) {
            return;
        }
        for (int i = 0; i < count; i++) {
            JuicerEntity juicer = VenusEntities.JUICER.get().create(sl);
            if (juicer != null) {
                double ox = (this.random.nextDouble() - 0.5) * 4.0;
                double oz = (this.random.nextDouble() - 0.5) * 4.0;
                juicer.moveTo(this.getX() + ox, this.getY() + 0.5, this.getZ() + oz, this.getYRot(), 0.0F);
                sl.addFreshEntity(juicer);
            }
        }
    }

    @Override
    protected void dropCustomDeathLoot(ServerLevel level, DamageSource source, boolean recentlyHit) {
        super.dropCustomDeathLoot(level, source, recentlyHit);
        this.spawnAtLocation(new ItemStack(VenusItems.DUNGEON_KEY_T3.get()));
    }
}
