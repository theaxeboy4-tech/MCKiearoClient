package com.kiearo.client.modules.combat;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.Items;

/** Moves a Totem of Undying into your offhand whenever it is empty. */
public class AutoTotem extends Module {
    private final Setting delay = number("Delay (ticks)", 1, 0, 10, 1);
    private final Setting threshold = number("Health Threshold", 20, 2, 20, 1);

    private int timer;

    public AutoTotem() { super("AutoTotem", Category.PVP); }

    @Override
    public void onTick(Minecraft mc) {
        LocalPlayer p = mc.player;
        if (timer > 0) { timer--; return; }
        if (p.containerMenu != p.inventoryMenu) return;
        if (p.getOffhandItem().is(Items.TOTEM_OF_UNDYING)) return;
        if (p.getHealth() > threshold.get()) return;
        for (int i = 9; i <= 44; i++) {
            if (p.inventoryMenu.getSlot(i).getItem().is(Items.TOTEM_OF_UNDYING)) {
                mc.gameMode.handleInventoryMouseClick(p.inventoryMenu.containerId, i, 40, ClickType.SWAP, p);
                timer = (int) delay.get();
                return;
            }
        }
    }
}
