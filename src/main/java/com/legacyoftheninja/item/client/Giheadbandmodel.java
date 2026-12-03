package com.legacyoftheninja.item.client;

import com.legacyoftheninja.item.custom.Giheadband;
import com.legacyoftheninja.lotn;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class Giheadbandmodel extends GeoModel<Giheadband> {
    @Override
    public ResourceLocation getModelResource(Giheadband animatable) {
        return new ResourceLocation(lotn.MOD_ID,"geo/headband_and_rope.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(Giheadband animatable) {
        return new ResourceLocation(lotn.MOD_ID,"textures/armor/headband_and_rope.png");
    }

    @Override
    public ResourceLocation getAnimationResource(Giheadband animatable) {
        return new ResourceLocation(lotn.MOD_ID,"animations/gi_armor.animation.json");
    }
}
