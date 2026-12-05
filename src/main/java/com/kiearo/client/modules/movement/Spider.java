package com.kiearo.client.modules.movement;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;

public class Spider extends Module {
    private final Setting speed = number("Climb Speed", 0.2, 0.1, 0.5, 0.05);

    public Spider() { super("Spider", Category.ETC); }

    @Override
    public void onTick(Minecraft mc) {
        if (!mc.player.horizontalCollision) return;
        Vec3 d = mc.player.getDeltaMovement();
        mc.player.setDeltaMovement(d.x, speed.get(), d.z);
    }
}
