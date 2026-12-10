package com.klyzz1x.kaze.hud.elements;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class ComboHud extends HudBase {
    public ComboHud() { super("Combo Counter"); }

    @Override public void render(DrawContext ctx, MinecraftClient client, float delta) {
        long since = System.currentTimeMillis() - lastHitAt;
        int shown = since > 4000 ? 0 : combo;
        drawTag(ctx, client, "Combo", shown + (shown >= 5 ? "!" : ""));
    }
    @Override public void updateCombat(MinecraftClient client) {}
    @Override public int width(MinecraftClient c) { return 80; }
    @Override public int height(MinecraftClient c) { return 12; }
}
