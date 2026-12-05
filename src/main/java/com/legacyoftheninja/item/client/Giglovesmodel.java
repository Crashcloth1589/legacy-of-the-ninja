package com.legacyoftheninja.item.client;

import com.legacyoftheninja.item.custom.Gigloves;
import com.legacyoftheninja.item.custom.Girope;
import com.legacyoftheninja.lotn;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class Giglovesmodel extends GeoModel<Gigloves> {
    @Override
    public ResourceLocation getModelResource(Gigloves animatable) {
        return new ResourceLocation(lotn.MOD_ID,"geo/headband_and_mask.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(Gigloves animatable) {
        return new ResourceLocation(lotn.MOD_ID,"textures/armor/headband_and_mask.png");
    }

    @Override
    public ResourceLocation getAnimationResource(Gigloves animatable) {
        return new ResourceLocation(lotn.MOD_ID,"animations/gi_armor.animation.json");
    }
}
