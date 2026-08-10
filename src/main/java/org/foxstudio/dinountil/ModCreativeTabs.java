package org.foxstudio.dinountil;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(net.minecraft.core.registries.Registries.CREATIVE_MODE_TAB, DinoUntil.MODID);

    // ── Tab quặng ──
    public static final RegistryObject<CreativeModeTab> DINO_ORE_TAB = TABS.register("dino_ore_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.dinountil.ore"))
                    .icon(() -> new ItemStack(DinoUntil.ORES.get(OreType.MYTHRIL).rawItem.get()))
                    .displayItems((params, output) -> {
                        for (OreType ore : OreType.values()) {
                            DinoUntil.OreEntry e = DinoUntil.ORES.get(ore);
                            output.accept(e.ore.get());
                            output.accept(e.deepslateOre.get());
                            output.accept(e.rawBlock.get());
                            output.accept(e.metalBlock.get());
                            output.accept(e.rawItem.get());
                            output.accept(e.ingot.get());
                            output.accept(e.nugget.get());
                        }
                    })
                    .build());

    // ── Tab vũ khí / công cụ ──
    public static final RegistryObject<CreativeModeTab> DINO_TOOL_TAB = TABS.register("dino_tool_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.dinountil.tool"))
                    .icon(() -> new ItemStack(ModItems.RUNIC_SWORD.get()))
                    .displayItems((params, output) -> {
                        output.accept(ModItems.WATCHER_SHIELD_GAUNTLET.get());
                        output.accept(ModItems.RUNIC_SWORD.get());
                        output.accept(ModItems.RUNIC_AXE.get());
                        output.accept(ModItems.RUNIC_SHOVEL.get());
                        output.accept(ModItems.RUNIC_DAGGER.get());
                        output.accept(ModItems.RUNIC_GREATSWORD.get());
                        output.accept(ModItems.RUNIC_HAMMER.get());
                        output.accept(ModItems.RUNIC_MACE.get());
                        output.accept(ModItems.RUNIC_SPEAR.get());
                        output.accept(ModItems.RUNIC_STAFF.get());
                        output.accept(ModItems.RUNIC_SHIELD.get());
                        output.accept(ModItems.DRYADIA_AXE.get());
                        output.accept(ModItems.DRYADIA_SWORD.get());
                        output.accept(ModItems.DRYADIA_DAGGER.get());
                        output.accept(ModItems.DRYADIA_HAMMER.get());
                        output.accept(ModItems.DRYADIA_RAPIER.get());
                        output.accept(ModItems.DRYADIA_SCYTHE.get());
                        output.accept(ModItems.DRYADIA_SPEAR.get());
                        output.accept(ModItems.DRYADIA_STAFF.get());
                        output.accept(ModItems.DRYADIA_TRIDENT.get());
                        output.accept(ModItems.DRYADIA_SHIELD.get());
                        output.accept(ModItems.DRYADIA_BOW.get());
                        output.accept(ModItems.DRYADIA_CROSSBOW.get());
                    })
                    .build());

    // ── Tab giáp ──
    public static final RegistryObject<CreativeModeTab> DINO_ARMOR_TAB = TABS.register("dino_armor_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.dinountil.armor"))
                    .icon(() -> new ItemStack(ModItems.DRYADIA_HELMET.get()))
                    .displayItems((params, output) -> {
                        output.accept(ModItems.DRYADIA_HELMET.get());
                        output.accept(ModItems.DRYADIA_CHESTPLATE.get());
                        output.accept(ModItems.DRYADIA_LEGGINGS.get());
                        output.accept(ModItems.DRYADIA_BOOTS.get());
                    })
                    .build());

    private ModCreativeTabs() {
    }
}