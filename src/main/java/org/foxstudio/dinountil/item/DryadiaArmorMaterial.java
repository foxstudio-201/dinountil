package org.foxstudio.dinountil.item;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.util.Lazy;

import java.util.function.Supplier;

/**
 * Armor material cho giáp Dryadia.
 */
public enum DryadiaArmorMaterial implements ArmorMaterial {
    DRYADIA("dryadia", 33, new int[]{3, 6, 8, 3}, 15,
            SoundEvents.ARMOR_EQUIP_GENERIC, 2.0F, 0.0F,
            () -> Ingredient.of(Items.DIAMOND));

    private static final int[] HEALTH_PER_SLOT = new int[]{13, 15, 16, 11};
    private final String name;
    private final int durabilityMultiplier;
    private final int[] slotProtections;
    private final int enchantmentValue;
    private final SoundEvent sound;
    private final float toughness;
    private final float knockbackResistance;
    private final Lazy<Ingredient> repairIngredient;

    DryadiaArmorMaterial(String name, int durabilityMultiplier, int[] slotProtections,
                         int enchantmentValue, SoundEvent sound, float toughness,
                         float knockbackResistance, Supplier<Ingredient> repairIngredient) {
        this.name = name;
        this.durabilityMultiplier = durabilityMultiplier;
        this.slotProtections = slotProtections;
        this.enchantmentValue = enchantmentValue;
        this.sound = sound;
        this.toughness = toughness;
        this.knockbackResistance = knockbackResistance;
        this.repairIngredient = Lazy.of(repairIngredient);
    }

    @Override
    public int getDurabilityForType(ArmorItem.Type type) {
        return HEALTH_PER_SLOT[type.getSlot().getIndex()] * this.durabilityMultiplier;
    }

    @Override
    public int getDefenseForType(ArmorItem.Type type) {
        return this.slotProtections[type.getSlot().getIndex()];
    }

    @Override
    public int getEnchantmentValue() {
        return this.enchantmentValue;
    }

    @Override
    public SoundEvent getEquipSound() {
        return this.sound;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return this.repairIngredient.get();
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public float getToughness() {
        return this.toughness;
    }

    @Override
    public float getKnockbackResistance() {
        return this.knockbackResistance;
    }

    // ── Helper factory ──
    public ArmorItem makeHelmet(Item.Properties props) {
        return new DryadiaArmorItem(this, ArmorItem.Type.HELMET, props);
    }

    public ArmorItem makeChestplate(Item.Properties props) {
        return new DryadiaArmorItem(this, ArmorItem.Type.CHESTPLATE, props);
    }

    public ArmorItem makeLeggings(Item.Properties props) {
        return new DryadiaArmorItem(this, ArmorItem.Type.LEGGINGS, props);
    }

    public ArmorItem makeBoots(Item.Properties props) {
        return new DryadiaArmorItem(this, ArmorItem.Type.BOOTS, props);
    }
}