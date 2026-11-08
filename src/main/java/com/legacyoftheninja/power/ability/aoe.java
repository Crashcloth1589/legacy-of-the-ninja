package com.legacyoftheninja.power.ability;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.threetag.palladium.entity.SuitStand;
import net.threetag.palladium.power.IPowerHolder;
import net.threetag.palladium.power.ability.Ability;
import net.threetag.palladium.power.ability.AbilityInstance;
import net.threetag.palladium.util.icon.ItemIcon;
import net.threetag.palladium.util.property.*;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class aoe extends Ability {

    public static final PalladiumProperty<Float> RADIUS = new FloatProperty("radius").configurable("Radius in which surrounding entities will be damaged");
    public static final PalladiumProperty<Float> DAMAGE = new FloatProperty("damage").configurable("Damage the ability will deal");
    public static final PalladiumProperty<Integer> FIRE_SECONDS = new IntegerProperty("fire_seconds").configurable("How many seconds the entity should be on fire");
    public static final PalladiumProperty<Float> KNOCKBACK = new FloatProperty("knockback").configurable("Knockback the ability will deal");
    public static final PalladiumProperty<Float> VERTICAL_KNOCKBACK = new FloatProperty("vertical_knockback").configurable("Vertical Knockback the ability will deal");
    public static final PalladiumProperty<ResourceLocation> EFFECT = new ResourceLocationProperty("effect").configurable("Effect name, keep null if no effect");
    public static final PalladiumProperty<Integer> EFFECT_SECONDS = new IntegerProperty("effect_seconds").configurable("Effect seconds, if effect is null this has no effect");
    public static final PalladiumProperty<Integer> EFFECT_AMPLIFIER = new IntegerProperty("effect_amplifier").configurable("Effect amplifier, if effect is null this has no effect");
    public static final PalladiumProperty<String> TAG_EXCLUSION = new StringProperty("tag_ex").configurable("Tag that excludes entities if desired");
    public static final PalladiumProperty<ResourceLocation> DAMAGE_TYPE = new ResourceLocationProperty("damage_type").configurable("Type of damage");

    public aoe() {
        this.withProperty(ICON, new ItemIcon(Items.BLAZE_ROD));
        this.withProperty(RADIUS, 10.0f);
        this.withProperty(DAMAGE, 3.0f);
        this.withProperty(FIRE_SECONDS, 0);
        this.withProperty(KNOCKBACK, 0.0f);
        this.withProperty(VERTICAL_KNOCKBACK, 0.0f);
        this.withProperty(EFFECT, null);
        this.withProperty(EFFECT_SECONDS, 0);
        this.withProperty(EFFECT_AMPLIFIER, 0);
        this.withProperty(TAG_EXCLUSION, "exclusion_tag");
        this.withProperty(DAMAGE_TYPE, null);
    }

    @Override
    public void tick(LivingEntity entity, AbilityInstance entry, IPowerHolder holder, boolean enabled) {
        if (enabled && !entity.level().isClientSide) {
            float radius = entry.getProperty(RADIUS);
            float damage = entry.getProperty(DAMAGE);
            int fireSeconds = entry.getProperty(FIRE_SECONDS);
            float knockbackStrength = entry.getProperty(KNOCKBACK);
            float verticalKnockbackStrength = entry.getProperty(VERTICAL_KNOCKBACK);
            ResourceLocation effectName = entry.getProperty(EFFECT);
            int effectSeconds = entry.getProperty(EFFECT_SECONDS);
            int effectAmplifier = entry.getProperty(EFFECT_AMPLIFIER);
            String tagExclusion = entry.getProperty(TAG_EXCLUSION);

            AABB box = entity.getBoundingBox().inflate(radius);
            List<Entity> targets = entity.level().getEntities(entity, box);
            for (Entity target : targets) {
                if (target != entity && target instanceof LivingEntity livingTarget && !excludedEntityTypes(livingTarget)
                        && !target.getTags().contains(tagExclusion)) {
                    if (damage > 0.0f) {
                        var customType = entry.getProperty(DAMAGE_TYPE);
                        ResourceKey<DamageType> typeKey = (customType != null)
                                ? ResourceKey.create(Registries.DAMAGE_TYPE, customType)
                                : DamageTypes.PLAYER_ATTACK;
                        DamageSource damageSrc = source(entity.level(), typeKey, entity);
                        livingTarget.hurt(damageSrc, damage);
                    }

                    if (fireSeconds > 0) {
                        livingTarget.setSecondsOnFire(fireSeconds);
                    }

                    if (knockbackStrength > 0.0f || verticalKnockbackStrength > 0.0f) {
                        this.applyKnockback(entity, livingTarget, knockbackStrength, verticalKnockbackStrength);
                    }

                    if (effectName != null) {
                        MobEffect mobEffect = BuiltInRegistries.MOB_EFFECT.get(effectName);
                        if (mobEffect != null) {
                            livingTarget.addEffect((new MobEffectInstance(mobEffect, effectSeconds * 20, effectAmplifier, true, true, true)));
                        }
                    }
                }
            }
        }
    }

    @Override
    public String getDocumentationDescription() {
        return "AOE ability that allows for Damage, fire seconds, knockback & effects.";
    }

    public static DamageSource source(Level level, ResourceKey<DamageType> key, @Nullable Entity attacker) {
        Holder<DamageType> holder = level.registryAccess()
                .registryOrThrow(Registries.DAMAGE_TYPE)
                .getHolderOrThrow(key);

        return new DamageSource(holder, attacker, attacker);
    }

    private void applyKnockback(Entity entity, LivingEntity target, double strength, double vertical) {
        double dx = target.getX() - entity.getX();
        double dz = target.getZ() - entity.getZ();
        double distance = Math.sqrt(dx * dx + dz * dz);

        if (distance > 0) {
            double multiplier = strength / distance;
            target.setDeltaMovement(new Vec3(
                    dx * multiplier,
                    vertical,
                    dz * multiplier
            ));
        }

        if (target instanceof ServerPlayer player) {
            player.connection.send(new ClientboundSetEntityMotionPacket(target));
        }
    }

    public static boolean excludedEntityTypes(Entity entity) {
        return (entity instanceof ItemEntity ||
                entity instanceof ItemFrame ||
                entity instanceof ArmorStand ||
                entity instanceof SuitStand);
    }
}
