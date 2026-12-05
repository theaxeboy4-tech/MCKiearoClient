package com.kiearo.client.modules.pvp2;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import com.kiearo.client.utils.CombatUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.Items;

public class BowAimbot extends Module {
    private final Setting range = number("Range", 40, 10, 100, 5);
    public BowAimbot() { super("BowAimbot", Category.PVP); }
    @Override public void onTick(Minecraft mc) {
        if (!mc.player.getUseItem().is(Items.BOW)) return;
        Entity t = CombatUtil.nearest(mc, range.get(), true, true, false, false);
        if (t == null) return;
        double g = 0.05, drawTicks = mc.player.getTicksUsingItem();
        double v = Math.min(1.0, drawTicks / 20.0) * 3.0;
        var from = mc.player.getEyePosition();
        var to = t.getBoundingBox().getCenter();
        double dist = from.distanceTo(to);
        double t2 = v > 0 ? dist / v : 0;
        double arcY = to.y + 0.5 * g * t2 * t2 * 0.05;
        float[] r = CombatUtil.rotations(from, new net.minecraft.world.phys.Vec3(to.x, arcY, to.z));
        mc.player.setYRot(r[0]);
        mc.player.setXRot(r[1]);
    }
}
