package com.kiearo.client.modules.render;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class PortalESP extends BlockESP {
    public PortalESP() { super("PortalESP"); r.set(160); g.set(60); b.set(255); }

    @Override
    protected boolean matches(BlockState s) {
        return s.is(Blocks.NETHER_PORTAL) || s.is(Blocks.END_PORTAL) || s.is(Blocks.END_PORTAL_FRAME);
    }
}
