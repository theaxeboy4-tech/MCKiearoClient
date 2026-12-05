package com.kiearo.client.modules.movement2;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import com.kiearo.client.utils.MoveUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.phys.Vec3;

public class NoClip extends Module {
    private final Setting speed = number("Speed", 0.3, 0.1, 1.0, 0.05);
    public NoClip() { super("NoClip", Category.ETC); }
    @Override public void onTick(Minecraft mc) {
        LocalPlayer p = mc.player;
        Vec3 dir = MoveUtil.dir(mc);
        double dy = mc.options.keyJump.isDown() ? speed.get() : (mc.options.keyShift.isDown() ? -speed.get() : 0);
        p.noPhysics = true;
        p.setDeltaMovement(dir == null ? 0 : dir.x * speed.get(), dy, dir == null ? 0 : dir.z * speed.get());
    }
    @Override protected void onDisable() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null) mc.player.noPhysics = false;
    }
}
