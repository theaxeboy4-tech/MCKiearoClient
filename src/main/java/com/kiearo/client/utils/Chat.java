package com.kiearo.client.utils;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public class Chat {
    public static void msg(String text, ChatFormatting color) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null) mc.player.displayClientMessage(Component.literal(text).withStyle(color), false);
    }

    public static void title(String text, ChatFormatting color) {
        Minecraft mc = Minecraft.getInstance();
        mc.gui.setTimes(5, 40, 10);
        mc.gui.setSubtitle(Component.empty());
        mc.gui.setTitle(Component.literal(text).withStyle(color, ChatFormatting.BOLD));
    }
}
