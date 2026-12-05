package com.kiearo.client.modules.combat;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import com.kiearo.client.utils.CombatUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.EntityHitResult;

/** Attacks the moment your crosshair is on a valid target. */
public class Triggerbot extends Module {
    private final Setting players = bool("Players", true);
    private final Setting hostile = bool("Hostile Mobs", true);
    private final Setting passive = bool("Passive Mobs", false);
    private final Setting cooldown = bool("Respect Cooldown", true);
    private final Setting delay = number("Delay (ticks)", 0, 0, 10, 1);

    private int timer;

    public Triggerbot() { super("Triggerbot", Category.PVP); }

    @Override
    public void onTick(Minecraft mc) {
        if (mc.screen != null) return;
        if (timer > 0) { timer--; return; }
        if (!(mc.hitResult instanceof EntityHitResult)) return;
        var e = ((EntityHitResult) mc.hitResult).getEntity();
        if (!CombatUtil.valid(mc, e, players.bool(), hostile.bool(), passive.bool())) return;
        if (cooldown.bool() && mc.player.getAttackStrengthScale(0f) < 0.95f) return;
        CombatUtil.attack(mc, e);
        timer = (int) delay.get();
    }
}
