package com.klyzz1x.kaze.hud.elements;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.BlockPos;

public class CoordsHud extends HudBase {
    public CoordsHud() { super("Coordinates"); }

    @Override public void render(DrawContext ctx, MinecraftClient client, float delta) {
        if (client.player == null) return;
        BlockPos p = client.player.getBlockPos();
        String dir = client.player.getHorizontalFacing().asString().substring(0, 1);
        drawTag(ctx, client, "XYZ", p.getX() + " " + p.getY() + " " + p.getZ() + " [" + dir + "]");
    }
    @Override public void updateCombat(MinecraftClient client) {}
    @Override public int width(MinecraftClient c) { return 150; }
    @Override public int height(MinecraftClient c) { return 12; }
}
