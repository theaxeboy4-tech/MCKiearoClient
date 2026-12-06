package com.kiearo.client.modules.combat;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;

/** Reduces knockback by scaling your velocity in the first ticks after you get hurt (approximate). */
public class Velocity extends Module {
    private final Setting horizontal = number("Horizontal %", 0, 0, 100, 5);
    private final Setting vertical = number("Vertical %", 0, 0, 100, 5);

    private int lastHurt;
    private int ticksLeft;

    public Velocity() { super("Velocity", Category.PVP); }

    @Override
    public void onTick(Minecraft mc) {
        int h = mc.player.hurtTime;
        if (h > lastHurt) ticksLeft = 2;
        lastHurt = h;
        if (ticksLeft <= 0) return;
        ticksLeft--;
        double hf = Math.sqrt(horizontal.get() / 100.0);
        double vf = Math.sqrt(vertical.get() / 100.0);
        Vec3 d = mc.player.getDeltaMovement();
        mc.player.setDeltaMovement(d.x * hf, d.y > 0 ? d.y * vf : d.y, d.z * hf);
    }
}
