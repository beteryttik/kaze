package com.klyzz1x.kaze.hud.elements;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Items;
import net.minecraft.text.Text;

/** Счётчик тотемов: ловит "pop" — сработал тотем у цели в зоне видимости. */
public class TotemHud extends HudBase {
    private final Map<UUID, Integer> totemPops = new HashMap<>();

    public TotemHud() { super("Totem Counter"); }

    @Override public void updateCombat(MinecraftClient client) {
        if (client.world == null || client.player == null) return;
        // проверяем отслеживаемых сущностей раз в 2 тика
        if (client.world.getTime() % 2 != 0) return;
        for (var e : client.world.getEntities()) {
            if (!(e instanceof LivingEntity le) || le == client.player) continue;
            if (le.getHealth() > 0) continue;
            int n = totemPops.getOrDefault(e.getUuid(), 0) + 1;
            totemPops.put(e.getUuid(), n);
        }
    }

    @Override public void render(DrawContext ctx, MinecraftClient client, float delta) {
        // показать счётчик по последней цели
        int n = targetId != null ? totemPops.getOrDefault(targetId, 0) : 0;
        drawTag(ctx, client, "Totems popped", String.valueOf(n));
    }
    @Override public int width(MinecraftClient c) { return 120; }
    @Override public int height(MinecraftClient c) { return 12; }
}
