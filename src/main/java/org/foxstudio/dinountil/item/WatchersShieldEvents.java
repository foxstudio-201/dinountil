package org.foxstudio.dinountil.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.foxstudio.dinountil.DinoUntil;
import org.foxstudio.dinountil.ModItems;

/**
 * Server-side combat logic for the Watcher's Shield Gauntlet:
 * 13 damage per hit, +3 when held in both hands, slowness on the victim,
 * and the attacker heals 0.3% max HP on each critical hit.
 */
@Mod.EventBusSubscriber(modid = DinoUntil.MODID)
public final class WatchersShieldEvents {

    private static final int SLOWNESS_DURATION = 60;
    private static final float DUAL_HAND_BONUS = 3.0f;
    private static final float CRIT_HEAL_FRACTION = 0.003f;

    private WatchersShieldEvents() {
    }

    @SubscribeEvent
    public static void onLivingHurt(LivingHurtEvent event) {
        LivingEntity victim = event.getEntity();
        if (event.getEntity().level().isClientSide) {
            return;
        }
        net.minecraft.world.damagesource.DamageSource source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) {
            return;
        }
        net.minecraft.world.item.ItemStack main = player.getMainHandItem();
        net.minecraft.world.item.ItemStack off = player.getOffhandItem();
        boolean wMain = main.is(ModItems.WATCHER_SHIELD_GAUNTLET.get());
        boolean wOff = off.is(ModItems.WATCHER_SHIELD_GAUNTLET.get());
        if (!wMain && !wOff) {
            return;
        }
        if (wMain && wOff) {
            event.setAmount(event.getAmount() + DUAL_HAND_BONUS);
        }
        if (event.getAmount() > 0.0f) {
            victim.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN,
                    SLOWNESS_DURATION, 0, false, true));
        }
        if (player.getAttackStrengthScale(0.0f) >= 0.99f) {
            player.heal(player.getMaxHealth() * CRIT_HEAL_FRACTION);
        }
    }
}