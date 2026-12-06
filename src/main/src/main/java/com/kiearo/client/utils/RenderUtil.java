package com.kiearo.client.utils;

import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.world.phys.AABB;

/**
 * Draws wireframe boxes through walls (ESP) using Minecraft's own 1.21.11 "Gizmos" debug-drawing
 * system (confirmed via Mojang's own public migration notes for this exact version). Gizmos can
 * be submitted from ordinary per-tick code - no camera math, no vertex building, no separate
 * render hook required, which removes the whole previous source of crashes.
 */
public class RenderUtil {
    public static void box(AABB box, float r, float g, float b) {
        int color = 0xFF000000
                | ((int) (r * 255) & 0xFF) << 16
                | ((int) (g * 255) & 0xFF) << 8
                | ((int) (b * 255) & 0xFF);
        Gizmos.cuboid(box, GizmoStyle.stroke(color));
    }
}
