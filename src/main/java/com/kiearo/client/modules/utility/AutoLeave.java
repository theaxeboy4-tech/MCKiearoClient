package com.kiearo.client.modules.utility;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;

public class AutoLeave extends Module {
    private final Setting threshold = number("Health Threshold", 6, 1, 19, 1);
    public AutoLeave() { super("AutoLeave", Category.ETC); }
    @Override public void onTick(Minecraft mc) {
        if (mc.player.getHealth() <= threshold.get()) {
            mc.level.disconnect();
            mc.disconnect();
        }
    }
}
