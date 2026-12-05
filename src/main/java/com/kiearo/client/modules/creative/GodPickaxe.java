package com.kiearo.client.modules.creative;

import com.kiearo.client.settings.Setting;
import java.util.List;

public class GodPickaxe extends GiveModule {
    private final Setting eff = number("Efficiency", 255, 1, 255, 1);
    private final Setting fortune = number("Fortune", 5, 0, 255, 1);
    private final Setting silk = bool("Silk Touch", false);
    public GodPickaxe() { super("GodPickaxe"); }
    @Override protected List<String> commands() {
        return List.of("give @s netherite_pickaxe[unbreakable={},enchantments="
                + ench("efficiency", lv(eff), "fortune", lv(fortune), "silk_touch", silk.bool() ? 1 : 0) + "]");
    }
}
