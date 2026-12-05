package com.kiearo.client.modules;

import com.kiearo.client.KiearoClient;
import com.kiearo.client.config.ClientConfig;
import com.kiearo.client.modules.combat.*;
import com.kiearo.client.modules.creative.*;
import com.kiearo.client.modules.movement.*;
import com.kiearo.client.modules.movement2.*;
import com.kiearo.client.modules.movement3.*;
import com.kiearo.client.modules.render.*;
import com.kiearo.client.modules.utility.*;
import com.kiearo.client.modules.pvp2.*;
import net.minecraft.client.Minecraft;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    private static final List<Module> MODULES = new ArrayList<>();

    public static void init() {
        MODULES.clear();
        // PVP
        MODULES.add(new KillAura());
        MODULES.add(new ClickAura());
        MODULES.add(new CrystalAura());
        MODULES.add(new Reach());
        MODULES.add(new Velocity());
        MODULES.add(new AutoTotem());
        MODULES.add(new AutoArmor());
        MODULES.add(new Aimbot());
        MODULES.add(new Triggerbot());
        MODULES.add(new Criticals());
        MODULES.add(new AutoClicker());
        MODULES.add(new Hitboxes());
        MODULES.add(new BowAimbot());
        MODULES.add(new FastBow());
        MODULES.add(new AnchorAura());
        // CREATIVE
        MODULES.add(new CreativeKillerPOT());
        MODULES.add(new KBStick());
        MODULES.add(new GodSword());
        MODULES.add(new GodPickaxe());
        MODULES.add(new GodBow());
        MODULES.add(new GodArmor());
        MODULES.add(new GodApples());
        MODULES.add(new TotemPack());
        MODULES.add(new CrystalPack());
        MODULES.add(new Nuker());
        MODULES.add(new AutoMine());
        // ETC
        MODULES.add(new Fly());
        MODULES.add(new NoFall());
        MODULES.add(new Speed());
        MODULES.add(new AutoSprint());
        MODULES.add(new Step());
        MODULES.add(new Spider());
        MODULES.add(new Jesus());
        MODULES.add(new Fullbright());
        MODULES.add(new BoatFly());
        MODULES.add(new EntitySpeed());
        MODULES.add(new AntiAFK());
        MODULES.add(new AutoRespawn());
        MODULES.add(new Glide());
        MODULES.add(new HighJump());
        MODULES.add(new FastClimb());
        // --- render / ESP ---
        MODULES.add(new PlayerESP());
        MODULES.add(new MobESP());
        MODULES.add(new ItemESP());
        MODULES.add(new ChestESP());
        MODULES.add(new BarrierESP());
        MODULES.add(new PortalESP());
        MODULES.add(new XRay());
        MODULES.add(new Search());
        MODULES.add(new NoFireOverlay());
        MODULES.add(new NoVignette());
        MODULES.add(new NoFog());
        MODULES.add(new NoWeather());
        MODULES.add(new AntiBlind());
        MODULES.add(new NoLevitation());
        MODULES.add(new NoShieldOverlay());
        // --- movement (round 2) ---
        MODULES.add(new Blink());
        MODULES.add(new Timer());
        MODULES.add(new SafeWalk());
        MODULES.add(new Scaffold());
        MODULES.add(new NoClip());
        MODULES.add(new Dolphin());
        MODULES.add(new InvWalk());
        MODULES.add(new Sneak());
        MODULES.add(new AutoWalk());
        MODULES.add(new NoSlowdown());
        // --- utility ---
        MODULES.add(new AutoEat());
        MODULES.add(new AutoFish());
        MODULES.add(new AutoTool());
        MODULES.add(new AutoSwitch());
        MODULES.add(new AutoDrop());
        MODULES.add(new Restock());
        MODULES.add(new VeinMiner());
        MODULES.add(new AutoLeave());
        MODULES.add(new AntiSpam());
        MODULES.add(new Panic());
        MODULES.add(new FastBreak());
        MODULES.add(new FastPlace());
    }

    public static List<Module> all() { return MODULES; }

    @SuppressWarnings("unchecked")
    public static <T extends Module> T get(Class<T> c) {
        for (Module m : MODULES) if (c.isInstance(m)) return (T) m;
        return null;
    }

    public static void applyConfig() {
        for (Module m : MODULES) {
            boolean en = ClientConfig.data.enabled.getOrDefault(m.getName(), false);
            int key = ClientConfig.data.keys.getOrDefault(m.getName(), -1);
            m.restore(en && ClientConfig.data.activated, key);
        }
    }

    public static void saveToConfig() {
        for (Module m : MODULES) {
            ClientConfig.data.enabled.put(m.getName(), m.isEnabled());
            ClientConfig.data.keys.put(m.getName(), m.getKey());
        }
    }

    public static void disableAll() {
        for (Module m : MODULES) m.setEnabled(false);
    }

    private static boolean ready(Minecraft mc) {
        return ClientConfig.data.activated && mc.player != null && mc.level != null && mc.gameMode != null;
    }

    public static void preTick(Minecraft mc) {
        if (!ready(mc)) return;
        for (Module m : MODULES) {
            if (!m.isEnabled()) continue;
            try { m.onPreTick(mc); }
            catch (Throwable t) {
                KiearoClient.LOG.error("Module " + m.getName() + " crashed, disabling", t);
                m.setEnabled(false);
            }
        }
    }

    public static void tick(Minecraft mc) {
        if (!ready(mc)) return;
        for (Module m : MODULES) {
            if (!m.isEnabled()) continue;
            try { m.onTick(mc); }
            catch (Throwable t) {
                KiearoClient.LOG.error("Module " + m.getName() + " crashed, disabling", t);
                m.setEnabled(false);
            }
        }
    }
}
