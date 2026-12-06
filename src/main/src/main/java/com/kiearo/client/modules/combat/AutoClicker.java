package com.kiearo.client.modules.combat;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import com.kiearo.client.utils.CombatUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.EntityHitResult;

import java.util.Random;

/** While you hold left-click, clicks at your chosen CPS on whatever your crosshair is on. */
public class AutoClicker extends Module {
    private final Setting cps = number("CPS", 12, 1, 20, 1);
    private final Setting randomize = bool("Randomize CPS", true);
    private final Setting swingOnly = bool("Swing Only", false);

    private final Random rng = new Random();
    private double acc;

    public AutoClicker() { super("AutoClicker", Category.PVP); }

    @Override
    public void onTick(Minecraft mc) {
        if (mc.screen != null || !mc.options.keyAttack.isDown()) { acc = 0; return; }
        double c = cps.get();
        if (randomize.bool()) c *= 0.75 + rng.nextDouble() * 0.5;
        acc += c / 20.0;
        if (acc < 1.0) return;
        acc -= 1.0;
        if (acc > 2) acc = 0;
        if (!swingOnly.bool() && mc.hitResult instanceof EntityHitResult) {
            CombatUtil.attack(mc, ((EntityHitResult) mc.hitResult).getEntity());
        } else {
            mc.player.swing(InteractionHand.MAIN_HAND);
        }
    }
}
