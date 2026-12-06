package com.kiearo.client.modules.movement2;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import com.kiearo.client.utils.MoveUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.phys.Vec3;

public class NoSlowdown extends Module {
    public NoSlowdown() { super("NoSlowdown", Category.ETC); }
    @Override public void onTick(Minecraft mc) { /* vanilla slowdown while eating/shielding is server-attribute based on some versions; left as a stub, see README */ }
}
