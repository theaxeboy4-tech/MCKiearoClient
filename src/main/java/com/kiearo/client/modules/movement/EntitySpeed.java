package com.kiearo.client.modules.movement;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import com.kiearo.client.utils.MoveUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

/** Faster horizontal movement while riding horses, pigs, boats, etc. */
public class EntitySpeed extends Module {
    private final Setting speed = number("Speed", 0.8, 0.1, 3.0, 0.1);

    public EntitySpeed() { super("EntitySpeed", Category.ETC); }

    @Override
    public void onTick(Minecraft mc) {
        Entity v = mc.player.getVehicle();
        Vec3 dir = MoveUtil.dir(mc);
        if (v == null || dir == null) return;
        Vec3 d = v.getDeltaMovement();
        v.setDeltaMovement(dir.x * speed.get(), d.y, dir.z * speed.get());
    }
}
