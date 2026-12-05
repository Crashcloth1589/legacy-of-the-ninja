package com.legacyoftheninja.item.custom;

import com.legacyoftheninja.item.ModArmorMaterials;
import com.legacyoftheninja.lotn;
import net.minecraft.world.item.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class moditems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, lotn.MOD_ID);

    public static final RegistryObject<Item> EMPTY_INK_WELL = ITEMS.register("empty_ink_well",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> INK_WELL_0 = ITEMS.register("ink_well_0",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> INK_WELL_1 = ITEMS.register("ink_well_1",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> INK_WELL_2 = ITEMS.register("ink_well_2",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> NINJA_HANDLE = ITEMS.register("ninja_handle",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> NINJA_FABRIC = ITEMS.register("ninja_fabric",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SPINJITZU_SCROLL = ITEMS.register("spinjitzu_scroll",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> GI_HOOD = ITEMS.register("gi_hood",
            () -> new GiAmorItem(ModArmorMaterials.GI, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> GI_HALF_MASK = ITEMS.register("gi_half_mask",
            () -> new GiAmorItemalt(ModArmorMaterials.GI, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> GI_TORSO = ITEMS.register("gi_torso",
            () -> new GiAmorItem(ModArmorMaterials.GI, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> GI_TORSO_SLEEVLESS = ITEMS.register("gi_torso_sleevless",
            () -> new GiAmorItemalt(ModArmorMaterials.GI, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> GI_PANTS = ITEMS.register("gi_pants",
            () -> new GiAmorItem(ModArmorMaterials.GI, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> GI_BOOTS = ITEMS.register("gi_boots",
            () -> new GiAmorItem(ModArmorMaterials.GI, ArmorItem.Type.BOOTS, new Item.Properties()));
    public static final RegistryObject<Item> HEADBAND_ICON = ITEMS.register("headband_icon",
            () -> new Giheadband(ModArmorMaterials.GI, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> ROPE_ICON = ITEMS.register("rope_icon",
            () -> new Girope(ModArmorMaterials.GI, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> GI_HALF_MASK_AND_BANDANA = ITEMS.register("gi_half_mask_and_bandana",
            () -> new Giheadbandmask(ModArmorMaterials.GI, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> GLOVES_ICON = ITEMS.register("gloves_icon",
            () -> new Gigloves(ModArmorMaterials.GI, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> GI_UNDERSHIRT_ICON = ITEMS.register("gi_undershirt_icon",
            () -> new Giundershirt(ModArmorMaterials.GI, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> BELT_ICON = ITEMS.register("belt_icon",
            () -> new Gibelt(ModArmorMaterials.GI, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> IRON_KATANA = ITEMS.register("iron_katana",
            () -> new SwordItem(Tiers.IRON,2,-2f, new Item.Properties()));
    public static final RegistryObject<Item> IRON_SCYTHE_3D = ITEMS.register("iron_scythe_3d",
            () -> new SwordItem(Tiers.IRON,3,-3f, new Item.Properties()));
    public static final RegistryObject<Item> IRON_SHURIKEN_3D = ITEMS.register("iron_shuriken_3d",
            () -> new IronShurikenItem((new Item.Properties().stacksTo(28))));





    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}
