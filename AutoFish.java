package com.kiearo.client.modules.utility;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;

public class AutoFish extends Module {
    public AutoFish() { super("AutoFish", Category.ETC); }
    @Override public void onTick(Minecraft mc) {
        LocalPlayer p = mc.player;
        if (!p.getMainHandItem().is(Items.FISHING_ROD)) return;
        var hook = p.fishing;
        if (hook != null && hook.isAlive() && hook.getDeltaMovement().y < -0.02 && hook.onGround()) {
            mc.gameMode.useItem(p, net.minecraft.world.InteractionHand.MAIN_HAND);
            mc.gameMode.useItem(p, net.minecraft.world.InteractionHand.MAIN_HAND);
        } else if (hook == null) {
            mc.gameMode.useItem(p, net.minecraft.world.InteractionHand.MAIN_HAND);
        }
    }
}
