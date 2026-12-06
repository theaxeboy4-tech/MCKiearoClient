package com.kiearo.client.modules.combat;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import com.kiearo.client.utils.CombatUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;

/** Rotates your crosshair toward the nearest target. Higher smoothness = slower, more human turning. */
public class Aimbot extends Module {
    private final Setting range = number("Range", 6.0, 2.0, 12.0, 0.5);
    private final Setting smooth = number("Smoothness", 5, 1, 20, 1);
    private final Setting players = bool("Players", true);
    private final Setting hostile = bool("Hostile Mobs", false);
    private final Setting holdOnly = bool("Only While Attacking", false);

    public Aimbot() { super("Aimbot", Category.PVP); }

    @Override
    public void onTick(Minecraft mc) {
        if (mc.screen != null) return;
        if (holdOnly.bool() && !mc.options.keyAttack.isDown()) return;
        Entity t = CombatUtil.nearest(mc, range.get(), players.bool(), hostile.bool(), false, false);
        if (t != null) CombatUtil.face(mc.player, t, (float) smooth.get());
    }
}
