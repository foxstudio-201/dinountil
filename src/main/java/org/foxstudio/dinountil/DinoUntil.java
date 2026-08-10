package org.foxstudio.dinountil;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.util.HashMap;
import java.util.Map;

@Mod(DinoUntil.MODID)
public class DinoUntil {
    public static final String MODID = "dinountil";

    public static final Map<OreType, OreEntry> ORES = new HashMap<>();

    // Fill map NGAY khi class load (trước constructor) để mọi nơi dùng đều có sẵn,
    // tránh NPE "Registry Object not present" khi tab creative được mở.
    static {
        for (OreType ore : OreType.values()) {
            ORES.put(ore, new OreEntry(ore));
        }
    }

    public DinoUntil() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModBlocks.register(modBus);
        ModItems.register(modBus);

        ModCreativeTabs.TABS.register(modBus);

        // BlockItem cho từng block (để đặt được + hiện trong tab)
        DeferredRegister<Item> items = ModItems.ITEMS;
        for (OreType ore : OreType.values()) {
            OreEntry e = ORES.get(ore);
            items.register(ore.oreBlockId(), () -> new BlockItem(e.ore.get(), new Item.Properties()));
            items.register(ore.deepslateOreBlockId(), () -> new BlockItem(e.deepslateOre.get(), new Item.Properties()));
            items.register(ore.rawBlockId(), () -> new BlockItem(e.rawBlock.get(), new Item.Properties()));
            items.register(ore.blockId(), () -> new BlockItem(e.metalBlock.get(), new Item.Properties()));
        }
    }

    /** Nhóm block + item đi kèm của một loại quặng. */
    public static class OreEntry {
        public final RegistryObject<Block> ore;
        public final RegistryObject<Block> deepslateOre;
        public final RegistryObject<Block> rawBlock;
        public final RegistryObject<Block> metalBlock;
        public final RegistryObject<Item> rawItem;
        public final RegistryObject<Item> ingot;
        public final RegistryObject<Item> nugget;

        OreEntry(OreType ore) {
            this.ore = ModBlocks.oreBlock(ore, false);
            this.deepslateOre = ModBlocks.oreBlock(ore, true);
            this.rawBlock = ModBlocks.rawBlock(ore);
            this.metalBlock = ModBlocks.metalBlock(ore);
            this.rawItem = ModItems.rawItem(ore);
            this.ingot = ModItems.ingotItem(ore);
            this.nugget = ModItems.nuggetItem(ore);
        }
    }
}