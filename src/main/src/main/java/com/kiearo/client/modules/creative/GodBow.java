package com.kiearo.client.modules.creative;

import com.kiearo.client.settings.Setting;
import java.util.List;

public class GodBow extends GiveModule {
    private final Setting power = number("Power", 255, 1, 255, 1);
    private final Setting punch = number("Punch", 5, 0, 255, 1);
    private final Setting flame = bool("Flame", true);
    private final Setting infinity = bool("Infinity", true);
    public GodBow() { super("GodBow"); }
    @Override protected List<String> commands() {
        return List.of("give @s bow[unbreakable={},enchantments="
                + ench("power", lv(power), "punch", lv(punch), "flame", flame.bool() ? 1 : 0, "infinity", infinity.bool() ? 1 : 0) + "]",
                "give @s arrow 64");
    }
}
