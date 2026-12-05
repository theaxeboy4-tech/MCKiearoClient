package com.kiearo.client.modules.movement2;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import com.kiearo.client.utils.MoveUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.phys.Vec3;

public class SafeWalk extends Module {
    public SafeWalk() { super("SafeWalk", Category.ETC); }
    @Override protected void onEnable() { Minecraft.getInstance().options.keyShift.setDown(true); }
    @Override protected void onDisable() { Minecraft.getInstance().options.keyShift.setDown(false); }
    @Override public void onTick(Minecraft mc) {
        if (mc.player.onGround() && !mc.options.keyShift.isDown()) mc.options.keyShift.setDown(true);
    }
}
