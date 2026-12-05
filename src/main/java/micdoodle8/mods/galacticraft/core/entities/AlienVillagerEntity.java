/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.entities;

import micdoodle8.mods.galacticraft.core.GCItems;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.trading.MerchantOffers;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

/**
 * Peaceful lunar colony inhabitant offering space exploration trades.
 */
public class AlienVillagerEntity extends AbstractVillager implements IBreathableEntity {
    private int profession = -1;

    public AlienVillagerEntity(EntityType<? extends AbstractVillager> type, Level level) {
        super(type, level);
    }

    public void setProfession(int profession) {
        this.profession = Math.floorMod(profession, 3);
    }

    public int getProfession() {
        if (this.profession < 0) {
            this.profession = this.random.nextInt(3);
        }
        return this.profession;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20.0)
                .add(Attributes.MOVEMENT_SPEED, 0.5);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, 0.5));
        this.goalSelector.addGoal(3, new RandomLookAroundGoal(this));
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (this.isAlive() && !this.isTrading()) {
            if (!this.level().isClientSide) {
                this.getOffers();
                this.setTradingPlayer(player);
                this.openTradingScreen(player, this.getDisplayName(), 1);
            }
            return InteractionResult.sidedSuccess(this.level().isClientSide);
        }
        return super.mobInteract(player, hand);
    }

    @Override
    protected void updateTrades() {
        MerchantOffers list = this.getOffers();
        int prof = getProfession();
        switch (prof) {
            case 0 -> {
                // Colony Botanist & Provisioner
                list.add(new MerchantOffer(new ItemCost(GCItems.CHEESE_CURD.get(), 6 + this.random.nextInt(4)),
                        new ItemStack(Items.EMERALD, 1), 12, 2, 0.05F));
                list.add(new MerchantOffer(new ItemCost(Items.EMERALD, 2 + this.random.nextInt(2)),
                        new ItemStack(GCItems.DEHYDRATED_APPLE.get(), 4), 12, 2, 0.05F));
                list.add(new MerchantOffer(new ItemCost(Items.EMERALD, 3),
                        new ItemStack(GCItems.DEHYDRATED_CARROT.get(), 4), 12, 2, 0.05F));
                list.add(new MerchantOffer(new ItemCost(Items.EMERALD, 4),
                        new ItemStack(GCItems.CHEESEBURGER.get(), 2), 8, 4, 0.05F));
            }
            case 1 -> {
                // Oxygen Technician
                list.add(new MerchantOffer(new ItemCost(Items.EMERALD, 5 + this.random.nextInt(3)),
                        new ItemStack(GCItems.OXYGEN_MASK.get(), 1), 6, 4, 0.05F));
                list.add(new MerchantOffer(new ItemCost(Items.EMERALD, 7 + this.random.nextInt(3)),
                        new ItemStack(GCItems.OXYGEN_GEAR.get(), 1), 6, 4, 0.05F));
                list.add(new MerchantOffer(new ItemCost(Items.EMERALD, 9 + this.random.nextInt(4)),
                        new ItemStack(GCItems.OXYGEN_TANK_LIGHT.get(), 1), 4, 5, 0.05F));
                list.add(new MerchantOffer(new ItemCost(Items.EMERALD, 14),
                        new ItemStack(GCItems.OXYGEN_TANK_MEDIUM.get(), 1), 3, 6, 0.05F));
            }
            default -> {
                // Rocket Engineer
                list.add(new MerchantOffer(new ItemCost(GCItems.COMPRESSED_TIN.get(), 4),
                        new ItemStack(Items.EMERALD, 2), 12, 3, 0.05F));
                list.add(new MerchantOffer(new ItemCost(Items.EMERALD, 7 + this.random.nextInt(3)),
                        new ItemStack(GCItems.FUEL_CANISTER.get(), 1), 6, 5, 0.05F));
                list.add(new MerchantOffer(new ItemCost(Items.EMERALD, 10 + this.random.nextInt(4)),
                        new ItemStack(GCItems.HEAVY_PLATING_T1.get(), 2), 6, 8, 0.05F));
                list.add(new MerchantOffer(new ItemCost(Items.EMERALD, 16),
                        new ItemStack(GCItems.DUNGEON_FINDER.get(), 1), 2, 10, 0.05F));
            }
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("VillagerProfession", getProfession());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("VillagerProfession")) {
            setProfession(tag.getInt("VillagerProfession"));
        }
    }

    @Override
    protected void rewardTradeXp(MerchantOffer offer) {
        if (offer.shouldRewardExp()) {
            this.level().addFreshEntity(new net.minecraft.world.entity.ExperienceOrb(
                    this.level(), this.getX(), this.getY() + 0.5, this.getZ(), offer.getXp()));
        }
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel level, AgeableMob partner) {
        return null;
    }

    @Override
    public boolean showProgressBar() {
        return false;
    }
}
