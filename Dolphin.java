package com.kiearo.client.modules.movement2;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import com.kiearo.client.utils.MoveUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.phys.Vec3;

public class Dolphin extends Module {
    private final Setting speed = number("Swim Speed", 0.5, 0.2, 1.2, 0.05);
    public Dolphin() { super("Dolphin", Category.ETC); }
    @Override public void onTick(Minecraft mc) {
        LocalPlayer p = mc.player;
        if (!p.isInWater()) return;
        Vec3 dir = MoveUtil.dir(mc);
        if (dir == null) return;
        p.setDeltaMovement(dir.x * speed.get(), p.getDeltaMovement().y, dir.z * speed.get());
    }
}
