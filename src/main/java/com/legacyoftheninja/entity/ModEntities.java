package com.legacyoftheninja.entity;

import com.legacyoftheninja.entity.custom.IronShurikenProjectileEntity;
import com.legacyoftheninja.lotn;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, lotn.MOD_ID);

    public static final RegistryObject<EntityType<IronShurikenProjectileEntity>> IRON_SHURIKEN_PROJECTILE_ENTITY =
            ENTITY_TYPES.register("iron_shuriken_projectile_entity", () -> EntityType.Builder.<IronShurikenProjectileEntity>of(IronShurikenProjectileEntity::new, MobCategory.MISC)
                    .sized(0.5f,0.5f).build("iron_shuriken_projectile_entity"));


    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
