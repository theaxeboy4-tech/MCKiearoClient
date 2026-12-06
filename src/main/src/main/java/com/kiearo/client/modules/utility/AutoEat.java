package com.kiearo.client.modules.utility;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.ItemStack;

public class AutoEat extends Module {
    private final Setting threshold = number("Hunger Threshold", 14, 1, 19, 1);
    private final Setting delay = number("Delay (ticks)", 4, 1, 20, 1);
    private int timer;

    public AutoEat() { super("AutoEat", Category.ETC); }

    private static boolean edible(ItemStack s) { return s.has(DataComponents.FOOD); }

    @Override
    public void onTick(Minecraft mc) {
        LocalPlayer p = mc.player;
        if (p.getFoodData().getFoodLevel() >= threshold.get() || p.isUsingItem()) return;
        if (timer-- > 0) return;
        timer = (int) delay.get();
        if (edible(p.getMainHandItem()) || edible(p.getOffhandItem())) {
            mc.options.keyUse.setDown(true);
        } else {
            mc.options.keyUse.setDown(false);
            if (p.containerMenu != p.inventoryMenu) return;
            for (int i = 9; i <= 44; i++) {
                ItemStack s = p.inventoryMenu.getSlot(i).getItem();
                if (edible(s)) {
                    mc.gameMode.handleInventoryMouseClick(p.inventoryMenu.containerId, i, 40, ClickType.SWAP, p);
                    return;
                }
            }
        }
    }

    @Override protected void onDisable() { Minecraft.getInstance().options.keyUse.setDown(false); }
}
