package com.kiearo.client.modules.creative;

import com.kiearo.client.settings.Setting;
import java.util.List;

public class TotemPack extends GiveModule {
    private final Setting count = number("Amount", 8, 1, 36, 1);
    public TotemPack() { super("TotemPack"); }
    @Override protected List<String> commands() {
        return List.of("give @s totem_of_undying " + lv(count));
    }
}
