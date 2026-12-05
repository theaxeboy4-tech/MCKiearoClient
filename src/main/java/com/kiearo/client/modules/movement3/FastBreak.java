package com.kiearo.client.modules.movement3;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

/** Speeds up mining by applying Haste at a configurable level (and clearing Mining Fatigue). */
public class FastBreak extends Module {
    private final Setting level = number("Haste Level", 2, 1, 5, 1);
    private final Setting clearFatigue = bool("Clear Mining Fatigue", true);

    public FastBreak() { super("FastBreak", Category.ETC); }

    @Override
    public void onTick(Minecraft mc) {
        var cur = mc.player.getEffect(MobEffects.DIG_SPEED);
        int lvl = (int) level.get() - 1;
        if (cur == null || cur.getAmplifier() != lvl || cur.getDuration() < 400) {
            mc.player.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 100000, lvl, false, false));
        }
        if (clearFatigue.bool()) mc.player.removeEffect(MobEffects.DIG_SLOWDOWN);
    }

    @Override
    protected void onDisable() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null) mc.player.removeEffect(MobEffects.DIG_SPEED);
    }
}
