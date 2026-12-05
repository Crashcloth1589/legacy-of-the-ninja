package com.legacyoftheninja.datagen;

import com.legacyoftheninja.lotn;
import com.legacyoftheninja.item.custom.moditems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, lotn.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        simpleItem(moditems.EMPTY_INK_WELL);
        simpleItem(moditems.INK_WELL_0);
        simpleItem(moditems.INK_WELL_1);
        simpleItem(moditems.INK_WELL_2);
        simpleItem(moditems.NINJA_HANDLE);
        simpleItem(moditems.NINJA_FABRIC);
        simpleItem(moditems.GI_HOOD);
        simpleItem(moditems.GI_TORSO);
        simpleItem(moditems.GI_PANTS);
        simpleItem(moditems.GI_BOOTS);
        simpleItem(moditems.SPINJITZU_SCROLL);
        simpleItem(moditems.GI_HALF_MASK);
        simpleItem(moditems.GI_TORSO_SLEEVLESS);
        simpleItem(moditems.HEADBAND_ICON);
        simpleItem(moditems.ROPE_ICON);
        simpleItem(moditems.GI_HALF_MASK_AND_BANDANA);
        simpleItem(moditems.GI_UNDERSHIRT_ICON);
        simpleItem(moditems.GLOVES_ICON);
        simpleItem(moditems.BELT_ICON);
    }

    private ItemModelBuilder simpleItem(RegistryObject<Item> item) {
        return withExistingParent(item.getId().getPath(),
                new ResourceLocation("item/generated")).texture("layer0",
                new ResourceLocation(lotn.MOD_ID,"item/" + item.getId().getPath()));
    }
}
