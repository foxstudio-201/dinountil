package org.foxstudio.dinountil.client;

import net.minecraft.resources.ResourceLocation;
import org.foxstudio.dinountil.DinoUntil;
import org.foxstudio.dinountil.item.DryadiaHelmetItem;
import software.bernie.geckolib.model.GeoModel;

/**
 * GeckoLib model cho mũ giáp Dryadia.
 */
public class DryadiaHatModel extends GeoModel<DryadiaHelmetItem> {
    private static final ResourceLocation MODEL =
            new ResourceLocation(DinoUntil.MODID, "geo/hatdryadia.geo.json");
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(DinoUntil.MODID, "item/dryadia/hat_0");

    @Override
    public ResourceLocation getModelResource(DryadiaHelmetItem animatable) {
        return MODEL;
    }

    @Override
    public ResourceLocation getTextureResource(DryadiaHelmetItem animatable) {
        return TEXTURE;
    }

    @Override
    public ResourceLocation getAnimationResource(DryadiaHelmetItem animatable) {
        return null;
    }
}