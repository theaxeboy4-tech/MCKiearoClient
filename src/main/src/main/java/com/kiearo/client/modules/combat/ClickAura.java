package com.kiearo.client.modules.combat;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import com.kiearo.client.utils.CombatUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;

import java.util.Random;

/** Clicks at a fixed CPS on the nearest target (ignores the weapon cooldown, like spam-clicking). */
public class ClickAura extends Module {
    private final Setting cps = number("CPS", 10, 1, 20, 1);
    private final Setting range = number("Range", 4.0, 1.0, 6.0, 0.1);
    private final Setting players = bool("Players", true);
    private final Setting hostile = bool("Hostile Mobs", true);
    private final Setting randomize = bool("Randomize CPS", true);
    private final Setting needClick = bool("Require Mouse Hold", false);

    private final Random rng = new Random();
    private double acc;

    public ClickAura() { super("ClickAura", Category.PVP); }

    @Override protected void onEnable() { acc = 0; }

    @Override
    public void onTick(Minecraft mc) {
        if (mc.screen != null) return;
        if (needClick.bool() && !mc.options.keyAttack.isDown()) { acc = 0; return; }
        double c = cps.get();
        if (randomize.bool()) c *= 0.7 + rng.nextDouble() * 0.6;
        acc += c / 20.0;
        if (acc < 1.0) return;
        acc -= 1.0;
        if (acc > 2) acc = 0;
        Entity t = CombatUtil.nearest(mc, range.get(), players.bool(), hostile.bool(), false, false);
        if (t != null) CombatUtil.attack(mc, t);
    }
}
