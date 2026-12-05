package com.kiearo.client.modules.render;

import com.kiearo.client.utils.RenderUtil;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.world.phys.AABB;

/** Thin indirection so ESP subclasses don't each need the RenderUtil import list. */
class RenderUtilHolder {
    static void box(WorldRenderContext ctx, AABB box, float r, float g, float b, float a) {
        RenderUtil.box(ctx, box, r, g, b, a);
    }
}
