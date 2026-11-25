package com.legacyoftheninja.item.client;

import com.legacyoftheninja.item.custom.GiAmorItem;
import com.legacyoftheninja.item.custom.GiAmorItemalt;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.DyeableLeatherItem;
import org.jetbrains.annotations.NotNull;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.core.object.Color;
import software.bernie.geckolib.renderer.DyeableGeoArmorRenderer;

public class GiArmorRendereralt extends DyeableGeoArmorRenderer<GiAmorItemalt> {

    public GiArmorRendereralt() {
        super(new GiArmorModelalt());
    }

    @Override
    protected boolean isBoneDyeable(GeoBone bone) {return true;}



    @Override
    protected @NotNull Color getColorForBone(GeoBone bone) {
        if (this.currentStack.getItem() instanceof DyeableLeatherItem dyeableItem) {
            int colorInt = dyeableItem.hasCustomColor(this.currentStack)
                    ? dyeableItem.getColor(this.currentStack)
                    : 0xFFFFFF; // White default
            return Color.ofOpaque(colorInt);
        }
        return Color.WHITE;
    }

    @Override
    public void setupAnim(Entity pEntity, float pLimbSwing, float pLimbSwingAmount, float pAgeInTicks, float pNetHeadYaw, float pHeadPitch) {

    }
}

