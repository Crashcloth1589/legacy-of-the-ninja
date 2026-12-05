package com.legacyoftheninja.item.client;

import com.legacyoftheninja.item.custom.Girope;
import com.legacyoftheninja.item.custom.Giundershirt;
import com.legacyoftheninja.lotn;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class Giundershirtmodel extends GeoModel<Giundershirt> {
    @Override
    public ResourceLocation getModelResource(Giundershirt animatable) {
        return new ResourceLocation(lotn.MOD_ID,"geo/under_shirt.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(Giundershirt animatable) {
        return new ResourceLocation(lotn.MOD_ID,"textures/armor/under_shirt.png");
    }

    @Override
    public ResourceLocation getAnimationResource(Giundershirt animatable) {
        return new ResourceLocation(lotn.MOD_ID,"animations/gi_armor.animation.json");
    }
}
