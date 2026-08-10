package org.foxstudio.dinountil;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, DinoUntil.MODID);

    private ModBlocks() {
    }

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
    }

    private static BlockBehaviour.Properties oreProps() {
        return BlockBehaviour.Properties.copy(Blocks.STONE)
                .mapColor(MapColor.STONE)
                .strength(3.0F, 3.0F)
                .requiresCorrectToolForDrops()
                .sound(SoundType.STONE);
    }

    private static BlockBehaviour.Properties deepslateOreProps() {
        return BlockBehaviour.Properties.copy(Blocks.DEEPSLATE)
                .mapColor(MapColor.DEEPSLATE)
                .strength(4.5F, 3.0F)
                .requiresCorrectToolForDrops()
                .sound(SoundType.DEEPSLATE);
    }

    private static BlockBehaviour.Properties rawBlockProps() {
        return BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)
                .strength(5.0F, 6.0F)
                .requiresCorrectToolForDrops()
                .sound(SoundType.METAL);
    }

    private static BlockBehaviour.Properties metalBlockProps() {
        return BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)
                .strength(5.0F, 6.0F)
                .requiresCorrectToolForDrops()
                .sound(SoundType.METAL);
    }

    public static RegistryObject<Block> oreBlock(OreType ore, boolean deepslate) {
        String id = deepslate ? ore.deepslateOreBlockId() : ore.oreBlockId();
        BlockBehaviour.Properties props = deepslate ? deepslateOreProps() : oreProps();
        return BLOCKS.register(id, () -> new Block(props));
    }

    public static RegistryObject<Block> rawBlock(OreType ore) {
        return BLOCKS.register(ore.rawBlockId(), () -> new Block(rawBlockProps()));
    }

    public static RegistryObject<Block> metalBlock(OreType ore) {
        return BLOCKS.register(ore.blockId(), () -> new Block(metalBlockProps()));
    }
}