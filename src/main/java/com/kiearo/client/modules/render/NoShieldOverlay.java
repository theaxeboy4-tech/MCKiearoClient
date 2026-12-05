package com.kiearo.client.modules.render;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import net.minecraft.client.Minecraft;

public class NoShieldOverlay extends Module {
    public NoShieldOverlay() { super("NoShieldOverlay", Category.ETC); }
    @Override public void onTick(Minecraft mc) { }
}
