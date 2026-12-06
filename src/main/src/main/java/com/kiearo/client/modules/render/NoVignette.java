package com.kiearo.client.modules.render;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import net.minecraft.client.Minecraft;

public class NoVignette extends Module {
    public NoVignette() { super("NoVignette", Category.ETC); }
    @Override public void onTick(Minecraft mc) { }
}
