package org.foxstudio.dinountil.item;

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

public class WatchersShieldItem extends Item {

    private static final UUID DMG_UUID = UUID.fromString("8c1b4c2a-1a2b-4c3d-9e4f-5a6b7c8d9e0f");
    private static final UUID SPD_UUID = UUID.fromString("a1b2c3d4-e5f6-4a7b-8c9d-0e1f2a3b4c5d");

    public WatchersShieldItem(Properties properties) {
        super(properties);
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot slot) {
        Multimap<Attribute, AttributeModifier> map = com.google.common.collect.LinkedHashMultimap.create();
        if (slot == EquipmentSlot.MAINHAND) {
            map.put(Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(DMG_UUID, "watcher_damage", 12.0,
                            AttributeModifier.Operation.ADDITION));
            map.put(Attributes.ATTACK_SPEED,
                    new AttributeModifier(SPD_UUID, "watcher_speed", -1.0,
                            AttributeModifier.Operation.ADDITION));
        }
        return map;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level,
                                List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("item.dinountil.watchers_shield_gauntlet.tooltip1")
                .withStyle(net.minecraft.ChatFormatting.GRAY));
        tooltip.add(Component.translatable("item.dinountil.watchers_shield_gauntlet.tooltip2")
                .withStyle(net.minecraft.ChatFormatting.DARK_PURPLE));
        tooltip.add(Component.translatable("item.dinountil.watchers_shield_gauntlet.tooltip3")
                .withStyle(net.minecraft.ChatFormatting.RED));
        tooltip.add(Component.translatable("item.dinountil.watchers_shield_gauntlet.tooltip4")
                .withStyle(net.minecraft.ChatFormatting.AQUA));
        tooltip.add(Component.translatable("item.dinountil.watchers_shield_gauntlet.tooltip5")
                .withStyle(net.minecraft.ChatFormatting.DARK_AQUA));
        tooltip.add(Component.translatable("item.dinountil.watchers_shield_gauntlet.tooltip6")
                .withStyle(net.minecraft.ChatFormatting.GREEN));
    }
}