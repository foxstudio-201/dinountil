package org.foxstudio.dinountil;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.foxstudio.dinountil.item.DryadiaArmorMaterial;
import org.foxstudio.dinountil.item.DryadiaHelmetItem;
import org.foxstudio.dinountil.item.DryadiaWeaponItem;
import org.foxstudio.dinountil.item.RunicWeaponItem;
import org.foxstudio.dinountil.item.WatchersShieldItem;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, DinoUntil.MODID);

    public static final RegistryObject<Item> WATCHER_SHIELD_GAUNTLET = ITEMS.register(
            "watchers_shield_gauntlet",
            () -> new WatchersShieldItem(new Item.Properties().stacksTo(1)
                    .fireResistant()
                    .rarity(net.minecraft.world.item.Rarity.EPIC)));

    // ── Vũ khí Runic (model tĩnh) ──
    public static final RegistryObject<Item> RUNIC_SWORD = runic("runic_sword", 7.0, -2.4);
    public static final RegistryObject<Item> RUNIC_AXE = runic("runic_axe", 9.0, -3.0);
    public static final RegistryObject<Item> RUNIC_SHOVEL = runic("runic_shovel", 5.5, -3.0);
    public static final RegistryObject<Item> RUNIC_DAGGER = runic("runic_dagger", 5.0, -1.5);
    public static final RegistryObject<Item> RUNIC_GREATSWORD = runic("runic_greatsword", 11.0, -3.5);
    public static final RegistryObject<Item> RUNIC_HAMMER = runic("runic_hammer", 10.0, -3.4);
    public static final RegistryObject<Item> RUNIC_MACE = runic("runic_mace", 8.0, -2.8);
    public static final RegistryObject<Item> RUNIC_SPEAR = runic("runic_spear", 7.0, -2.6);
    public static final RegistryObject<Item> RUNIC_STAFF = runic("runic_staff", 6.0, -2.2);
    public static final RegistryObject<Item> RUNIC_SHIELD = runic("runic_shield", 3.0, -1.2);

    // ── Vũ khí Dryadia (melee) ──
    public static final RegistryObject<Item> DRYADIA_AXE = dryadia("dryadia_axe", 9.0, -3.0);
    public static final RegistryObject<Item> DRYADIA_SWORD = dryadia("dryadia_sword", 7.0, -2.4);
    public static final RegistryObject<Item> DRYADIA_DAGGER = dryadia("dryadia_dagger", 5.0, -1.5);
    public static final RegistryObject<Item> DRYADIA_HAMMER = dryadia("dryadia_hammer", 10.0, -3.4);
    public static final RegistryObject<Item> DRYADIA_RAPIER = dryadia("dryadia_rapier_sword", 7.0, -2.2);
    public static final RegistryObject<Item> DRYADIA_SCYTHE = dryadia("dryadia_scythe", 9.0, -3.0);
    public static final RegistryObject<Item> DRYADIA_SPEAR = dryadia("dryadia_spear", 7.0, -2.6);
    public static final RegistryObject<Item> DRYADIA_STAFF = dryadia("dryadia_staff", 6.0, -2.2);
    public static final RegistryObject<Item> DRYADIA_TRIDENT = dryadia("dryadia_trident", 9.0, -2.6);
    public static final RegistryObject<Item> DRYADIA_SHIELD = dryadia("dryadia_shield", 3.0, -1.2);

    // ── Cung & Nỏ Dryadia ──
    public static final RegistryObject<Item> DRYADIA_BOW = ITEMS.register("dryadia_bow",
            () -> new BowItem(new Item.Properties().durability(384)));
    public static final RegistryObject<Item> DRYADIA_CROSSBOW = ITEMS.register("dryadia_crossbow",
            () -> new CrossbowItem(new Item.Properties().durability(465)));

    // ── Giáp Dryadia ──
    public static final RegistryObject<Item> DRYADIA_HELMET = ITEMS.register("dryadia_helmet",
            () -> new DryadiaHelmetItem(DryadiaArmorMaterial.DRYADIA, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> DRYADIA_CHESTPLATE = ITEMS.register("dryadia_chestplate",
            () -> DryadiaArmorMaterial.DRYADIA.makeChestplate(new Item.Properties()));
    public static final RegistryObject<Item> DRYADIA_LEGGINGS = ITEMS.register("dryadia_leggings",
            () -> DryadiaArmorMaterial.DRYADIA.makeLeggings(new Item.Properties()));
    public static final RegistryObject<Item> DRYADIA_BOOTS = ITEMS.register("dryadia_boots",
            () -> DryadiaArmorMaterial.DRYADIA.makeBoots(new Item.Properties()));

    private static RegistryObject<Item> runic(String id, double damage, double speed) {
        return ITEMS.register(id, () -> new RunicWeaponItem(damage, speed));
    }

    private static RegistryObject<Item> dryadia(String id, double damage, double speed) {
        return ITEMS.register(id, () -> new DryadiaWeaponItem(damage, speed));
    }

    private ModItems() {
    }

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }

    public static RegistryObject<Item> rawItem(OreType ore) {
        return ITEMS.register(ore.rawItemName(),
                () -> new Item(new Item.Properties()));
    }

    public static RegistryObject<Item> ingotItem(OreType ore) {
        return ITEMS.register(ore.ingotId(),
                () -> new Item(new Item.Properties()));
    }

    public static RegistryObject<Item> nuggetItem(OreType ore) {
        return ITEMS.register(ore.nuggetId(),
                () -> new Item(new Item.Properties()));
    }

    public static ResourceLocation id(String path) {
        return new ResourceLocation(DinoUntil.MODID, path);
    }
}