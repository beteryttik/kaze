package com.klyzz1x.kaze.modules;

import com.klyzz1x.kaze.core.Category;
import com.klyzz1x.kaze.core.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;

/** Auto Sprint: держит спринт, пока игрок движется вперёд. */
public class AutoSprintModule extends Module {
    public AutoSprintModule(String desc) { super("Auto Sprint", desc, Category.UTILITY); }

    @Override
    public void tick(MinecraftClient client) {
        if (client.player == null) return;
        Input in = client.player.input;
        if (in != null && in.pressingForward) client.player.setSprinting(true);
    }
    @Override public boolean isImplemented() { return true; }
}
