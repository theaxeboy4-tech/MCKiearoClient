package com.kiearo.client.modules.movement3;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.BlockHitResult;

/**
 * Places blocks every tick you hold right-click, instead of waiting for vanilla's normal delay
 * between interactions. Works by triggering placement directly rather than touching Minecraft's
 * own (private) interaction-delay field.
 */
public class FastPlace extends Module {
    public FastPlace() { super("FastPlace", Category.ETC); }

    @Override
    public void onTick(Minecraft mc) {
        if (!mc.options.keyUse.isDown()) return;
        if (!(mc.hitResult instanceof BlockHitResult hit)) return;
        if (mc.player.getMainHandItem().isEmpty()) return;
        mc.gameMode.useItemOn(mc.player, InteractionHand.MAIN_HAND, hit);
    }
}
