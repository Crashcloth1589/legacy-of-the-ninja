package com.legacyoftheninja.item.client;

import com.legacyoftheninja.item.custom.Gibelt;
import com.legacyoftheninja.item.custom.Giundershirt;
import com.legacyoftheninja.lotn;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class Gibeltmodel extends GeoModel<Gibelt> {
    @Override
    public ResourceLocation getModelResource(Gibelt animatable) {
        return new ResourceLocation(lotn.MOD_ID,"geo/gi_belt.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(Gibelt animatable) {
        return new ResourceLocation(lotn.MOD_ID,"textures/armor/belt.png");
    }

    @Override
    public ResourceLocation getAnimationResource(Gibelt animatable) {
        return new ResourceLocation(lotn.MOD_ID,"animations/gi_armor.animation.json");
    }
}
