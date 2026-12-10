package com.klyzz1x.kaze.modules;

import com.klyzz1x.kaze.core.Category;
import com.klyzz1x.kaze.core.Module;
import net.minecraft.client.MinecraftClient;

/** Fullbright: полная яркость через гамму. Предупреждение: часть серверов запрещает. */
public class FullbrightModule extends Module {
    private double prevGamma = -1;

    public FullbrightModule(String desc) { super("Fullbright", desc, Category.VISUALS); }

    @Override public void onEnable() {
        var opt = MinecraftClient.getInstance().options.getGamma();
        prevGamma = opt.getValue();
        opt.setValue(16.0);
    }
    @Override public void onDisable() {
        if (prevGamma >= 0) MinecraftClient.getInstance().options.getGamma().setValue(prevGamma);
    }
    @Override public boolean isImplemented() { return true; }
}
