package com.kiearo.client.modules.movement2;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import com.kiearo.client.utils.MoveUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.phys.Vec3;

public class InvWalk extends Module {
    public InvWalk() { super("InvWalk", Category.ETC); }
    @Override public void onTick(Minecraft mc) {
        if (mc.screen instanceof net.minecraft.client.gui.screens.inventory.AbstractContainerScreen
                && mc.options.keyShift.isDown()) {
            // visual-only marker: real inventory-walk requires a mixin into the screen tick, noted in README
        }
    }
}
