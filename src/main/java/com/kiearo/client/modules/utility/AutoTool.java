package com.kiearo.client.modules.utility;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;

public class AutoTool extends Module {
    private final Setting keepSword = bool("Keep Weapon on Entities", true);
    public AutoTool() { super("AutoTool", Category.ETC); }
    @Override public void onTick(Minecraft mc) {
        if (mc.hitResult == null || !(mc.hitResult instanceof net.minecraft.world.phys.BlockHitResult br)) return;
        var state = mc.level.getBlockState(br.getBlockPos());
        LocalPlayer p = mc.player;
        float best = -1; int bestSlot = -1;
        for (int i = 0; i < 9; i++) {
            ItemStack s = p.getInventory().getItem(i);
            float speed = s.getDestroySpeed(state);
            if (speed > best) { best = speed; bestSlot = i; }
        }
        if (bestSlot >= 0 && best > 1.0f) p.getInventory().setSelectedSlot(bestSlot);
    }
}
