package com.legacyoftheninja.item.client;

import com.legacyoftheninja.item.custom.Giheadband;
import com.legacyoftheninja.item.custom.Giheadbandmask;
import com.legacyoftheninja.lotn;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class Giheadbandmaskmodel extends GeoModel<Giheadbandmask> {
    @Override
    public ResourceLocation getModelResource(Giheadbandmask animatable) {
        return new ResourceLocation(lotn.MOD_ID,"geo/headband_and_mask.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(Giheadbandmask animatable) {
        return new ResourceLocation(lotn.MOD_ID,"textures/armor/headband_and_mask.png");
    }

    @Override
    public ResourceLocation getAnimationResource(Giheadbandmask animatable) {
        return new ResourceLocation(lotn.MOD_ID,"animations/gi_armor.animation.json");
    }
}
