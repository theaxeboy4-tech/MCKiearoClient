package com.kiearo.client.modules.movement;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import com.kiearo.client.utils.MoveUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;

public class Speed extends Module {
    private final Setting speed = number("Speed", 0.35, 0.1, 1.5, 0.05);
    private final Setting bhop = bool("Bhop", true);

    public Speed() { super("Speed", Category.ETC); }

    @Override
    public void onTick(Minecraft mc) {
        Vec3 dir = MoveUtil.dir(mc);
        if (dir == null || mc.player.isPassenger()) return;
        Vec3 d = mc.player.getDeltaMovement();
        double dy = d.y;
        if (bhop.bool() && mc.player.onGround()) dy = 0.42;
        mc.player.setDeltaMovement(dir.x * speed.get(), dy, dir.z * speed.get());
    }
}
