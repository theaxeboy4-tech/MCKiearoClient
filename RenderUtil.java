package com.kiearo.client.utils;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.world.phys.AABB;

/**
 * Draws wireframe boxes through walls (ESP). TEMPORARILY DISABLED.
 *
 * Minecraft 1.21.11's rendering internals were restructured (new "submit node" pipeline), and the
 * old WorldRenderContext.camera()/matrixStack() + RenderType.lines() approach no longer compiles.
 * Rather than keep guessing at the new names and blocking the whole build, this is a safe no-op for
 * now: ESP/X-Ray/Search modules still toggle on and off correctly in the GUI, they just don't draw
 * anything yet. This is the one piece left to properly implement.
 */
public class RenderUtil {
    public static void box(WorldRenderContext ctx, AABB box, float r, float g, float b, float a) {
        // intentionally empty until the new rendering API is confirmed
    }
}
