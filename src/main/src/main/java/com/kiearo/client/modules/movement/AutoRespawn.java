package com.kiearo.client.modules.movement;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;

public class AutoRespawn extends Module {
    private final Setting delay = number("Delay (ticks)", 10, 0, 60, 1);
    private int timer;

    public AutoRespawn() { super("AutoRespawn", Category.ETC); }

    @Override
    public void onTick(Minecraft mc) {
        if (!mc.player.isDeadOrDying()) { timer = 0; return; }
        if (++timer > delay.get()) {
            mc.player.respawn();
            timer = 0;
        }
    }
}
