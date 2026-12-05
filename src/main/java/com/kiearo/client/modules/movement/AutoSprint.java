package com.kiearo.client.modules.movement;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;

public class AutoSprint extends Module {
    private final Setting minFood = number("Min Hunger", 7, 0, 20, 1);
    private final Setting omni = bool("All Directions", false);

    public AutoSprint() { super("AutoSprint", Category.ETC); }

    @Override
    public void onTick(Minecraft mc) {
        var p = mc.player;
        boolean moving = mc.options.keyUp.isDown()
                || (omni.bool() && (mc.options.keyDown.isDown() || mc.options.keyLeft.isDown() || mc.options.keyRight.isDown()));
        if (moving && !p.horizontalCollision && !p.isUsingItem() && !p.isShiftKeyDown()
                && p.getFoodData().getFoodLevel() >= minFood.get()) {
            p.setSprinting(true);
        }
    }
}
