package org.foxstudio.dinountil.item;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;
import java.util.List;
import java.util.UUID;

/**
 * Vũ khí Dryadia (keeper of the grove) — melee, có sát thương + tốc độ riêng.
 */
public class DryadiaWeaponItem extends Item {

    private static final UUID ATTACK_DAMAGE_UUID = UUID.fromString("6a1d3f5e-9b2c-4d8e-8f1a-2c3d4e5f6a7b");
    private static final UUID ATTACK_SPEED_UUID = UUID.fromString("7b2e4f6a-8c3d-4e9f-9f2b-3d4e5f6a7b8c");

    private final double damage;
    private final double attackSpeed;

    public DryadiaWeaponItem(double damage, double attackSpeed) {
        super(new Item.Properties().stacksTo(1).rarity(net.minecraft.world.item.Rarity.RARE));
        this.damage = damage;
        this.attackSpeed = attackSpeed;
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot slot) {
        if (slot != EquipmentSlot.MAINHAND) {
            return ImmutableMultimap.of();
        }
        ImmutableMultimap.Builder<Attribute, AttributeModifier> map = ImmutableMultimap.builder();
        map.put(Attributes.ATTACK_DAMAGE,
                new AttributeModifier(ATTACK_DAMAGE_UUID, "dryadia_damage", damage, AttributeModifier.Operation.ADDITION));
        map.put(Attributes.ATTACK_SPEED,
                new AttributeModifier(ATTACK_SPEED_UUID, "dryadia_speed", attackSpeed, AttributeModifier.Operation.ADDITION));
        return map.build();
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level,
                                List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("item.dinountil.dryadia.tooltip1")
                .withStyle(net.minecraft.ChatFormatting.GREEN));
        tooltip.add(Component.translatable("item.dinountil.dryadia.tooltip2")
                .withStyle(net.minecraft.ChatFormatting.DARK_GREEN));
    }
}