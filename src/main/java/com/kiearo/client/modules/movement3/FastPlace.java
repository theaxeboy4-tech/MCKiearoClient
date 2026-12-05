package com.kiearo.client.modules.movement3;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import net.minecraft.client.Minecraft;

/**
 * Removes vanilla's built-in delay between right-click interactions (normally a few ticks),
 * so you can place blocks as fast as you can click instead of waiting between placements.
 */
public class FastPlace extends Module {
    public FastPlace() { super("FastPlace", Category.ETC); }

    @Override
    public void onTick(Minecraft mc) {
        mc.rightClickDelay = 0;
    }
}
