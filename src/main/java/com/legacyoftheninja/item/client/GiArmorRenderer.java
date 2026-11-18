package com.legacyoftheninja.item.client;

import com.legacyoftheninja.item.custom.GiAmorItem;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

public class GiArmorRenderer extends GeoArmorRenderer<GiAmorItem> {
    public GiArmorRenderer() {
        super(new GiArmorModel());
    }
}
