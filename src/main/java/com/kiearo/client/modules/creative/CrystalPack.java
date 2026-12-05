package com.kiearo.client.modules.creative;

import com.kiearo.client.settings.Setting;
import java.util.List;

public class CrystalPack extends GiveModule {
    private final Setting crystals = number("Crystals", 64, 1, 64, 1);
    private final Setting obsidian = number("Obsidian", 64, 0, 64, 1);
    public CrystalPack() { super("CrystalPack"); }
    @Override protected List<String> commands() {
        java.util.ArrayList<String> out = new java.util.ArrayList<>();
        out.add("give @s end_crystal " + lv(crystals));
        if (lv(obsidian) > 0) out.add("give @s obsidian " + lv(obsidian));
        return out;
    }
}
