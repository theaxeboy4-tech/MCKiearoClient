package com.kiearo.client.modules.movement;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.Vec3;

import java.util.Random;

public class AntiAFK extends Module {
    private final Setting interval = number("Interval (sec)", 30, 5, 120, 5);
    private final Setting jump = bool("Jump", true);
    private final Setting turn = bool("Turn Head", true);

    private final Random rng = new Random();
    private int ticks;

    public AntiAFK() { super("AntiAFK", Category.ETC); }

    @Override protected void onEnable() { ticks = 0; }

    @Override
    public void onTick(Minecraft mc) {
        if (++ticks < interval.get() * 20) return;
        ticks = 0;
        var p = mc.player;
        if (turn.bool()) p.setYRot(p.getYRot() + (rng.nextBoolean() ? 1 : -1) * (5 + rng.nextInt(11)));
        if (jump.bool() && p.onGround()) {
            Vec3 d = p.getDeltaMovement();
            p.setDeltaMovement(d.x, 0.42, d.z);
        }
        p.swing(InteractionHand.MAIN_HAND);
    }
}
