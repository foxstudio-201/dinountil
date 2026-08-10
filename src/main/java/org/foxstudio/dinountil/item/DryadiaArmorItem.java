package org.foxstudio.dinountil.item;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import org.foxstudio.dinountil.DinoUntil;

/**
 * ArmorItem tùy biến cho giáp Dryadia — override getArmorTexture (Forge hook)
 * để vanilla tìm đúng texture layer trong namespace dinountil.
 * Mặc định vanilla hardcode namespace minecraft.
 */
public class DryadiaArmorItem extends ArmorItem {

    public DryadiaArmorItem(ArmorMaterial material, Type type, Properties properties) {
        super(material, type, properties);
    }

    // getArmorTexture là default method từ IForgeItem (Forge hook)
    public String getArmorTexture(ItemStack stack, Entity entity,
                                  EquipmentSlot slot, String type) {
        int idx = slot == EquipmentSlot.LEGS ? 2 : 1;
        return new ResourceLocation(DinoUntil.MODID, "textures/armor/dryadia_layer_" + idx + ".png").toString();
    }
}