package com.klyzz1x.kaze.hud.elements;

import com.klyzz1x.kaze.KazeClient;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class FpsHud extends HudBase {
    public FpsHud() { super("FPS"); }

    @Override public void render(DrawContext ctx, MinecraftClient client, float delta) {
        int fps = com.klyzz1x.kaze.util.FpsCounter.get();
        drawTag(ctx, client, "FPS", String.valueOf(fps));
        // спарклайн: последние 30 значений
        int[] hist = com.klyzz1x.kaze.util.FpsCounter.history(30);
        int max = Math.max(1, Arrays.stream(hist).max().orElse(1));
        for (int i = 0; i < hist.length; i++) {
            int h = (int) (12.0 * hist[i] / max);
            ctx.fill(x + i * 2, y + 14 - h, x + i * 2 + 1, y + 14, ACCENT);
        }
    }
    @Override public void updateCombat(MinecraftClient client) {}
    @Override public int width(MinecraftClient c) { return 68; }
    @Override public int height(MinecraftClient c) { return 16; }
}
