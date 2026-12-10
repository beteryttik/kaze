package com.klyzz1x.kaze.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

/** Элемент HUD: позиция и размер настраиваются в HUD Editor (drag&drop). */
public abstract class HudElement {
    public final String name;
    public int x = 4, y = 4;
    public boolean enabled = false;

    protected HudElement(String name) { this.name = name; }

    public abstract void render(DrawContext ctx, MinecraftClient client, float delta);
    public abstract int width(MinecraftClient client);
    public abstract int height(MinecraftClient client);
}
