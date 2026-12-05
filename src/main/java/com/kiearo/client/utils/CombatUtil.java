package com.kiearo.client.utils;

import com.kiearo.client.modules.ModuleManager;
import com.kiearo.client.modules.combat.Criticals;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class CombatUtil {
    public static boolean valid(Minecraft mc, Entity e, boolean players, boolean hostile, boolean passive) {
        if (e == mc.player || !(e instanceof LivingEntity) || !e.isAlive() || e instanceof ArmorStand) return false;
        if (e instanceof Player) return players && !((Player) e).isSpectator();
        if (e instanceof Enemy) return hostile;
        return passive;
    }

    public static Entity nearest(Minecraft mc, double range, boolean players, boolean hostile, boolean passive, boolean lowestHealth) {
        Entity best = null;
        double bestV = Double.MAX_VALUE;
        Vec3 eye = mc.player.getEyePosition();
        for (Entity e : mc.level.entitiesForRendering()) {
            if (!valid(mc, e, players, hostile, passive)) continue;
            double d2 = e.getBoundingBox().distanceToSqr(eye);
            if (d2 > range * range) continue;
            double v = lowestHealth ? ((LivingEntity) e).getHealth() : d2;
            if (v < bestV) { bestV = v; best = e; }
        }
        return best;
    }

    public static void attack(Minecraft mc, Entity target) {
        Criticals c = ModuleManager.get(Criticals.class);
        if (c != null && c.isEnabled()) c.apply(mc);
        mc.gameMode.attack(mc.player, target);
        mc.player.swing(InteractionHand.MAIN_HAND);
    }

    public static float[] rotations(Vec3 from, Vec3 to) {
        double dx = to.x - from.x, dy = to.y - from.y, dz = to.z - from.z;
        double h = Math.sqrt(dx * dx + dz * dz);
        float yaw = (float) (Math.toDegrees(Math.atan2(dz, dx)) - 90.0);
        float pitch = (float) -Math.toDegrees(Math.atan2(dy, h));
        return new float[]{yaw, pitch};
    }

    public static void face(LocalPlayer p, Entity t, float smooth) {
        float[] r = rotations(p.getEyePosition(), t.getBoundingBox().getCenter());
        float s = Math.max(1f, smooth);
        p.setYRot(p.getYRot() + Mth.wrapDegrees(r[0] - p.getYRot()) / s);
        p.setXRot(Mth.clamp(p.getXRot() + (r[1] - p.getXRot()) / s, -90f, 90f));
    }
}
