package com.kiearo.client.modules.render;

import com.kiearo.client.settings.Setting;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

import java.util.function.Predicate;

/** ESP for blocks matching a predicate (chests, portals, ores...). Scans a cube around you. */
public abstract class BlockESP extends ESPModule {
    protected final Setting radius = number("Radius", 24, 8, 48, 4);
    protected final Setting r = number("Color R", 255, 0, 255, 1);
    protected final Setting g = number("Color G", 40, 0, 255, 1);
    protected final Setting b = number("Color B", 40, 0, 255, 1);

    protected BlockESP(String name) { super(name); }

    protected abstract boolean matches(BlockState s);

    @Override
    public void render(WorldRenderContext ctx) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) return;
        float rr = (float) (r.get() / 255.0), gg = (float) (g.get() / 255.0), bb = (float) (b.get() / 255.0);
        int rad = (int) radius.get();
        BlockPos center = mc.player.blockPosition();
        int limit = 400; // safety cap per frame
        for (int dx = -rad; dx <= rad && limit > 0; dx++)
            for (int dy = -rad; dy <= rad && limit > 0; dy++)
                for (int dz = -rad; dz <= rad && limit > 0; dz++) {
                    BlockPos pos = center.offset(dx, dy, dz);
                    BlockState s = mc.level.getBlockState(pos);
                    if (s.isAir() || !matches(s)) continue;
                    RenderUtilHolder.box(ctx, new AABB(pos), rr, gg, bb, 1f);
                    limit--;
                }
    }
}
