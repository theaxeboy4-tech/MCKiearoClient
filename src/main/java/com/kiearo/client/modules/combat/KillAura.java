package com.kiearo.client.modules.combat;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import com.kiearo.client.utils.CombatUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;

/** Auto-attacks the best target in range once your weapon cooldown is ready. */
public class KillAura extends Module {
    private final Setting range = number("Range", 4.0, 1.0, 6.0, 0.1);
    private final Setting players = bool("Players", true);
    private final Setting hostile = bool("Hostile Mobs", true);
    private final Setting passive = bool("Passive Mobs", false);
    private final Setting priority = mode("Priority", 0, "Closest", "Lowest Health");
    private final Setting rotate = bool("Rotate", true);

    public KillAura() { super("KillAura", Category.PVP); }

    @Override
    public void onTick(Minecraft mc) {
        if (mc.screen != null) return;
        if (mc.player.getAttackStrengthScale(0f) < 0.95f) return;
        Entity t = CombatUtil.nearest(mc, range.get(), players.bool(), hostile.bool(), passive.bool(), priority.index() == 1);
        if (t == null) return;
        if (rotate.bool()) CombatUtil.face(mc.player, t, 1f);
        CombatUtil.attack(mc, t);
    }
}
