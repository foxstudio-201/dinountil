package org.foxstudio.dinountil;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

import java.util.List;

/**
 * Định nghĩa 8 loại quặng trong mod DinoUntil.
 * Mỗi loại có: quặng (stone + deepslate), khối raw, khối thành phẩm,
 * raw material (vật phẩm rơi khi đào), ingot và nugget.
 *
 * Độ hiếm:
 *  - THƯỜNG (common): malachite, amethyst, amber, jade, silver — mạch lớn,
 *    số lượng nhiều, trải rộng, luyện dễ.
 *  - HIẾM (rare): mythril, ruby, iridium — mạch nhỏ, số lượng ít, sâu hơn,
 *    exp nung cao hơn.
 */
public enum OreType {
    // ── THƯỜNG ──
    MALACHITE("malachite", "malachite", 9, 14, -64, 64),
    AMETHYST("amethyst", "amethyst", 8, 12, -64, 48),
    AMBER("amber", "amber", 9, 16, -64, 80),
    JADE("jade", "raw_jade", 8, 12, -64, 64),
    SILVER("silver", "silver", 7, 10, -64, 48),
    // ── HIẾM ──
    MYTHRIL("mythril", "raw_mythril", 6, 3, -64, 16),
    RUBY("ruby", "ruby", 4, 2, -64, 8),
    IRIDIUM("iridium", "raw_iridium", 3, 2, -64, 0);

    private static final RuleTest STONE = new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES);
    private static final RuleTest DEEPSLATE = new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);

    private final String oreName;
    private final String rawItemName;
    private final int veinSize;
    private final int count;
    private final int minY;
    private final int maxY;

    OreType(String oreName, String rawItemName, int veinSize, int count, int minY, int maxY) {
        this.oreName = oreName;
        this.rawItemName = rawItemName;
        this.veinSize = veinSize;
        this.count = count;
        this.minY = minY;
        this.maxY = maxY;
    }

    public String oreName() {
        return oreName;
    }

    /** Tên item raw material rơi khi đào quặng. */
    public String rawItemName() {
        return rawItemName;
    }

    public String oreBlockId() {
        return oreName + "_ore";
    }

    public String deepslateOreBlockId() {
        return "deepslate_" + oreName + "_ore";
    }

    public String rawBlockId() {
        return "raw_" + oreName + "_block";
    }

    public String blockId() {
        return oreName + "_block";
    }

    public String ingotId() {
        return oreName + "_ingot";
    }

    public String nuggetId() {
        return oreName + "_nugget";
    }

    public ResourceLocation rawItemLocation() {
        return new ResourceLocation(DinoUntil.MODID, rawItemName);
    }

    /** Tham số sinh quặng dùng khi thế thế hệ mạch quặng. */
    public OreGenSpec genSpec() {
        BlockState oreState = DinoUntil.ORES.get(this).ore.get().defaultBlockState();
        List<OreConfiguration.TargetBlockState> targets = List.of(
                OreConfiguration.target(STONE, oreState),
                OreConfiguration.target(DEEPSLATE,
                        DinoUntil.ORES.get(this).deepslateOre.get().defaultBlockState()));
        return new OreGenSpec(targets, oreState, veinSize, count, minY, maxY);
    }

    /** Thông số sinh quặng của một loại. */
    public static class OreGenSpec {
        private final List<OreConfiguration.TargetBlockState> targets;
        private final BlockState state;
        private final int veinSize;
        private final int count;
        private final int minY;
        private final int maxY;

        OreGenSpec(List<OreConfiguration.TargetBlockState> targets, BlockState state,
                   int veinSize, int count, int minY, int maxY) {
            this.targets = targets;
            this.state = state;
            this.veinSize = veinSize;
            this.count = count;
            this.minY = minY;
            this.maxY = maxY;
        }

        public List<OreConfiguration.TargetBlockState> targets() {
            return targets;
        }

        public BlockState state() {
            return state;
        }

        public int veinSize() {
            return veinSize;
        }

        public int count() {
            return count;
        }

        public int minY() {
            return minY;
        }

        public int maxY() {
            return maxY;
        }
    }
}
