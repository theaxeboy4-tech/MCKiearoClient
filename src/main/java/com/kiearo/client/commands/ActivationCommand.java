package com.kiearo.client.commands;

import com.kiearo.client.config.ClientConfig;
import com.kiearo.client.modules.ModuleManager;
import com.kiearo.client.utils.Chat;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;
import net.minecraft.ChatFormatting;

/**
 * Intercepts "/cheat <code>" locally before it is sent to the server,
 * so the code never leaves your machine.
 */
public class ActivationCommand {
    private static final String CODE = "chargoggagoggmanchauggagoggchaubunagungamaugg";

    public static void register() {
        ClientSendMessageEvents.ALLOW_COMMAND.register(command -> {
            String c = command.trim();
            if (!c.startsWith("cheat")) return true;
            String[] parts = c.split("\\s+", 2);
            if (!parts[0].equals("cheat")) return true;

            String arg = parts.length > 1 ? parts[1].trim() : "";
            if (arg.equals(CODE)) {
                ClientConfig.data.activated = true;
                ClientConfig.save();
                Chat.title("CORRECT", ChatFormatting.GREEN);
                Chat.msg("[Kiearo] Activation successful. Client unlocked.", ChatFormatting.GREEN);
            } else {
                ClientConfig.data.activated = false;
                ModuleManager.disableAll();
                ClientConfig.save();
                Chat.title("WRONG", ChatFormatting.RED);
                Chat.msg("[Kiearo] Wrong activation code.", ChatFormatting.RED);
            }
            return false; // cancel: never send to server
        });
    }
}
