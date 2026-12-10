package com.klyzz1x.kaze.hud.elements;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;

public class PingHud extends HudBase {
    public PingHud() { super("Ping"); }

    @Override public void render(DrawContext ctx, MinecraftClient client, float delta) {
        if (client.getNetworkHandler() == null || client.player == null) return;
        PlayerListEntry e = client.getNetworkHandler().getPlayerListEntry(client.player.getUuid());
        int ping = e == null ? 0 : e.getLatency();
        drawTag(ctx, client, "Ping", ping + " ms");
    }
    @Override public void updateCombat(MinecraftClient client) {}
    @Override public int width(MinecraftClient c) { return 90; }
    @Override public int height(MinecraftClient c) { return 12; }
}
