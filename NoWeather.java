package com.kiearo.client.modules.render;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;

/** Zeroes the client-side rain/thunder level each tick so rain stops rendering locally. */
public class NoWeather extends Module {
    public NoWeather() { super("NoWeather", Category.ETC); }

    @Override
    public void onTick(Minecraft mc) {
        if (mc.level == null) return;
        ClientLevel lvl = mc.level;
        lvl.setRainLevel(0f);
        lvl.setThunderLevel(0f);
    }
}
