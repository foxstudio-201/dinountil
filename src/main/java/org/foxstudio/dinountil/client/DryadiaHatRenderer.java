package org.foxstudio.dinountil.client;

import net.minecraft.resources.ResourceLocation;
import org.foxstudio.dinountil.DinoUntil;
import org.foxstudio.dinountil.item.DryadiaHelmetItem;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

/**
 * GeoArmorRenderer cho mũ giáp Dryadia — render model 3D trên đầu player.
 */
public class DryadiaHatRenderer extends GeoArmorRenderer<DryadiaHelmetItem> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(DinoUntil.MODID, "item/dryadia/hat_0");

    public DryadiaHatRenderer() {
        super(new DryadiaHatModel());
    }

    @Override
    public ResourceLocation getTextureLocation(DryadiaHelmetItem animatable) {
        return TEXTURE;
    }
}