package com.kiearo.client.modules;

import com.kiearo.client.settings.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;

/**
 * Once you have fallen further than "Min Fall Distance", sends an on-ground status packet every tick
 * so the server keeps resetting its fall counter (it only deals damage past ~3 blocks).
 * Keep the setting under 3.
 */
public class NoFall extends Module {
    private final Setting minFall = number("Min Fall Distance", 2.0, 0.5, 2.5, 0.5);

    public NoFall() { super("NoFall", Category.ETC); }

    @Override
    public void onTick(Minecraft mc) {
        LocalPlayer p = mc.player;
        if (p.isCreative() || p.isSpectator() || p.getAbilities().flying || p.isFallFlying()) return;
        if (p.onGround()) return;
        if (p.fallDistance > minFall.get()) {
            p.connection.send(new ServerboundMovePlayerPacket.StatusOnly(true, p.horizontalCollision));
        }
    }
}
