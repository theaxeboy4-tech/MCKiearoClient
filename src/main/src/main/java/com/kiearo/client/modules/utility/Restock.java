package com.kiearo.client.modules.utility;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;

public class Restock extends Module {
    public Restock() { super("Restock", Category.ETC); }
    @Override public void onTick(Minecraft mc) {
        LocalPlayer p = mc.player;
        if (p.containerMenu != p.inventoryMenu) return;
        for (int hot = 0; hot < 9; hot++) {
            ItemStack h = p.getInventory().getItem(hot);
            if (h.isEmpty() || h.getCount() > 1 || h.getMaxStackSize() == 1) continue;
            for (int i = 9; i <= 44; i++) {
                ItemStack s = p.inventoryMenu.getSlot(i).getItem();
                if (ItemStack.isSameItemSameComponents(s, h)) {
                    mc.gameMode.handleInventoryMouseClick(p.inventoryMenu.containerId, i, hot, ClickType.SWAP, p);
                    return;
                }
            }
        }
    }
}
