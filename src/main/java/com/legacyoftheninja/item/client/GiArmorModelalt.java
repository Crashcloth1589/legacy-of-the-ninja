package com.legacyoftheninja.item.client;

import com.legacyoftheninja.item.custom.GiAmorItem;
import com.legacyoftheninja.item.custom.GiAmorItemalt;
import com.legacyoftheninja.lotn;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class GiArmorModelalt extends GeoModel<GiAmorItemalt> {
    @Override
    public ResourceLocation getModelResource(GiAmorItemalt animatable) {
        return new ResourceLocation(lotn.MOD_ID,"geo/gi.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(GiAmorItemalt animatable) {
        return new ResourceLocation(lotn.MOD_ID,"textures/armor/gi_alt.png");
    }

    @Override
    public ResourceLocation getAnimationResource(GiAmorItemalt animatable) {
        return new ResourceLocation(lotn.MOD_ID,"animations/gi_armor.animation.json");
    }
}
