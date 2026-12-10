package com.klyzz1x.kaze.hud.elements;

import com.klyzz1x.kaze.hud.HudElement;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.LivingEntity;

import java.util.*;

/** Общая база HUD-элементов: фоновая плашка, трекинг цели, счётчики боя. */
public abstract class HudBase extends HudElement {
    protected static final int ACCENT = 0xFF3EE6E6;
    protected static final int BG = 0x99000000;
    protected static final int TEXT = 0xFFFFFFFF;

    protected HudBase(String name) { super(name); }

    public void tick(MinecraftClient client) {
        updateCombat(client);
    }

    protected abstract void updateCombat(MinecraftClient client);

    protected void drawTag(DrawContext ctx, MinecraftClient client, String label, String value) {
        String s = label + ": " + value;
        int w = client.textRenderer.getWidth(s);
        ctx.fill(x, y, x + w + 8, y + 12, BG);
        ctx.drawTextWithShadow(client.textRenderer, s, x + 4, y + 2, ACCENT);
    }

    /** Сколько тотемов снесли конкретному игроку: pop = урон до 0 при активном тотеме. */
    protected int pops = 0;
    protected int combo = 0;
    protected long lastHitAt = 0;
    protected UUID targetId = null;

    protected void trackTarget(LivingEntity target, float lastHealth, float newHealth) {
        if (target == null || lastHealth <= 0) return;
        if (newHealth <= 0 && lastHealth > 0) { combo++; lastHitAt = System.currentTimeMillis(); }
        if (targetId == null || !targetId.equals(target.getUuid())) {
            targetId = target.getUuid(); pops = 0; combo = 0;
        }
    }
}
