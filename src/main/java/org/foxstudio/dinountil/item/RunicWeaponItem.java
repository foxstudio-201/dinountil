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
 * Vũ khí Runic lấy từ elitecreatures — model tĩnh, có sát thương + tốc độ đánh riêng.
 * Mỗi loại vũ khí có tham số damage/speed khác nhau (xem RunicWeapons).
 */
public class RunicWeaponItem extends Item {

    private static final UUID ATTACK_DAMAGE_UUID = UUID.fromString("cb3f55d3-645c-4f38-a497-9c13a33db5cf");
    private static final UUID ATTACK_SPEED_UUID = UUID.fromString("fa233e1c-4180-4865-b01b-bc5c5b4a1c42");

    private final double damage;
    private final double attackSpeed;

    public RunicWeaponItem(double damage, double attackSpeed) {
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
                new AttributeModifier(ATTACK_DAMAGE_UUID, "runic_damage", damage, AttributeModifier.Operation.ADDITION));
        map.put(Attributes.ATTACK_SPEED,
                new AttributeModifier(ATTACK_SPEED_UUID, "runic_speed", attackSpeed, AttributeModifier.Operation.ADDITION));
        return map.build();
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level,
                                List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("item.dinountil.runic.tooltip1")
                .withStyle(net.minecraft.ChatFormatting.DARK_AQUA));
        tooltip.add(Component.translatable("item.dinountil.runic.tooltip2")
                .withStyle(net.minecraft.ChatFormatting.GRAY));
    }
}