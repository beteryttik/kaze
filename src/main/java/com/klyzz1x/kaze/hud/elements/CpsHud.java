package com.klyzz1x.kaze.hud.elements;

import com.klyzz1x.kaze.util.ClickTracker;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class CpsHud extends HudBase {
    public CpsHud() { super("CPS"); }

    @Override public void render(DrawContext ctx, MinecraftClient client, float delta) {
        drawTag(ctx, client, "CPS", ClickTracker.cps() + " | R:" + ClickTracker.rightCps());
    }
    @Override public void updateCombat(MinecraftClient client) {}
    @Override public int width(MinecraftClient c) { return 90; }
    @Override public int height(MinecraftClient c) { return 12; }
}
