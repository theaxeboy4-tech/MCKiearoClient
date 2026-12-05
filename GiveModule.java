package com.kiearo.client.modules.creative;

import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.settings.Setting;
import com.kiearo.client.utils.Chat;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;

import java.util.List;

/**
 * One-shot modules: when switched on they send /give commands to the server, then switch themselves off.
 * Needs operator permission (or a server that allows /give) - they work on your own private server.
 */
public abstract class GiveModule extends Module {
    protected GiveModule(String name) { super(name, Category.CREATIVE); }

    protected abstract List<String> commands();

    @Override
    public void onTick(Minecraft mc) {
        List<String> cmds = commands();
        for (String c : cmds) mc.player.connection.sendCommand(c);
        Chat.msg("[Kiearo] " + getName() + ": sent " + cmds.size() + " command(s). Needs op.", ChatFormatting.GOLD);
        setEnabled(false);
    }

    protected static int lv(Setting s) { return (int) Math.round(s.get()); }

    /** Builds {name:level,...} skipping zero levels. */
    protected static String ench(Object... kv) {
        StringBuilder sb = new StringBuilder("{");
        boolean first = true;
        for (int i = 0; i < kv.length; i += 2) {
            int level = ((Number) kv[i + 1]).intValue();
            if (level <= 0) continue;
            if (!first) sb.append(',');
            sb.append(kv[i]).append(':').append(level);
            first = false;
        }
        return sb.append('}').toString();
    }
}
