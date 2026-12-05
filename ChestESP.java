package com.kiearo.client.modules.render;

import com.kiearo.client.settings.Setting;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.level.block.state.BlockState;

public class ChestESP extends BlockESP {
    private final Setting barrels = bool("Include Barrels", true);

    public ChestESP() { super("ChestESP"); r.set(255); g.set(215); b.set(60); }

    @Override
    protected boolean matches(BlockState s) {
        return s.getBlock() instanceof ChestBlock || s.getBlock() instanceof ShulkerBoxBlock
                || (barrels.bool() && s.is(net.minecraft.world.level.block.Blocks.BARREL));
    }
}
