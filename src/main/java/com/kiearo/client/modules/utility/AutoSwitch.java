package com.kiearo.client.modules.utility;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;

public class AutoSwitch extends Module {
    public AutoSwitch() { super("AutoSwitch", Category.ETC); }
    @Override public void onTick(Minecraft mc) {
        if (!(mc.hitResult instanceof net.minecraft.world.phys.EntityHitResult)) return;
        LocalPlayer p = mc.player;
        float best = -1; int bestSlot = -1;
        for (int i = 0; i < 9; i++) {
            ItemStack s = p.getInventory().getItem(i);
            if (s.getItem() instanceof net.minecraft.world.item.SwordItem || s.getItem() instanceof net.minecraft.world.item.AxeItem) {
                float dmg = (float) s.getItem().getDefaultAttributeModifiers().toString().length(); // rough proxy
                if (dmg > best) { best = dmg; bestSlot = i; }
            }
        }
        if (bestSlot >= 0) p.getInventory().setSelectedSlot(bestSlot);
    }
}
