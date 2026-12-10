package com.klyzz1x.kaze.modules;

import com.klyzz1x.kaze.core.Category;
import com.klyzz1x.kaze.core.Module;
import com.klyzz1x.kaze.KazeClient;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.ParticleMode;

/** Particle Reducer: ставит "минимальные" частицы — самый прямой вклад в FPS. */
public class ParticleReducerModule extends Module {
    private ParticleMode prev = null;

    public ParticleReducerModule(String desc) { super("Particle Reducer", desc, Category.OTHER); }

    @Override public void onEnable() {
        var opt = MinecraftClient.getInstance().options.getParticles();
        prev = opt.getValue();
        opt.setValue(ParticleMode.MINIMAL);
    }
    @Override public void onDisable() {
        if (prev != null) MinecraftClient.getInstance().options.getParticles().setValue(prev);
    }
    @Override public boolean isImplemented() { return true; }
}
