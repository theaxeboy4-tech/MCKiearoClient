package com.kiearo.client.modules.movement;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import com.kiearo.client.utils.MoveUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

/** Fly any vehicle you are riding (boats, horses...). Jump = up, sneak = down. */
public class BoatFly extends Module {
    private final Setting speed = number("Speed", 1.0, 0.1, 3.0, 0.1);
    private final Setting vertical = number("Vertical Speed", 0.5, 0.1, 2.0, 0.1);
    private final Setting hover = bool("Hover When Idle", true);

    public BoatFly() { super("BoatFly", Category.ETC); }

    @Override
    public void onTick(Minecraft mc) {
        Entity v = mc.player.getVehicle();
        if (v == null) return;
        double dy = mc.options.keyJump.isDown() ? vertical.get() : (mc.options.keyShift.isDown() ? -vertical.get() : (hover.bool() ? 0 : v.getDeltaMovement().y));
        Vec3 dir = MoveUtil.dir(mc);
        double dx = dir == null ? 0 : dir.x * speed.get();
        double dz = dir == null ? 0 : dir.z * speed.get();
        v.setDeltaMovement(dx, dy, dz);
    }
}
