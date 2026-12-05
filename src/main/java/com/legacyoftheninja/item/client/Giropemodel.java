package com.legacyoftheninja.item.client;

import com.legacyoftheninja.item.custom.Giheadband;
import com.legacyoftheninja.item.custom.Girope;
import com.legacyoftheninja.lotn;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class Giropemodel extends GeoModel<Girope> {
    @Override
    public ResourceLocation getModelResource(Girope animatable) {
        return new ResourceLocation(lotn.MOD_ID,"geo/headband_and_rope.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(Girope animatable) {
        return new ResourceLocation(lotn.MOD_ID,"textures/armor/headband_and_rope.png");
    }

    @Override
    public ResourceLocation getAnimationResource(Girope animatable) {
        return new ResourceLocation(lotn.MOD_ID,"animations/gi_armor.animation.json");
    }
}
