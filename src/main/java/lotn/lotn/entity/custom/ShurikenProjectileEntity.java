package lotn.lotn.entity.custom;

import lotn.lotn.entity.ModEntities;
import lotn.lotn.item.custom.moditems;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

public class ShurikenProjectileEntity extends ThrowableItemProjectile {
    private BlockState lastState;
    private boolean inGround;

    public ShurikenProjectileEntity(EntityType<? extends ThrowableItemProjectile> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    public ShurikenProjectileEntity(Level pLevel) {
        super(ModEntities.SHURIKEN_PROJECTILE_ENTITY.get(), pLevel);
    }

    public ShurikenProjectileEntity(Level pLevel, LivingEntity livingEntity) {
        super(ModEntities.SHURIKEN_PROJECTILE_ENTITY.get(), livingEntity ,pLevel);
    }

    @Override
    protected Item getDefaultItem() {
        return moditems.IRON_SHURIKEN_3D.get();
    }

    @Override
    protected void onHitBlock(BlockHitResult pResult) {
        this.lastState = this.level().getBlockState(pResult.getBlockPos());
        super.onHitBlock(pResult);
        Vec3 vec3 = pResult.getLocation().subtract(this.getX(), this.getY(), this.getZ());
        this.setDeltaMovement(vec3);
        Vec3 vec31 = vec3.normalize().scale((double)0.05F);
        this.setPosRaw(this.getX() - vec31.x, this.getY() - vec31.y, this.getZ() - vec31.z);
        this.playSound(this.getHitGroundSoundEvent(), 1.0F, 1.2F / (this.random.nextFloat() * 0.2F + 0.9F));
        this.inGround = true;
        this.setSoundEvent(SoundEvents.ARROW_HIT);
    }

    private void setSoundEvent(SoundEvent arrowHit) {
    }

    private SoundEvent getHitGroundSoundEvent() {
        return null;
    }

    @Override
    protected void onHitEntity(EntityHitResult pResult) {
        super.onHitEntity(pResult);
        pResult.getEntity().hurt(this.damageSources().thrown(this, this.getOwner()), 4.0F);
    }
}


