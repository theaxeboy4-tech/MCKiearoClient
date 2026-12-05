package com.kiearo.client.modules.render;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;

public class NoFog extends Module {
    private final Setting renderDistance = bool("Also Push Render Distance", false);
    public NoFog() { super("NoFog", Category.ETC); }
    @Override public void onTick(Minecraft mc) { }
}
