package com.legacyoftheninja.item.client;

import com.legacyoftheninja.item.custom.GiAmorItem;
import com.legacyoftheninja.lotn;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class GiArmorModel extends GeoModel<GiAmorItem> {
    @Override
    public ResourceLocation getModelResource(GiAmorItem animatable) {
        return new ResourceLocation(lotn.MOD_ID,"geo/gi.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(GiAmorItem animatable) {
        return new ResourceLocation(lotn.MOD_ID,"textures/armor/gi.png");
    }

    @Override
    public ResourceLocation getAnimationResource(GiAmorItem animatable) {
        return new ResourceLocation(lotn.MOD_ID,"animations/gi_armor.animation.json");
    }
}
