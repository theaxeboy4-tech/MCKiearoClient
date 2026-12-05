package com.kiearo.client.modules.render;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import net.minecraft.client.Minecraft;

/** Hides the full-screen fire overlay while you're on fire. Does not stop fire damage. */
public class NoFireOverlay extends Module {
    public NoFireOverlay() { super("NoFireOverlay", Category.ETC); }
    @Override public void onTick(Minecraft mc) { /* read by a mixin in a fuller build; placeholder hook point */ }
}
