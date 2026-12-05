package com.legacyoftheninja.item.custom;

import com.legacyoftheninja.lotn;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, lotn.MOD_ID);


    public static final RegistryObject<CreativeModeTab> LOTN = CREATIVE_MODE_TABS.register("net",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(moditems.INK_WELL_0.get()))
                    .title(Component.translatable("creativetab.lotn"))
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(moditems.NINJA_HANDLE.get());
                        pOutput.accept(moditems.NINJA_FABRIC.get());
                        pOutput.accept(moditems.EMPTY_INK_WELL.get());
                        pOutput.accept(moditems.INK_WELL_0.get());
                        pOutput.accept(moditems.INK_WELL_1.get());
                        pOutput.accept(moditems.INK_WELL_2.get());
                        pOutput.accept(moditems.SPINJITZU_SCROLL.get());
                        pOutput.accept(moditems.IRON_KATANA.get());
                        pOutput.accept(moditems.IRON_SCYTHE_3D.get());
                        pOutput.accept(moditems.IRON_SHURIKEN_3D.get());
                        pOutput.accept(moditems.GI_HOOD.get());
                        pOutput.accept(moditems.GI_HALF_MASK.get());
                        pOutput.accept(moditems.GI_TORSO.get());
                        pOutput.accept(moditems.GI_TORSO_SLEEVLESS.get());
                        pOutput.accept(moditems.GI_PANTS.get());
                        pOutput.accept(moditems.GI_BOOTS.get());
                        pOutput.accept(moditems.HEADBAND_ICON.get());
                        pOutput.accept(moditems.GI_HALF_MASK_AND_BANDANA.get());
                        pOutput.accept(moditems.GI_UNDERSHIRT_ICON.get());
                        pOutput.accept(moditems.ROPE_ICON.get());
                        pOutput.accept(moditems.GLOVES_ICON.get());
                        pOutput.accept(moditems.BELT_ICON.get());
                    })
                    .build());


    public static void register(IEventBus eventBus) {
    CREATIVE_MODE_TABS.register(eventBus);
    }
}
