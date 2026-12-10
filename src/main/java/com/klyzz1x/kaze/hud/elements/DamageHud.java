package com.klyzz1x.kaze.hud.elements;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class DamageHud extends HudBase {
    public float lastDealt = 0;
    public float totalDealt = 0;

    public DamageHud() { super("Damage Counter"); }

    @Override public void updateCombat(MinecraftClient client) {}

    public void onDamageDealt(float amount) {
        lastDealt = amount;
        totalDealt += amount;
    }

    @Override public void render(DrawContext ctx, MinecraftClient client, float delta) {
        drawTag(ctx, client, "DMG", String.format("%.1f (total %.0f)", lastDealt, totalDealt));
    }
    @Override public int width(MinecraftClient c) { return 140; }
    @Override public int height(MinecraftClient c) { return 12; }
}
