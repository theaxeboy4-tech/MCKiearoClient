package com.kiearo.client.modules.render;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class BarrierESP extends BlockESP {
    public BarrierESP() { super("BarrierESP"); r.set(255); g.set(0); b.set(255); }

    @Override
    protected boolean matches(BlockState s) {
        return s.is(Blocks.BARRIER) || s.is(Blocks.STRUCTURE_VOID) || s.is(Blocks.LIGHT);
    }
}
