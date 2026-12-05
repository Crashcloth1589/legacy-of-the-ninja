package com.legacyoftheninja.item.client;

import com.legacyoftheninja.item.custom.Gibelt;
import com.legacyoftheninja.item.custom.Giundershirt;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.DyeableLeatherItem;
import org.jetbrains.annotations.NotNull;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.core.object.Color;
import software.bernie.geckolib.renderer.DyeableGeoArmorRenderer;

public class GibeltRenderer extends DyeableGeoArmorRenderer<Gibelt> {

    public GibeltRenderer() {
        super(new Gibeltmodel());
    }

    @Override
    protected boolean isBoneDyeable(GeoBone bone) {
        return true;}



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

