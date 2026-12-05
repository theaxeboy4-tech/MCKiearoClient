package com.kiearo.client.gui;

import com.kiearo.client.config.ClientConfig;
import net.minecraft.client.Minecraft;
import com.kiearo.client.keybinds.KeybindHandler;
import com.kiearo.client.modules.Category;
import com.kiearo.client.modules.Module;
import com.kiearo.client.modules.ModuleManager;
import com.kiearo.client.settings.Setting;
import com.kiearo.client.utils.KeyNames;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class KiearoScreen extends Screen {
    private static final int RED = 0xFFE02020, DARKRED = 0xFF7A0C0C, ORANGE = 0xFFFF6A1A;
    private static final int BLACK = 0xFF0A0A0A, PANEL = 0xFF151515, PANEL_HOVER = 0xFF261212;
    private static final int WHITE = 0xFFFFFFFF, GRAY = 0xFF9A9A9A, OFF = 0xFF3A3A3A;

    private static class Hit {
        int x, y, w, h; Runnable left, right;
        boolean in(double mx, double my) { return mx >= x && mx < x + w && my >= y && my < y + h; }
    }

    private final long openStart = System.currentTimeMillis();
    private boolean closing;
    private long closeStart;
    private float alpha = 1f;

    private String query = "";
    private boolean searchFocused;
    private Module settingsModule;
    private boolean listening;
    private final java.util.Set<Integer> listenIgnore = new java.util.HashSet<>();
    private String status = "";
    private long statusUntil;
    private Setting dragSetting;
    private int dragX, dragW;

    private final int[] scroll = new int[3];
    private final int[] maxScroll = new int[3];
    private final int[] colXs = new int[3];
    private int colWid, colTop, colBottom;
    private final Map<Object, Float> anims = new HashMap<>();
    private final List<Hit> hits = new ArrayList<>();
    private final String version;

    public KiearoScreen() {
        super(Component.literal("Kiearo-client"));
        version = FabricLoader.getInstance().getModContainer("kiearo")
                .map(m -> "v" + m.getMetadata().getVersion().getFriendlyString()).orElse("");
    }

    @Override public boolean isPauseScreen() { return false; }

    @Override
    public void onClose() {
        if (closing) return;
        closing = true;
        closeStart = System.currentTimeMillis();
        listening = false;
    }

    @Override
    public void removed() {
        ClientConfig.save();
    }

    // ---------------------------------------------------------------- drawing helpers

    private int c(int argb) {
        int a = (int) (((argb >>> 24) & 0xFF) * alpha);
        return (a << 24) | (argb & 0xFFFFFF);
    }

    private static int lerp(int a, int b, float t) {
        int r = (int) (((a >> 16) & 255) + (((b >> 16) & 255) - ((a >> 16) & 255)) * t);
        int g = (int) (((a >> 8) & 255) + (((b >> 8) & 255) - ((a >> 8) & 255)) * t);
        int bl = (int) ((a & 255) + ((b & 255) - (a & 255)) * t);
        return 0xFF000000 | (r << 16) | (g << 8) | bl;
    }

    private void rrect(GuiGraphics g, int x, int y, int w, int h, int r, int color) {
        r = Math.min(r, Math.min(w, h) / 2);
        color = c(color);
        if (r <= 0) { g.fill(x, y, x + w, y + h, color); return; }
        for (int i = 0; i < r; i++) {
            double dy = r - i - 0.5;
            int inset = (int) Math.round(r - Math.sqrt(r * r - dy * dy));
            g.fill(x + inset, y + i, x + w - inset, y + i + 1, color);
            g.fill(x + inset, y + h - i - 1, x + w - inset, y + h - i, color);
        }
        g.fill(x, y + r, x + w, y + h - r, color);
    }

    private void bordered(GuiGraphics g, int x, int y, int w, int h, int r, int border, int fill) {
        rrect(g, x - 1, y - 1, w + 2, h + 2, r + 1, border);
        rrect(g, x, y, w, h, r, fill);
    }

    private void text(GuiGraphics g, String s, int x, int y, int color) {
        g.drawString(font, s, x, y, c(color));
    }

    private void ctext(GuiGraphics g, String s, int cx, int y, int color) {
        g.drawString(font, s, cx - font.width(s) / 2, y, c(color));
    }

    private void boldCenter(GuiGraphics g, String s, int cx, int y, int color) {
        Component comp = Component.literal(s).withStyle(ChatFormatting.BOLD);
        g.drawString(font, comp, cx - font.width(comp) / 2, y, c(color));
    }

    private float anim(Object id, boolean on) {
        float target = on ? 1f : 0f;
        float cur = anims.getOrDefault(id, target);
        cur += (target - cur) * 0.3f;
        anims.put(id, cur);
        return cur;
    }

    private void toggle(GuiGraphics g, Object id, int x, int y, boolean on) {
        float t = anim(id, on);
        rrect(g, x, y, 22, 10, 5, lerp(OFF, RED, t));
        rrect(g, x + 1 + Math.round(t * 12), y + 1, 8, 8, 4, WHITE);
    }

    private void hit(int x, int y, int w, int h, Runnable l, Runnable r) {
        Hit hh = new Hit();
        hh.x = x; hh.y = y; hh.w = w; hh.h = h; hh.left = l; hh.right = r;
        hits.add(hh);
    }

    private void setStatus(String s) {
        status = s;
        statusUntil = System.currentTimeMillis() + 2500;
    }

    private void openSettings(Module m) {
        settingsModule = m;
        listening = false;
        status = "";
    }

    private void closeSettings() {
        settingsModule = null;
        listening = false;
        dragSetting = null;
        ClientConfig.save();
    }

    private boolean matches(Module m) {
        return query.isEmpty() || m.getName().toLowerCase().contains(query.toLowerCase());
    }

    // ---------------------------------------------------------------- render

    @Override
    public void render(GuiGraphics g, int mx, int my, float delta) {
        long now = System.currentTimeMillis();
        float p;
        if (closing) {
            p = 1f - Math.min(1f, (now - closeStart) / 160f);
            if (p <= 0f) { super.onClose(); return; }
        } else {
            p = Math.min(1f, (now - openStart) / 220f);
        }
        float e = 1f - (float) Math.pow(1f - p, 3);
        alpha = e;
        int slide = (int) ((1f - e) * 18);
        hits.clear();
        tickKeyCapture();
        boolean modal = settingsModule != null;
        boolean live = !closing;

        g.fill(0, 0, width, height, c(0xAA000000));

        int W = Math.min(width - 20, 560);
        int H = Math.min(height - 20, 310);
        int x0 = (width - W) / 2;
        int y0 = (height - H) / 2 + slide;

        rrect(g, x0 - 3, y0 - 3, W + 6, H + 6, 9, 0x30FF2020);
        bordered(g, x0, y0, W, H, 6, RED, BLACK);

        // header
        Component title = Component.literal("KIEARO-CLIENT").withStyle(ChatFormatting.BOLD);
        g.drawString(font, title, x0 + 12, y0 + 12, c(RED));
        text(g, version, x0 + 12 + font.width(title) + 6, y0 + 12, GRAY);

        int sw = 150, sx = x0 + W - 12 - sw, sy = y0 + 9;
        bordered(g, sx, sy, sw, 16, 4, searchFocused && !modal ? RED : OFF, PANEL);
        if (query.isEmpty() && !searchFocused) text(g, "Search modules...", sx + 6, sy + 4, GRAY);
        else text(g, query + (searchFocused && (now / 500) % 2 == 0 ? "_" : ""), sx + 6, sy + 4, WHITE);
        if (!modal && live) hit(sx, sy, sw, 16, () -> searchFocused = true, null);

        for (int i = 0; i < W - 16; i += 4) {
            g.fill(x0 + 8 + i, y0 + 34, x0 + 8 + Math.min(i + 4, W - 16), y0 + 36,
                    c(lerp(RED, ORANGE, i / (float) (W - 16))));
        }

        // categories
        Category[] cats = Category.values();
        int gap = 8;
        int colW = (W - 24 - gap * (cats.length - 1)) / cats.length;
        int top = y0 + 44;
        int limit = y0 + H - 58;
        int viewTop = top + 22;
        int viewH = limit - viewTop;
        colWid = colW;
        colTop = viewTop;
        colBottom = limit;
        for (int i = 0; i < cats.length; i++) {
            int cx = x0 + 12 + i * (colW + gap);
            colXs[i] = cx;
            rrect(g, cx, top, colW, 18, 4, DARKRED);
            boldCenter(g, cats[i].name(), cx + colW / 2, top + 5, WHITE);
            List<Module> rows = new ArrayList<>();
            for (Module m : ModuleManager.all()) if (m.getCategory() == cats[i] && matches(m)) rows.add(m);
            int content = rows.size() * 22;
            maxScroll[i] = Math.max(0, content - viewH);
            scroll[i] = Math.max(0, Math.min(scroll[i], maxScroll[i]));
            g.enableScissor(cx - 1, viewTop, cx + colW + 1, limit);
            for (int r = 0; r < rows.size(); r++) {
                Module m = rows.get(r);
                int ry = viewTop - scroll[i] + r * 22;
                if (ry + 20 < viewTop || ry > limit) continue;
                int vy0 = Math.max(ry, viewTop), vy1 = Math.min(ry + 20, limit);
                boolean hover = !modal && mx >= cx && mx < cx + colW && my >= vy0 && my < vy1;
                rrect(g, cx, ry, colW, 20, 4, hover ? PANEL_HOVER : PANEL);
                if (m.isEnabled()) rrect(g, cx, ry + 3, 2, 14, 1, RED);
                text(g, m.getName(), cx + 8, ry + 6, m.isEnabled() ? WHITE : GRAY);
                int tx = cx + colW - 8 - 22 - (maxScroll[i] > 0 ? 3 : 0);
                toggle(g, m, tx, ry + 5, m.isEnabled());
                if (m.getKey() > 0) {
                    String k = KeyNames.name(m.getKey());
                    text(g, k, tx - 6 - font.width(k), ry + 6, GRAY);
                }
                if (!modal && live && vy1 > vy0) hit(cx, vy0, colW, vy1 - vy0, m::toggle, () -> openSettings(m));
            }
            g.disableScissor();
            if (maxScroll[i] > 0) {
                int barH = Math.max(12, viewH * viewH / (viewH + maxScroll[i]));
                int barY = viewTop + (int) ((viewH - barH) * (scroll[i] / (float) maxScroll[i]));
                rrect(g, cx + colW - 3, barY, 2, barH, 1, RED);
            }
        }

        // credits
        g.fill(x0 + 12, y0 + H - 54, x0 + W - 12, y0 + H - 53, c(DARKRED));
        int mid = x0 + W / 2;
        boldCenter(g, "~ CREDITS ~", mid, y0 + H - 49, RED);
        ctext(g, "Thanks to", mid, y0 + H - 38, GRAY);
        boldCenter(g, "IDJMIC", mid, y0 + H - 28, WHITE);
        ctext(g, "For making this Client!", mid, y0 + H - 17, GRAY);

        if (modal) renderSettings(g, now, slide, live);
    }

    private void renderSettings(GuiGraphics g, long now, int slide, boolean live) {
        Module m = settingsModule;
        List<Setting> ss = m.getSettings();
        int PW = 280;
        int PH = 40 + (2 + ss.size()) * 24 + 16;
        int px = (width - PW) / 2;
        int py = (height - PH) / 2 + slide;

        g.fill(0, 0, width, height, c(0x88000000));
        rrect(g, px - 3, py - 3, PW + 6, PH + 6, 9, 0x30FF2020);
        bordered(g, px, py, PW, PH, 6, RED, BLACK);
        if (live) hit(px, py, PW, PH, () -> {}, () -> {});

        boldCenter(g, m.getName() + " Settings", px + PW / 2, py + 10, RED);
        text(g, "x", px + PW - 14, py + 10, GRAY);
        if (live) hit(px + PW - 20, py + 4, 18, 18, this::closeSettings, null);
        g.fill(px + 10, py + 24, px + PW - 10, py + 25, c(DARKRED));

        int y = py + 32;
        int right = px + PW - 12;

        // enabled
        text(g, "Enabled", px + 12, y + 4, WHITE);
        toggle(g, "set-en-" + m.getName(), right - 22, y + 3, m.isEnabled());
        if (live) hit(px + 8, y, PW - 16, 20, m::toggle, null);
        y += 24;

        // keybind
        text(g, "Keybind", px + 12, y + 4, WHITE);
        int bw = 90, bx = right - bw;
        bordered(g, bx, y + 1, bw, 16, 4, listening ? RED : OFF, listening ? DARKRED : PANEL);
        String kl = listening ? "Press a key..." : (m.getKey() > 0 ? KeyNames.name(m.getKey()) : "NONE");
        ctext(g, kl, bx + bw / 2, y + 5, WHITE);
        if (live) hit(bx, y, bw, 18, () -> { startListening(); },
                () -> { m.setKey(-1); listening = false; setStatus("Keybind cleared"); });
        y += 24;

        for (Setting s : ss) {
            switch (s.type) {
                case BOOL: {
                    text(g, s.name, px + 12, y + 4, WHITE);
                    toggle(g, s, right - 22, y + 3, s.bool());
                    if (live) hit(px + 8, y, PW - 16, 20, s::toggle, null);
                    break;
                }
                case MODE: {
                    text(g, s.name, px + 12, y + 4, WHITE);
                    bordered(g, bx, y + 1, bw, 16, 4, OFF, PANEL);
                    ctext(g, s.modeName(), bx + bw / 2, y + 5, WHITE);
                    if (live) hit(bx, y, bw, 18, s::cycle, null);
                    break;
                }
                default: {
                    text(g, s.name + ": " + s.display(), px + 12, y + 4, WHITE);
                    final int sw = 90, sx = right - sw;
                    rrect(g, sx, y + 4, sw, 10, 4, OFF);
                    float frac = (float) ((s.get() - s.min) / (s.max - s.min));
                    int fw = Math.max(6, Math.round(sw * frac));
                    rrect(g, sx, y + 4, fw, 10, 4, RED);
                    if (live) hit(sx - 2, y, sw + 4, 18, () -> {
                        dragSetting = s; dragX = sx; dragW = sw; updateDrag(lastMouseX);
                    }, null);
                }
            }
            y += 24;
        }

        String msg = listening ? "Press the key you want..." : (now < statusUntil ? status : "");
        if (!msg.isEmpty()) ctext(g, msg, px + PW / 2, py + PH - 14, ORANGE);
    }

    // ---------------------------------------------------------------- input

    private double lastMouseX;

    private void updateDrag(double mx) {
        if (dragSetting == null) return;
        double f = Math.max(0, Math.min(1, (mx - dragX) / dragW));
        dragSetting.set(dragSetting.min + f * (dragSetting.max - dragSetting.min));
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent e, boolean dbl) {
        if (closing) return true;
        double mx = e.x(), my = e.y();
        int b = e.button();
        lastMouseX = mx;
        if (settingsModule == null) searchFocused = false;
        for (int i = hits.size() - 1; i >= 0; i--) {
            Hit h = hits.get(i);
            if (h.in(mx, my)) {
                Runnable r = b == 0 ? h.left : (b == 1 ? h.right : null);
                if (r != null) r.run();
                return true;
            }
        }
        if (settingsModule != null) closeSettings();
        return true;
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent e, double dx, double dy) {
        if (dragSetting != null) { updateDrag(e.x()); return true; }
        return super.mouseDragged(e, dx, dy);
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent e) {
        if (dragSetting != null) {
            dragSetting = null;
            ClientConfig.save();
            return true;
        }
        return super.mouseReleased(e);
    }

    @Override
    public boolean mouseScrolled(double mx, double my, double sx, double sy) {
        if (settingsModule != null || closing) return true;
        if (my < colTop || my > colBottom) return true;
        for (int i = 0; i < colXs.length; i++) {
            if (mx >= colXs[i] && mx < colXs[i] + colWid) {
                scroll[i] = Math.max(0, Math.min(maxScroll[i], scroll[i] - (int) (sy * 22)));
                break;
            }
        }
        return true;
    }

    @Override
    public boolean keyPressed(KeyEvent e) {
        int key = e.key();
        // While listening for a keybind, capture happens in tickKeyCapture() (called from render()),
        // using the same raw-GLFW read the runtime toggle uses, so recorded keys always match later.
        if (listening) return true;
        if (key == 256) {
            if (settingsModule != null) closeSettings(); else onClose();
            return true;
        }
        if (key == ClientConfig.data.guiKey) { onClose(); return true; }
        if (searchFocused && settingsModule == null && key == 259) {
            if (!query.isEmpty()) query = query.substring(0, query.length() - 1);
            return true;
        }
        return super.keyPressed(e);
    }

    private static final int[] CAPTURABLE_KEYS = buildCapturableKeys();
    private static int[] buildCapturableKeys() {
        java.util.List<Integer> l = new java.util.ArrayList<>();
        for (int k = 32; k <= 96; k++) l.add(k);
        for (int k = 256; k <= 269; k++) l.add(k);
        for (int k = 280; k <= 284; k++) l.add(k);
        for (int k = 290; k <= 301; k++) l.add(k);
        for (int k = 320; k <= 336; k++) l.add(k);
        for (int k = 340; k <= 348; k++) l.add(k);
        int[] out = new int[l.size()];
        for (int i = 0; i < out.length; i++) out[i] = l.get(i);
        return out;
    }

    private void startListening() {
        listening = true;
        listenIgnore.clear();
        long handle = Minecraft.getInstance().getWindow().handle();
        // Ignore whatever is already held (e.g. the mouse-click itself, or a stuck modifier)
        // so we only react to a NEW key press made after opening the capture prompt.
        for (int k : CAPTURABLE_KEYS) {
            if (GLFW.glfwGetKey(handle, k) == GLFW.GLFW_PRESS) listenIgnore.add(k);
        }
        setStatus("Esc = cancel, Backspace = clear");
    }

    /** Polls the raw keyboard, exactly like KeybindHandler does at runtime, so capture and
     *  playback are always talking about the same key numbering. */
    private void tickKeyCapture() {
        if (!listening || settingsModule == null) return;
        long handle = Minecraft.getInstance().getWindow().handle();
        for (int key : CAPTURABLE_KEYS) {
            boolean pressed = GLFW.glfwGetKey(handle, key) == GLFW.GLFW_PRESS;
            if (!pressed) { listenIgnore.remove(key); continue; }
            if (listenIgnore.contains(key)) continue; // was already down when we started listening
            listening = false;
            if (key == 256) { setStatus("Cancelled"); return; }
            if (key == 259 || key == 261) { settingsModule.setKey(-1); setStatus("Keybind cleared"); return; }
            if (key == ClientConfig.data.guiKey) { setStatus("Reserved for the GUI"); return; }
            Module other = KeybindHandler.conflict(key, settingsModule);
            if (other != null) { setStatus("Already used by " + other.getName()); return; }
            settingsModule.setKey(key);
            setStatus("Bound to " + KeyNames.name(key));
            return;
        }
    }

    @Override
    public boolean charTyped(CharacterEvent e) {
        if (searchFocused && settingsModule == null) {
            int cp = e.codepoint();
            if (cp >= 32 && query.length() < 24) query += new String(Character.toChars(cp));
            return true;
        }
        return super.charTyped(e);
    }
}
