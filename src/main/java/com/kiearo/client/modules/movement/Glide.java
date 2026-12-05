package com.kiearo.client.modules.movement;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;

/** Caps your falling speed. (Fall damage still depends on distance - pair with NoFall.) */
public class Glide extends Module {
    private final Setting fall = number("Fall Speed", 0.1, 0.02, 0.5, 0.02);

    public Glide() { super("Glide", Category.ETC); }

    @Override
    public void onTick(Minecraft mc) {
        var p = mc.player;
        if (p.onGround() || p.getAbilities().flying || p.isInWater() || p.isFallFlying()) return;
        Vec3 d = p.getDeltaMovement();
        if (d.y < -fall.get()) p.setDeltaMovement(d.x, -fall.get(), d.z);
    }
}
