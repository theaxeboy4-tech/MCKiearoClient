package com.kiearo.client.modules.combat;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/** Fills empty armor slots from your inventory. */
public class AutoArmor extends Module {
    private final Setting delay = number("Delay (ticks)", 2, 0, 20, 1);
    private final Setting elytra = bool("Allow Elytra", false);

    private static final EquipmentSlot[] SLOTS = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
    private static final int[] MENU = {5, 6, 7, 8};
    private int timer;

    public AutoArmor() { super("AutoArmor", Category.PVP); }

    @Override
    public void onTick(Minecraft mc) {
        LocalPlayer p = mc.player;
        if (timer > 0) { timer--; return; }
        if (p.containerMenu != p.inventoryMenu) return;
        for (int k = 0; k < 4; k++) {
            if (!p.inventoryMenu.getSlot(MENU[k]).getItem().isEmpty()) continue;
            for (int i = 9; i <= 44; i++) {
                ItemStack s = p.inventoryMenu.getSlot(i).getItem();
                if (s.isEmpty()) continue;
                if (!elytra.bool() && s.is(Items.ELYTRA)) continue;
                if (p.getEquipmentSlotForItem(s) == SLOTS[k]) {
                    mc.gameMode.handleInventoryMouseClick(p.inventoryMenu.containerId, i, 0, ClickType.QUICK_MOVE, p);
                    timer = (int) delay.get();
                    return;
                }
            }
        }
    }
}
