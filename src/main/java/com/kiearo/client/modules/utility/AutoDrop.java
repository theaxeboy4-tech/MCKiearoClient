package com.kiearo.client.modules.utility;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;

public class AutoDrop extends Module {
    private final Setting mode = mode("Drop", 0, "Junk Blocks", "All But Hotbar");
    public AutoDrop() { super("AutoDrop", Category.ETC); }
    @Override public void onTick(Minecraft mc) {
        LocalPlayer p = mc.player;
        if (p.containerMenu != p.inventoryMenu) return;
        for (int i = 9; i <= 44; i++) {
            ItemStack s = p.inventoryMenu.getSlot(i).getItem();
            if (s.isEmpty()) continue;
            boolean junk = s.is(net.minecraft.world.level.block.Blocks.COBBLESTONE.asItem())
                    || s.is(net.minecraft.world.level.block.Blocks.DIRT.asItem())
                    || s.is(net.minecraft.world.level.block.Blocks.NETHERRACK.asItem());
            if (mode.index() == 0 ? junk : true) {
                mc.gameMode.handleInventoryMouseClick(p.inventoryMenu.containerId, i, 1, ClickType.THROW, p);
                return;
            }
        }
    }
}
