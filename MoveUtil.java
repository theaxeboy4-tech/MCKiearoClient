package com.kiearo.client.utils;

import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;

public class MoveUtil {
    /** Unit horizontal direction the player is trying to move in (from WASD + yaw), or null if no input. */
    public static Vec3 dir(Minecraft mc) {
        double f = (mc.options.keyUp.isDown() ? 1 : 0) - (mc.options.keyDown.isDown() ? 1 : 0);
        double s = (mc.options.keyLeft.isDown() ? 1 : 0) - (mc.options.keyRight.isDown() ? 1 : 0);
        if (f == 0 && s == 0) return null;
        double yaw = Math.toRadians(mc.player.getYRot());
        double dx = -Math.sin(yaw) * f + Math.cos(yaw) * s;
        double dz = Math.cos(yaw) * f + Math.sin(yaw) * s;
        double len = Math.sqrt(dx * dx + dz * dz);
        return new Vec3(dx / len, 0, dz / len);
    }
}
