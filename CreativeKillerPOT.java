package com.kiearo.client.modules.creative;

import com.kiearo.client.settings.Setting;
import java.util.List;

public class CreativeKillerPOT extends GiveModule {
    private final Setting effect = mode("Effect", 0, "instant_damage", "wither", "poison");
    private final Setting amp = number("Amplifier", 100, 1, 120, 1);
    private final Setting count = number("Amount", 1, 1, 64, 1);
    public CreativeKillerPOT() { super("CreativeKillerPOT"); }
    @Override protected List<String> commands() {
        String id = effect.modeName();
        int dur = id.equals("instant_damage") ? 1 : 600;
        return List.of("give @s splash_potion[potion_contents={custom_effects:[{id:\"minecraft:" + id
                + "\",amplifier:" + lv(amp) + ",duration:" + dur + "}]}] " + lv(count));
    }
}
