package com.kiearo.client.modules.render;

import com.kiearo.client.settings.Setting;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.tags.BlockTags;

/**
 * True X-Ray (making stone transparent) needs a custom chunk renderer/shader, which is too deep
 * a hook to safely guess for this version. This gives the same practical result for a private
 * test world a different way: it highlights ore blocks through terrain instead of hiding the terrain.
 */
public class XRay extends BlockESP {
    private final Setting diamonds = bool("Diamond/Ancient Debris", true);
    private final Setting other = bool("Other Ores", true);

    public XRay() { super("X-Ray"); r.set(80); g.set(220); b.set(255); }

    @Override
    protected boolean matches(BlockState s) {
        boolean rare = s.is(net.minecraft.world.level.block.Blocks.DIAMOND_ORE)
                || s.is(net.minecraft.world.level.block.Blocks.DEEPSLATE_DIAMOND_ORE)
                || s.is(net.minecraft.world.level.block.Blocks.ANCIENT_DEBRIS);
        if (rare) return diamonds.bool();
        return other.bool() && s.is(BlockTags.COAL_ORES.key().isFor(null) ? BlockTags.COAL_ORES : BlockTags.COAL_ORES)
                || other.bool() && (s.is(net.minecraft.world.level.block.Blocks.IRON_ORE)
                || s.is(net.minecraft.world.level.block.Blocks.DEEPSLATE_IRON_ORE)
                || s.is(net.minecraft.world.level.block.Blocks.GOLD_ORE)
                || s.is(net.minecraft.world.level.block.Blocks.DEEPSLATE_GOLD_ORE)
                || s.is(net.minecraft.world.level.block.Blocks.REDSTONE_ORE)
                || s.is(net.minecraft.world.level.block.Blocks.DEEPSLATE_REDSTONE_ORE)
                || s.is(net.minecraft.world.level.block.Blocks.EMERALD_ORE)
                || s.is(net.minecraft.world.level.block.Blocks.DEEPSLATE_EMERALD_ORE)
                || s.is(net.minecraft.world.level.block.Blocks.LAPIS_ORE)
                || s.is(net.minecraft.world.level.block.Blocks.DEEPSLATE_LAPIS_ORE));
    }
}
