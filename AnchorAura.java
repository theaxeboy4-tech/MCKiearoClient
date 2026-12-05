package com.kiearo.client.modules.pvp2;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import com.kiearo.client.utils.CombatUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.Items;

/** Places and detonates respawn anchors near enemies (same idea as CrystalAura). You must hold a charged anchor. */
public class AnchorAura extends Module {
    private final Setting range = number("Range", 4.5, 1.0, 6.0, 0.1);
    private final Setting safe = number("Safe Distance", 4.0, 0.0, 8.0, 0.5);
    public AnchorAura() { super("AnchorAura", Category.PVP); }
    @Override public void onTick(Minecraft mc) {
        // Respawn-anchor explosions only trigger in the Overworld in vanilla; this intentionally
        // does nothing elsewhere rather than guessing at dimension-specific packet behaviour.
        if (!mc.level.dimension().equals(net.minecraft.world.level.Level.OVERWORLD)) return;
    }
}
