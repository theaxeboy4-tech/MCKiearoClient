package com.kiearo.client.modules.movement;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;

public class FastClimb extends Module {
    private final Setting speed = number("Climb Speed", 0.3, 0.1, 0.8, 0.05);

    public FastClimb() { super("FastClimb", Category.ETC); }

    @Override
    public void onTick(Minecraft mc) {
        var p = mc.player;
        if (p.onClimbable() && p.horizontalCollision && !mc.options.keyShift.isDown()) {
            Vec3 d = p.getDeltaMovement();
            p.setDeltaMovement(d.x, speed.get(), d.z);
        }
    }
}
