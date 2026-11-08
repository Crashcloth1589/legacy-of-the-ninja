package com.legacyoftheninja.entity.custom;

import com.legacyoftheninja.entity.ModEntities;
import com.legacyoftheninja.item.custom.moditems;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

public class IronShurikenProjectileEntity extends ThrowableItemProjectile {
    private BlockState lastState;
    private boolean inGround;
    private int shakeTime;
    private boolean dealtDamage;
    private ItemStack shurikenItem;

    public IronShurikenProjectileEntity(EntityType<? extends ThrowableItemProjectile> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    public IronShurikenProjectileEntity(Level pLevel) {
        super(ModEntities.IRON_SHURIKEN_PROJECTILE_ENTITY.get(), pLevel);
    }

    public IronShurikenProjectileEntity(Level pLevel, LivingEntity livingEntity) {
        super(ModEntities.IRON_SHURIKEN_PROJECTILE_ENTITY.get(), livingEntity, pLevel);
    }

    @Override
    protected Item getDefaultItem() {
        return moditems.IRON_SHURIKEN_3D.get();
    }


    @Override
    protected void onHitBlock(BlockHitResult pResult) {
    super.onHitBlock(pResult);

        if (!this.level().isClientSide) {
            // 50% chance to drop the item (change 0.5F to your desired drop rate)
            if (this.random.nextFloat() < 0.8F) {
                this.spawnAtLocation(this.getItem());
            }
            this.discard();
        }

    }


    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        Entity target = result.getEntity();

        if (target == this.getOwner() && this.tickCount < 5) {
            return;
        }

        target.hurt(this.damageSources().thrown(this, this.getOwner()), 6.0f);

        Vec3 bounceDir = this.position().subtract(target.position().add(0, target.getBbHeight() / 2.0, 0)).normalize();

        double speed = this.getDeltaMovement().length() * 0.05;
        this.setDeltaMovement(bounceDir.scale(speed));

        this.hasImpulse = true;
    }
}





