package com.kiearo.client.modules.movement;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;

public class HighJump extends Module {
    private final Setting height = number("Jump Power", 1.0, 0.42, 2.5, 0.05);

    public HighJump() { super("HighJump", Category.ETC); }

    /** Vanilla jumping uses max(jumpPower, currentYVelocity), so raising it before the tick raises the jump. */
    @Override
    public void onPreTick(Minecraft mc) {
        if (mc.screen != null || !mc.options.keyJump.isDown() || !mc.player.onGround()) return;
        Vec3 d = mc.player.getDeltaMovement();
        mc.player.setDeltaMovement(d.x, height.get(), d.z);
    }
}
